package game.logics;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

import javafx.scene.Group;
import view.windows.GameBoard;

public class GameManager extends Group{
	
	private GameBoard board;
	private int score;
	private Map<Pair<Integer,Integer>,Tile> grid;
	private Set<Pair<Integer,Integer>> selected;
	private int gridSize;
	private Random randX;
	private Random randY;
	private Pair<Integer,Integer> position0;
	private Pair<Integer,Integer> position1;
	private Tile tile0;
	private Tile tile1;
	private int x;
	private int y;
	
	public GameManager(int gridSize) {  //costruttore per la grandezza della griglia di default 4x4
		this.gridSize=gridSize;
		this.grid=new HashMap<>();
		this.selected= new HashSet<>();
		this.board=new GameBoard(gridSize);
		this.getChildren().add(board);
		startGame();
		initGrid();
	}
	
	private Pair<Integer,Integer> randomPosition() {
		do{			
			randX = new Random();
			randY= new Random();
			x= randX.nextInt(gridSize);
			y= randY.nextInt(gridSize);	
		}while(selected.contains(new Pair<>(x,y)));		
		selected.add(new Pair<>(x,y));
		return new Pair<>(x,y);
	}
	
	private void startGame() {		
		position0=randomPosition();
		position1=randomPosition();
		
		tile0 =Tile.newRandomTile();
		tile1 =Tile.newRandomTile();
		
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
		moveGrid(direction);
		board.updateGrid(this.grid);
	}

	private void moveGrid(Direction direction) {
		// TODO Auto-generated method stub		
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
