package test;

import static org.junit.Assert.*;

import java.util.Map;

import org.junit.Before;
import org.junit.Test;

import game.logics.GameManager;
import game.logics.Pair;
import game.logics.Tile;
import junit.framework.TestCase;

public class GameManagerTest extends TestCase{

	private Map<Pair<Integer,Integer>,Tile> grid;
	private Tile tile1=new Tile(2);
	private boolean testMove;
	private boolean testWin;
	private boolean testLost;
	
	private GameManager gameManagerTest;

	@Before
	 public void createGrid(){
		this.gameManagerTest= new GameManager(4);
		gameManagerTest.initGrid();
		this.grid=gameManagerTest.getGrid();
		
		this.tile1 = Tile.newRandomTile();
		tile1.setPosition(new Pair<>(1,1));
		this.grid.put(tile1.getPosition(), tile1);
		this.testMove=gameManagerTest.getGrid().get(tile1.getPosition()).equals(tile1);
		
		testWin=gameManagerTest.winControl();
		testLost=gameManagerTest.lostControl();
		
	}
	
	
	public boolean initializeGrid(){
		return this.grid != null ? true : false;
	}
	 
	@Test
	public void testGameGrid(){
		var test=initializeGrid();
		if(test==true){
			assertTrue(test);
		}
		assertFalse(test);
	}
	
	
	private boolean moveGrid() {
		return testMove;
	}
	
	
	@Test
	public void testGameMove(){
		var test=moveGrid();
		if (test==true){
		assertTrue(test);
		}
		assertFalse(test);
	}

	@Test
	public void testWin(){
	    if(testWin==true) {
	      assertTrue(testWin);
	    }
		assertFalse(testWin);
		
	}
	
	@Test
	public void testLost(){
	    if(testLost==true) {
	      assertTrue(testLost);
	    }
		assertFalse(testLost);
		
	}

}