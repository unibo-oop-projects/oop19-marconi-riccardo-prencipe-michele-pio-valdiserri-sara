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
public class GameController extends Pane implements GameControllerI {

	private static final int ALTERNATIVE_TILE_X0 = 0;
	private static final int ALTERNATIVE_TILE_X2 = 2;
	private final int gridSize;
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

	@Override
	public void addKeyListener() {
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

	@Override
	public void move(Direction direction) {
		gameManager.moveTiles(direction);
		var findPosition = gameManager.findRandomFreePosition();
		updateManager(findPosition);
		this.score += gameManager.getScore();
		gameBoard.updateScore(gameManager.getScore());
		if (gameManager.winControl() || gameManager.lostControl()) {
			status = gameManager.getGameStatus();
			endGameControl();
		}
	}

	@Override
	public void updateManager(Pair<Integer, Integer> position) {
		switch (gameMode) {
		case CLASSIC:
			if (position != null && gameManager.isTileMoved()) {
				this.turn = this.turn + 1;
				gameManager.addNewTile(position);
			}
			gameBoard.updateGridClassic(gameManager.getGrid());
			break;
		case ALTERNATIVE:
			if (gameManager.isTileMoved()) {
				this.turn = this.turn + 1;
				if ((position != null) && (this.turn % 5 != 0) && gameManager.isTileMoved()) {
					gameManager.addNewTile(position);
				} else if (position != null && gameManager.isTileMoved()) {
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

	@Override
	public void endGameControl() {
		this.endGameView = new EndGameView(this.gameMode, this);
		if (status == GameManagerI.GameStatus.LOST) {
			endGameView.setLost(this.score);
			this.getChildren().add(endGameView);
		} else {
			endGameView.setWin(this.score);
			this.getChildren().add(endGameView);
		}
	}

	@Override
	public Map<Pair<Integer, Integer>, Tile> getGameManager() {
		return this.gameManager.getGrid();
	}

	@Override
	public int getGridDim() {
		return gridSize;
	}

	@Override
	public GameStatus getGameStatus() {
		return this.status;
	}

	@Override
	public void addRankingScore(String name) {
		ranking = new RankingManager();
		ranking.addScore(name, this.score, this.gameMode, this.size);
	}

	@Override
	public RankingManager getRankingManager() {
		return this.ranking;
	}

	@Override
	public void pressRT(ActionEvent e) {
		Button btn = (Button) e.getSource();
		btn.getScene().getWindow().hide();
		new Game2048().startGame(gridSize, this.gameMode);
	}

	@Override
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
