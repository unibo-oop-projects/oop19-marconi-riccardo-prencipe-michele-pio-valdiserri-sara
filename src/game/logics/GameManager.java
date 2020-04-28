package game.logics;

import java.util.HashMap;
import java.util.Random;

import javafx.scene.Group;
import view.windows.GameBoard;

public class GameManager extends Group{
	
	private GameBoard board;
	private int score;
	private HashMap<Pair<Integer, Integer>, Tile> grid;
	private Random randX;
	private Random randY;
	private int gridSize;
	
	public GameManager(int gridSize) {  //costruttore per la grandezza della griglia di default 4x4
		this.gridSize=gridSize;
		board=new GameBoard(gridSize);
		this.getChildren().add(board);
		initGrid();
		startGame(grid);
	}

	private void initGrid() {		
		for(int i=0;i<gridSize;i++) {
    		for(int j=0;j<gridSize;j++) {    			
    			grid.put(new Pair<>(j,i), null);
    		}
    	}
		int x = randX.nextInt(gridSize);
		int y= randY.nextInt(gridSize);
		Tile tile = new Tile(Tile.randomTile());
		grid.put(new Pair<>(x,y),tile);
	}

	public void startGame(HashMap<Pair<Integer, Integer>, Tile> grid) {
		board.startGame(grid);
	}
	
	public void move(Direction direction) {
		board.updateGrid(grid);
	}

	public void quitGame() {
		System.exit(0);
	}

	public int getScore() {
		return this.score;
	}

	public HashMap<Pair<Integer,Integer>,Tile> getGrid() {
		return this.grid;
	}
	
}
