package controller.game;

import game.logics.GameManager;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import game.logics.Direction;

public class GameController extends Pane{
	
	private final static int GRID_SIZE=4;
	
	private GameManager gameManager;
	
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
}
