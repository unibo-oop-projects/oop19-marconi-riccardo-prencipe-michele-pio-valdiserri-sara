package test;

import static org.junit.Assert.*;

import java.io.IOException;
import java.util.Map;

import org.junit.Test;
import org.junit.Before;

import game.logics.GameManager;
import game.logics.Pair;
import game.logics.Tile;
import javafx.fxml.FXMLLoader;
import junit.framework.TestCase;
import view.utils.FXMLPath;

public class GameManagerTest extends TestCase{ //extends TestCase{	

	private Map<Pair<Integer,Integer>,Tile> grid;
	private Tile tile1;
	
	private GameManager gameManagerTest;
	
	/*il metodo annotato con Befor crea un'istanza di tale prima di ogni test
	@Before 
	public void setUp() throws IOException{
		this.gameManagerTest = new GameManager(4);
	}*/
	
	private boolean createGrid(final GameManager gameM) throws IOException{
		this.grid=gameM.getGrid();
		return this.grid != null;
	}

	/*@Test
	public void testGameGrid() throws IOException{
		this.gameManagerTest=new GameManager(4);
		gameManagerTest.initGrid();
		assertTrue(createGrid(gameManagerTest));
	}*/
	
	@Test
	public void testGameGrid() {
		GameManager gameManager=new GameManager(4);
		gameManager.initGrid();
		//assertTrue(createGrid(gameManager));
	}
	
	
	private boolean moveGrid(GameManager gameManager) {
		return gameManager.getGrid().get(tile1.getPosition()).equals(tile1);
	}
	
	@Test
	public void testGameMove() throws IOException{
		GameManager gameManager=new GameManager(4);
		gameManager.initGrid();
		this.grid=gameManager.getGrid();
		this.tile1 = new Tile(2);
		tile1.setPosition(new Pair<>(1,1));
		this.grid.put(tile1.getPosition(), tile1);
		//gameManager.setGrid(this.grid);
		assertTrue(moveGrid(gameManager));
	}
	
}