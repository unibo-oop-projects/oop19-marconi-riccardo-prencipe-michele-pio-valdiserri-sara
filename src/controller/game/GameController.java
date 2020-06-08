package controller.game;
import game.logics.GameManager;
import game.logics.GameManagerI;
import game.logics.GameManagerI.GameStatus;
import game.logics.GameMode;
import game.logics.Pair;
import game.logics.Tile;
import game.score.RankingManager;
import javafx.scene.layout.Pane;
import view.windows.EndGameView;
import view.windows.GameBoard;
import java.util.Map;
import game.logics.AlternativeManager;
import game.logics.Direction;
/**
 * This class creates the controller of the game.
 * 
 * @author RICCARDO MARCONI
 *
 */
public class GameController extends Pane {
	
	private static int squareSize;
	private static int gridSize;
	private int turn;
	private int tileTurn;
	private int size;
	private boolean isKeyPressed=false;
	private GameManagerI gameManager;
	private GameBoard gameBoard;
	private EndGameView endGameView;
	private GameManagerI.GameStatus status;
	private GameMode gameMode;
	private RankingManager ranking;
	private int score;
	private static int width;
	
	public GameController(int sizeG, GameMode mode) {  
		gridSize=sizeG;
		this.size=sizeG;
        this.gameMode=mode;
        this.score=0;
        switch(gridSize) {		
			case 4:	squareSize=90;width=8;break;
			case 5: squareSize=85;width=5;break;
			case 6: squareSize=73;width=4;break;
			case 7:	squareSize=65;width=3;break;
        }
        this.gameBoard = new GameBoard(gridSize,this.gameMode, this);        
        switch (gameMode) {
        	case CLASSIC : gameManager= new GameManager(gridSize);
        	this.gameBoard.updateGridClassic(gameManager.getGrid());
        	break;
        	case ALTERNATIVE: gameManager= new AlternativeManager(gridSize);
        	this.gameBoard.updateGridAlternative(gameManager.getGrid(), ((AlternativeManager) gameManager).getAlternativeGrid());
        	break;
		default:System.out.println("NO GAME MODE");break;
        }
        this.gameBoard.updateGridClassic(gameManager.getGrid());
        
        this.getChildren().add(gameBoard);
        this.addKeyListener();
    }

	private void addKeyListener() {
		this.setOnKeyPressed(e->{
			if(!isKeyPressed && (status!=GameManagerI.GameStatus.EXIT) &&(status!=GameManagerI.GameStatus.LOST) && (status!=GameManagerI.GameStatus.WIN)) {
				isKeyPressed=true;
				switch(e.getCode()) {				
				case ESCAPE: gameManager.quitGame();System.out.println("Hai premuto " + e.getCode());break;
				case S: move(Direction.DOWN);System.out.println("Hai premuto " + e.getCode());break;
				case D: move(Direction.RIGHT);System.out.println("Hai premuto " + e.getCode());break;
				case A: move(Direction.LEFT);System.out.println("Hai premuto " + e.getCode());break;
				case W: move(Direction.UP);System.out.println("Hai premuto " + e.getCode());break;
				default: System.out.println("Tasto errato: " + e.getCode() + " usa 'A' 'W' 'S' 'D' per muovere la griglia");				
				}
			}			
		});		
		this.setOnKeyReleased(ke->{
			isKeyPressed=false;
		});
	}

	private void move(Direction direction) {
        gameManager.moveTiles(direction);
		var findPosition=gameManager.findRandomFreePosition();
		doBasedOnGamemode(findPosition);	
		this.score+=gameManager.getScore();
		gameBoard.updateScore(gameManager.getScore());
		if(gameManager.winControl() || gameManager.lostControl()) {
			status=gameManager.getGameStatus();
			endGameControl();
		}
    }
	
	private void doBasedOnGamemode(Pair<Integer, Integer> position) {
		switch(gameMode) {
			case CLASSIC: 
				if(position!=null && gameManager.isTilesMoved()) {
					this.turn=this.turn+1;
					gameManager.addNewTile(position);
				}
				gameBoard.updateGridClassic(gameManager.getGrid());
				break;
			case ALTERNATIVE:
				if(gameManager.isTilesMoved()) {
					this.turn=this.turn+1;
					if((position!=null) && (this.turn % 5 != 0) && gameManager.isTilesMoved()) { 
							 gameManager.addNewTile(position);							 
					}
					else if (position!=null &&gameManager.isTilesMoved()) {
						if(tileTurn%2==0) {
							this.tileTurn=this.tileTurn+1;
							((AlternativeManager) gameManager).addAlternativeTile(0, position);						
						}
						else {
							this.tileTurn=this.tileTurn+1;
							((AlternativeManager) gameManager).addAlternativeTile(2, position);						
						}
					}
				}
				((AlternativeManager) gameManager).controlAlternativePos();
				gameBoard.updateGridAlternative(gameManager.getGrid(), ((AlternativeManager) gameManager).getAlternativeGrid());
				break;
		default: System.out.println("NO GAME MODE");break;
		}
	}
	
	private void endGameControl() {
		this.endGameView= new EndGameView(this.gameMode,this);
		if(status == GameManagerI.GameStatus.LOST) {
			endGameView.setLost(this.score);
			this.getChildren().add(endGameView);
		}
		else {
			endGameView.setWin(this.score);
			this.getChildren().add(endGameView);
		}
	}

	public Map<Pair<Integer, Integer>, Tile> getGameManager() {
		return this.gameManager.getGrid();
	}

	public static int getSquareSize() {
		return squareSize;
	}

	public static int getGridDim() {
		return gridSize;
	}

	public static int getWidthDim() {
		return width;
	}
	
	public GameStatus getGameStatus() {
		return this.status;
	}

	public void setGameStatusExit() {
		this.status=GameManagerI.GameStatus.EXIT;
	}
	
	public void addRankingScore(String name) {
		ranking = new RankingManager();
		ranking.addScore(name, this.score,this.gameMode, this.size);
	}

	public RankingManager getRankingManager() {
		return this.ranking;
	}
}
