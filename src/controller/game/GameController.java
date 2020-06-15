package controller.game;

import game.logics.GameManager;
import game.logics.GameManagerI;
import game.logics.GameManagerI.GameStatus;
import game.logics.GameMode;
import game.logics.Pair;
import game.logics.Tile;
import game.score.RankingManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import view.utils.FXMLPath;
import view.windows.EndGameView;
import view.windows.GameBoard;

import java.io.IOException;
import java.util.Map;
import game.logics.AlternativeManager;
import game.logics.Direction;
import game.logics.Game2048;

/**
 * This class control the model and the view of the game.
 */
public class GameController extends Pane {

	private static final int ALTERNATIVE_TILE_X0 = 0;
	private static final int ALTERNATIVE_TILE_X2 = 2;
	private static int gridSize;
	private int turn;
	private int tileTurn;
	private int size;
	private boolean isKeyPressed = false;
	private GameManagerI gameManager;
	private GameBoard gameBoard;
	private EndGameView endGameView;
	private GameManagerI.GameStatus status;
	private GameMode gameMode;
	private RankingManager ranking;
	private int score;

	/**
	 * Constructor.
	 * 
	 * @param sizeG
	 * @param mode
	 */
	public GameController(int sizeG, GameMode mode) {
		gridSize = sizeG;
		this.size = sizeG;
		this.gameMode = mode;
		this.score = 0;

		this.gameBoard = new GameBoard(gridSize, this.gameMode, this);
		switch (gameMode) {
		case CLASSIC:
			gameManager = new GameManager(gridSize);
			this.gameBoard.updateGridClassic(gameManager.getGrid());
			break;
		case ALTERNATIVE:
			gameManager = new AlternativeManager(gridSize);
			this.gameBoard.updateGridAlternative(gameManager.getGrid(),
					((AlternativeManager) gameManager).getAlternativeGrid());
			break;
		default:
			System.out.println("NO GAME MODE");
			break;
		}
		this.gameBoard.updateGridClassic(gameManager.getGrid());

		this.getChildren().add(gameBoard);
		this.addKeyListener();
	}

	/**
	 * This method listen the commands from the keyboard and set the directions.
	 */
	private void addKeyListener() {
		this.setOnKeyPressed(e -> {
			if (!isKeyPressed && (status != GameManagerI.GameStatus.EXIT) && (status != GameManagerI.GameStatus.LOST)
					&& (status != GameManagerI.GameStatus.WIN)) {
				isKeyPressed = true;
				switch (e.getCode()) {
				case ESCAPE:
					gameManager.quitGame();
					System.out.println("Hai premuto " + e.getCode());
					break;
				case S:
					move(Direction.DOWN);
					System.out.println("Hai premuto " + e.getCode());
					break;
				case D:
					move(Direction.RIGHT);
					System.out.println("Hai premuto " + e.getCode());
					break;
				case A:
					move(Direction.LEFT);
					System.out.println("Hai premuto " + e.getCode());
					break;
				case W:
					move(Direction.UP);
					System.out.println("Hai premuto " + e.getCode());
					break;
				default:
					System.out.println("Tasto errato: " + e.getCode() + " usa 'A' 'W' 'S' 'D' per muovere la griglia");
				}
			}
		});
		this.setOnKeyReleased(ke -> {
			isKeyPressed = false;
		});
	}

	/**
	 * This method manages the model and the view.
	 * 
	 * @param direction
	 */
	private void move(Direction direction) {
		gameManager.moveTiles(direction);
		var findPosition = gameManager.findRandomFreePosition();
		doBasedOnGamemode(findPosition);
		this.score += gameManager.getScore();
		gameBoard.updateScore(gameManager.getScore());
		if (gameManager.winControl() || gameManager.lostControl()) {
			status = gameManager.getGameStatus();
			endGameControl();
		}
	}

	/**
	 * This method upgrade the model according to the GameMode.
	 * 
	 * @param position
	 */
	private void doBasedOnGamemode(Pair<Integer, Integer> position) {
		switch (gameMode) {
		case CLASSIC:
			if (position != null && gameManager.isTilesMoved()) {
				this.turn = this.turn + 1;
				gameManager.addNewTile(position);
			}
			gameBoard.updateGridClassic(gameManager.getGrid());
			break;
		case ALTERNATIVE:
			if (gameManager.isTilesMoved()) {
				this.turn = this.turn + 1;
				if ((position != null) && (this.turn % 5 != 0) && gameManager.isTilesMoved()) {
					gameManager.addNewTile(position);
				} else if (position != null && gameManager.isTilesMoved()) {
					if (tileTurn % 2 == 0) {
						this.tileTurn = this.tileTurn + 1;
						((AlternativeManager) gameManager).addAlternativeTile(ALTERNATIVE_TILE_X0, position);
					} else {
						this.tileTurn = this.tileTurn + 1;
						((AlternativeManager) gameManager).addAlternativeTile(ALTERNATIVE_TILE_X2, position);
					}
				}
			}
			((AlternativeManager) gameManager).controlAlternativePos();
			gameBoard.updateGridAlternative(gameManager.getGrid(),
					((AlternativeManager) gameManager).getAlternativeGrid());
			break;
		default:
			System.out.println("NO GAME MODE");
			break;
		}
	}

	/**
	 * This method set the EndGameView when the game finish.
	 */
	private void endGameControl() {
		this.endGameView = new EndGameView(this.gameMode, this);
		if (status == GameManagerI.GameStatus.LOST) {
			endGameView.setLost(this.score);
			this.getChildren().add(endGameView);
		} else {
			endGameView.setWin(this.score);
			this.getChildren().add(endGameView);
		}
	}

	/**
	 * This method return the grid of the game.
	 * 
	 * @return
	 */
	public Map<Pair<Integer, Integer>, Tile> getGameManager() {
		return this.gameManager.getGrid();
	}

	/**
	 * @return This method return the size of the grid.
	 */
	public static int getGridDim() {
		return gridSize;
	}

	/**
	 * This method return the game status.
	 * 
	 * @return
	 */
	public GameStatus getGameStatus() {
		return this.status;
	}

	/**
	 * This method set the GameStatus on EXIT.
	 */
	public void setGameStatusExit() {

	}

	/**
	 * This method add the name of the player in a RankingManager.
	 * 
	 * @param name
	 */
	public void addRankingScore(String name) {
		ranking = new RankingManager();
		ranking.addScore(name, this.score, this.gameMode, this.size);
	}

	/**
	 * This method return the ranking.
	 * 
	 * @return
	 */
	public RankingManager getRankingManager() {
		return this.ranking;
	}

	/**
	 * This method start a new Game with the same size and mode.
	 * 
	 * @param e
	 */
	public void pressRT(ActionEvent e) {
		Button btn = (Button) e.getSource();
		btn.getScene().getWindow().hide();
		new Game2048().startGame(gridSize, this.gameMode);
	}

	/**
	 * This method allow to return to the mode selection or custom mode selection
	 * windows.
	 */
	public void pressTB() {
		this.getChildren().clear();
		Parent root;
		this.status = GameManagerI.GameStatus.EXIT;
		if (gridSize == 4) {
			try {
				root = FXMLLoader.load(getClass().getResource(FXMLPath.MODE.getPath()));
				this.getChildren().add(root);
			} catch (IOException e) {
				e.printStackTrace();
			}
		} else {
			try {
				root = FXMLLoader.load(getClass().getResource(FXMLPath.CUSTOM.getPath()));
				this.getChildren().add(root);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
}
