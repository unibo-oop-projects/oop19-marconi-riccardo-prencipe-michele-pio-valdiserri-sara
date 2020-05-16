package controller.game;

import game.logics.GameManager;
import game.logics.GameManagerI;
import game.logics.Pair;
import game.logics.Tile;
import javafx.scene.layout.Pane;
import view.windows.EndGameView;
import view.windows.GameBoard;
import java.util.Map;
import game.logics.Direction;

public class GameController extends Pane {
	
	private static int squareSize;
	private static int gridSize;
	private boolean isKeyPressed=false;
	private GameManager gameManager;	
	private GameBoard gameBoard;
	private EndGameView gameView;
	private GameManagerI.GameStatus status;
	private static int width;
	
	public GameController(int size) {  
		gridSize=size;     
        switch(gridSize) {
			case 3: squareSize=105;width=8;break;			
			case 4:	squareSize=90;width=8;break;
			case 5: squareSize=85;width=5;break;
			case 6: squareSize=73;width=4;break;
			case 7:	squareSize=65;width=3;break;
        }        
		this.gameManager= new GameManager(gridSize);
        this.getChildren().add(gameManager);		
        this.gameBoard = new GameBoard(gridSize);
        this.gameBoard.updateGrid(gameManager.getGrid());
        this.getChildren().add(gameBoard);
        this.addKeyListener();
    }
	
	/*
	private void endGame(GameManagerI.GameStatus status ) {
		this.gameView= new EndGameView();
    	if(status == GameManagerI.GameStatus.LOST) {    	
			gameView.setGameOver(gameManager.getScore());
			this.getChildren().add(gameView);
    	}
    	else {
			gameView.setWin(gameManager.getScore());
			this.getChildren().add(gameView);
    	}
	}*/

	private void addKeyListener() {
    	
		this.setOnKeyPressed(e->{
			if(!isKeyPressed && (status != GameManagerI.GameStatus.LOST || status!= GameManagerI.GameStatus.WIN)) {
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
		gameBoard.updateGrid(gameManager.getGrid());
		if(gameManager.getGameStatus().equals(GameManagerI.GameStatus.LOST) || gameManager.getGameStatus().equals(GameManagerI.GameStatus.WIN)) {
			this.gameView= new EndGameView();
			this.getChildren().clear();
			this.getChildren().add(gameView);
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
