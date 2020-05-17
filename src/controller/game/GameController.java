package controller.game;

import game.logics.GameManager;
import game.logics.GameManagerI;
import game.logics.GameManagerI.GameStatus;
import game.logics.GameMode;
import game.logics.Pair;
import game.logics.Tile;
import javafx.scene.layout.Pane;
import view.windows.EndGameView;
import view.windows.GameBoard;
import java.util.Map;

import game.logics.AlternativeManager;
import game.logics.Direction;

public class GameController extends Pane {
	
	private static int squareSize;
	private static int gridSize;
	private boolean isKeyPressed=false;
	private GameManagerI gameManager;
	private GameBoard gameBoard;
	private EndGameView endGameView;
	private GameManagerI.GameStatus status;
	private GameMode gameMode;
	private static int width;
	
	public GameController(int size, GameMode mode) {  
		gridSize=size;		
        this.gameMode=mode;
        
        switch(gridSize) {
			case 3: squareSize=105;width=8;break;			
			case 4:	squareSize=90;width=8;break;
			case 5: squareSize=85;width=5;break;
			case 6: squareSize=73;width=4;break;
			case 7:	squareSize=65;width=3;break;
        }
        
        switch (gameMode) {
        	case CLASSIC : gameManager= new GameManager(gridSize);break;
        	case ALTERNATIVE: gameManager= new AlternativeManager(gridSize);break;
        }
        
        this.gameBoard = new GameBoard(gridSize,this.gameMode);
        this.gameBoard.updateGrid(gameManager.getGrid());
        this.getChildren().add(gameBoard);
        this.addKeyListener();
    }

	private void addKeyListener() {
    	
		this.setOnKeyPressed(e->{
			if(!isKeyPressed && (status != GameManagerI.GameStatus.LOST || status!= GameManagerI.GameStatus.WIN || status!= GameManagerI.GameStatus.EXIT)) {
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
		if(findPosition!=null) {
			gameManager.addNewTile(findPosition);	
		}
		status=gameManager.getGameStatus();
		gameBoard.updateGrid(gameManager.getGrid());
		if(status.equals(GameManagerI.GameStatus.LOST) || status.equals(GameManagerI.GameStatus.WIN)) {
			endGameControl(status);
		}
    }

	private void endGameControl(GameStatus gameStatus) {
		this.endGameView= new EndGameView(this.gameMode);
		this.getChildren().clear();
		if(status == GameManagerI.GameStatus.LOST) {
			this.getChildren().add(endGameView);
		}
		else {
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
}
