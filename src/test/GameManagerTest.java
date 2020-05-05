package test;

import static org.junit.Assert.*;
import org.junit.Test;
import game.logics.GameManager;

public class GameManagerTest {	
	
	
	private boolean createGrid(final GameManager gameM) {
		return gameM.getGrid() != null;
	}
	
	@Test
	public void testGameManager() {
		GameManager gameManager=new GameManager();
		gameManager.initGrid();
		assertTrue(createGrid(gameManager));
	}
}
