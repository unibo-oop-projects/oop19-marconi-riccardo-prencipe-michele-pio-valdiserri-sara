package test;

import static org.junit.Assert.*;

import java.util.Map;

import org.junit.Test;

import game.logics.Direction;
import game.logics.GameManager;
import game.logics.Pair;
import game.logics.Tile;

public class GameManagerTest {	

	private Map<Pair<Integer,Integer>,Tile> grid;
	private Tile tile1;
	
	private boolean createGrid(final GameManager gameM) {
		this.grid=gameM.getGrid();
		return this.grid != null;
	}
	
	@Test
	public void testGameGrid() {
		GameManager gameManager=new GameManager();
		gameManager.initGrid();
		assertTrue(createGrid(gameManager));
	}
	
	private boolean moveGrid(GameManager gameManager) {
		return gameManager.getGrid().get(tile1.getPosition()).equals(tile1);
	}
	/*
	@Test
	public void testGameMove() {
		GameManager gameManager=new GameManager();
		gameManager.initGrid();
		this.grid=gameManager.getGrid();
		this.tile1 = new Tile(2);
		tile1.setPosition(new Pair<>(1,1));
		this.grid.put(tile1.getPosition(), tile1);
		//gameManager.setGrid(this.grid);
		assertTrue(moveGrid(gameManager));
	}
	*/
}
