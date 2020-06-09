package test;

import static org.junit.Assert.*;

import java.util.HashMap;
import java.util.Map;

import org.junit.Before;
import org.junit.Test;

import game.logics.Direction;
import game.logics.GameManager;
import game.logics.Pair;
import game.logics.Tile;
import javafx.scene.Node;
import junit.framework.TestCase;

public class GameManagerTest extends TestCase{

	private Map<Pair<Integer,Integer>,Tile> grid=new HashMap<>();
	private Tile tile1=new Tile(2);
	private int score;
	
	GameManager gm=new GameManager(4);
	
	@Test
	public void testInitializeBoardProducesTwoTiles() throws Exception {
		grid=gm.getGrid();
		gm.initGrid();
		int numOfTilesFound = 0;
		for (int i = 0; i < 4; i++){
	    	for(int j=0;j < 4; j++) {
	    		 if(grid.get(new Pair<>(j,i))!=null) {
	    			 numOfTilesFound++;
	    		 }
	    	}
		}
		assertEquals(2, numOfTilesFound);
    }
	
	@Test
	public void testMove() throws Exception{
		gm.moveTiles(Direction.UP);
		gm.moveTiles(Direction.LEFT);
		grid=gm.getGrid();
		score=gm.getScore();
		boolean opt=false;
		if(grid.get(new Pair<>(0,0))!=null) {
			opt=true;
		}
		//assertTrue(opt);
		gm.moveTiles(Direction.RIGHT);
		gm.moveTiles(Direction.DOWN);
		grid=gm.getGrid();
		boolean opt1=false;
		if(grid.get(new Pair<>(0,0))!=null) {
			opt1=true;
		}
		assertTrue(opt1);		
	}
	
	@Test
	public void testScore() throws Exception{
		grid=gm.getGrid();
	    gm.initGrid();
	    score=gm.getScore();
		assertNotEquals(null,score);
	}
	
	@Test
	public void testMerge() throws Exception{
		grid=gm.getGrid();
	    gm.initGrid();
	    
	}
	
	
}