package test;

import static org.junit.Assert.*;

import java.util.HashMap;
import java.util.Map;

import org.junit.Test;

import game.logics.Direction;
import game.logics.GameManager;
import game.logics.Pair;
import game.logics.Tile;
import junit.framework.TestCase;

/**
 *This type of class is dedicated to verifying the correct functioning of the relative logical class.
 *
 */
public class GameManagerTest extends TestCase {

	private Map<Pair<Integer, Integer>, Tile> grid = new HashMap<>();
	private int score;

	GameManager gm = new GameManager(4);

	/**
	 * This method represent the test to set the initialize grid.
	 * 
	 * @throws Exception
	 */
	@Test
	public void testInitializeBoardProducesTwoTiles() throws Exception {
		grid = gm.getGrid();
		gm.initGrid();
		int numOfTilesFound = 0;
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				if (grid.get(new Pair<>(j, i)) != null) {
					numOfTilesFound++;
				}
			}
		}
		assertEquals(2, numOfTilesFound);
	}

	/**
	 * This method is for the test the move of the tile. 
	 * 
	 * @throws Exception
	 */
	@Test
	public void testMove() throws Exception {
		gm.moveTiles(Direction.UP);
		gm.moveTiles(Direction.LEFT);
		grid = gm.getGrid();
		score = gm.getScore();
		boolean opt = false;
		if (grid.get(new Pair<>(0, 0)) != null) {
			opt = true;
		}
		gm.moveTiles(Direction.RIGHT);
		gm.moveTiles(Direction.DOWN);
		grid = gm.getGrid();
		boolean opt1 = false;
		if (grid.get(new Pair<>(0, 0)) != null) {
			opt1 = true;
			assertTrue(opt1);
		}
		assertFalse(opt1);
	}

	/**
	 * This method test the score. 
	 * 
	 * @throws Exception
	 */
	@Test
	public void testScore() throws Exception {
		grid = gm.getGrid();
		gm.initGrid();
		score = gm.getScore();
		assertNotEquals(null, score);
	}

	/**
	 * This method test the merge between two tiles into a new tile with the 
	 * following power of two.
	 * 
	 * @throws Exception
	 */
	@Test
	public void testMerge() throws Exception{
	  grid.clear();
	  gm.initGrid();
	  grid=gm.getGrid();
	  var tile1=new Tile(2);
	  tile1.setPosition(new Pair<>(0,1));
	  grid.put(tile1.getPosition(), tile1);
	  Tile tile = new Tile(2);
	  tile.setPosition(new Pair<>(0,0));
	  grid.put(tile.getPosition(), tile);
	  assertTrue(gm.isMergeable(tile1.getPosition(),tile.getPosition()));
	}
	

	/**
	 * This method is for test the case if the user win the game.
	 * 
	 * @throws Exception
	 */
	@Test
	public void testWin() throws Exception {
		grid.clear();
		gm.initGrid();
		grid=gm.getGrid();
		var tile1 = new Tile(1024);
		tile1.setPosition(new Pair<>(0,0));
		grid.put(tile1.getPosition(), tile1);
		var tile2 = new Tile(1024);
		tile2.setPosition(new Pair<>(0,1));
		grid.put(tile2.getPosition(), tile2);
		gm.moveTiles(Direction.DOWN);
		assertTrue(gm.winControl());
	}
    
	
	
	/**
	 * This method is for test the case if the user lost the game 
	 * 
	 * @throws Exception
	 */
	@Test
	public void testLost() throws Exception {
		grid.clear();
		gm.initGrid();
		grid=gm.getGrid();
		int value = 2;
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				var tile = new Tile(value);
				grid.put(new Pair<>(i,j),tile);
				tile.setPosition(new Pair<>(i, j));
				value = value * 2;
				if (value == 2048) {
					value = 2;
				}
			}
		}
		assertTrue(gm.lostControl());
	}

}