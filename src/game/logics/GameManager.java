package game.logics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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
	
	public GameManager(int gridSize) {  //costruttore per la grandezza della griglia di default 4x4
		this.gridSize=gridSize;
		grid=new HashMap<>();
		board=new GameBoard(gridSize);
		this.getChildren().add(board);
		startGame();
		initGrid();
	}
	
	private void startGame() {
		Tile tile0 = new Tile(1024);
		//Tile tile1 = Tile.newRandomTile();
        tile0.setPosition(new Pair<>(1,2)); //prova con un nuovo pair già settato da mettere random dopo
        //tile1.setPosition(new Pair<>(2,2));

        Arrays.asList(tile0).stream().filter(Objects::nonNull).forEach(t ->grid.put(t.getPosition(), t));

        redrawTilesInGameGrid();

        board.startGame();
	}

	public void redrawTilesInGameGrid() {
		grid.values().stream().filter(Objects::nonNull).forEach(t -> board.addTile(t));
	}

	private void initGrid() {
			for(int i=0;i<gridSize;i++) {
				for(int j=0;j<gridSize;j++) {
					grid.put(new Pair<>(j,i),Tile.empty()); //si può anche fare un metodo statico in tile tipo Tile.empty al posto di null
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
