package game.logics;

import java.util.HashMap;

import javafx.scene.Group;
import view.windows.GameBoard;

public class GameManager extends Group{
	
	private GameBoard board;
	private int score;
	private HashMap<Tile, Pair<Integer, Integer>> grid;
	
	public GameManager(int gridSize) {  //costruttore per la grandezza della griglia di default 4x4
		board=new GameBoard(gridSize);
		this.getChildren().add(board);
		startGame();
	}
	
	private void startGame() {
		board.startGame();
	}

	private void initGrid() {
		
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

	public HashMap<Tile,Pair<Integer,Integer>> getGrid() {
		return this.grid;
	}

	
}
