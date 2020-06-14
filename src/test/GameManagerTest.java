package test;

import static org.junit.Assert.*;

import java.util.HashMap;
import java.util.Map;

import org.junit.Test;

import game.logics.Direction;
import game.logics.GameManager;
import game.logics.GameManagerI;
import game.logics.Pair;
import game.logics.Tile;
import junit.framework.TestCase;

public class GameManagerTest extends TestCase{

	private Map<Pair<Integer,Integer>,Tile> grid=new HashMap<>();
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
		gm.moveTiles(Direction.RIGHT);
		gm.moveTiles(Direction.DOWN);
		grid=gm.getGrid();
		boolean opt1=false;
		if(grid.get(new Pair<>(0,0))!=null) {
			opt1=true;
			assertTrue(opt1);
		}
		assertFalse(opt1);		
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
	gm.initGrid();
	var tile1=new Tile(2);
	 Tile tile = Tile.newRandomTile();
	  tile.setPosition(new Pair<>(0,0));
	  tile1.setPosition(new Pair<>(0,1));
	  boolean merge=false;
	  if(tile.getValue()==tile1.getValue()){
	   if(gm.isMergeable(tile1.getPosition(),new Pair<>(0,2))==true) {
		  merge=true; 
		  assertTrue(merge);
	   }
	  }
	  assertFalse(merge);
	}
	
	
	
	@Test
	public void testWin() throws Exception{
		gm.initGrid();
		var tile1=new Tile(1024);
		tile1.setPosition(new Pair<>(0,0));
		var tile2=new Tile(1024);
		tile2.setPosition(new Pair<>(0,1));
		gm.moveTiles(Direction.DOWN);
		boolean testWin=false;
	    if(gm.getGameStatus()==GameManagerI.GameStatus.WIN) {
		 testWin=true;
		 assertTrue(testWin);
		}
	     assertFalse(testWin);
	}
	
	@Test
	public void testLost() throws Exception{
		int value=2;
		for (int i = 0; i < 4; i++){
	    	for(int j=0;j < 4; j++){
	    	 var tile=new Tile(value);
	    	 tile.setPosition(new Pair<>(i,j));
	    	 value=value*2;
	    	 if(value==2048){
	    	   value=2;
	    	 }
	        }
	    }
		 gm.moveTiles(Direction.UP);
		 boolean testLost=false;
			if(gm.getGameStatus()==GameManagerI.GameStatus.LOST) {
				testLost=true;
				assertTrue(testLost);
			}
		  assertFalse(testLost);
	  
	} 
	
	
	
	
}