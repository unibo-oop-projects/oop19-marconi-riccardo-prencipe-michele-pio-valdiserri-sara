package game.logics;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;

import javafx.scene.Group;
import view.windows.GameBoard;

public class GameManager extends Group{
	
	private GameBoard board;
	private int score;
	private Map<Pair<Integer,Integer>,Tile> grid;
	private int gridSize;
	private Random randX;
	private Random randY;
	
	
	public GameManager(int gridSize) {  //costruttore per la grandezza della griglia di default 4x4
		this.gridSize=gridSize;
		grid=new HashMap<>();
		board=new GameBoard(gridSize);
		this.getChildren().add(board);
		startGame();
		initGrid();
	}
	
	private Pair<Integer,Integer> randomPosition() {
		randX = new Random();
		randY= new Random();
		
		int x= randX.nextInt(gridSize);
		int y= randY.nextInt(gridSize);
		
		return new Pair<>(x,y);
	}
	
	private void startGame() {
		
		Pair<Integer,Integer> position0=randomPosition();
		Pair<Integer,Integer> position1;
		do {
			position1=randomPosition();
		}while(position0.equals(position1));
		Tile tile0 =Tile.newRandomTile();
		Tile tile1 =Tile.newRandomTile();
		
        tile0.setPosition(position0);
        tile1.setPosition(position1);
        Arrays.asList(tile0,tile1).stream().filter(Objects::nonNull).forEach(t ->grid.put(t.getPosition(), t));
        grid.put(position0, tile0);
        grid.put(position1, tile1);
        redrawTilesInGameGrid();
        board.startGame(grid);
	}

	private void redrawTilesInGameGrid() {
		grid.values().stream().filter(Objects::nonNull).forEach(t -> board.addTile(t));
	}

	public void initGrid() {
			for(int i=0;i<gridSize;i++) {
				for(int j=0;j<gridSize;j++) {
					grid.put(new Pair<>(j,i), Tile.empty()); //si può anche fare un metodo statico in tile tipo Tile.empty al posto di null
				}
			}
	}
	
	public void move(Direction direction) {
		board.updateGrid(this.grid);
	}

	public void quitGame() {
		System.exit(0);
	}

	public int getScore() {
		return this.score;
	}

	public Map<Pair<Integer,Integer>,Tile> getGrid() {
		return this.grid;
	}
	
}
