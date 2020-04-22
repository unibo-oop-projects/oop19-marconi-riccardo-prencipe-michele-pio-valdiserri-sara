package controller.game;

import game.logics.GameManager;
import javafx.scene.layout.Pane;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;


import game.logics.Direction;

public class GameController extends Pane implements KeyListener{
	
	private final static int GRID_SIZE=4;
	private boolean isKeyPressed;
	private GameManager gameManager;
	private Direction currentDirection = null;
	
	public GameController() {
        gameManager = new GameManager(GRID_SIZE);
        getChildren().add(gameManager);
    }


    private void move(Direction direction) {
        gameManager.move(direction);
    }
	
	public GameManager getGameManager() {
		return gameManager;
	}


	@Override
	public void keyTyped(KeyEvent e) { }

	@Override
	public void keyPressed(KeyEvent e) {
		 if (!isKeyPressed) {
		      isKeyPressed = true;
		      if(e.equals(KeyEvent.VK_U)) {
				gameManager.move(Direction.UP);
				currentDirection=Direction.UP;
			}
			if(e.equals(KeyEvent.VK_DOWN)) {
				gameManager.move(Direction.DOWN);
				currentDirection=Direction.DOWN;
			}
			if(e.equals(KeyEvent.VK_LEFT)) {
				gameManager.move(Direction.LEFT);
				currentDirection=Direction.LEFT;
			}
			if(e.equals(KeyEvent.VK_RIGHT)) {
				gameManager.move(Direction.RIGHT);
				currentDirection=Direction.RIGHT;
			}
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		if(currentDirection != null) {
			isKeyPressed=false;
			currentDirection = null;
			gameManager.move(null);
		}
	}
}
