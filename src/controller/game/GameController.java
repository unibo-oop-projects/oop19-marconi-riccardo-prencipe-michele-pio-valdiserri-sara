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

        getStyleClass().addAll("game-root");        
        addKeyHandlers();
        addSwipeHandlers();
    }

    private BooleanProperty cmdCtrlKeyPressed = new SimpleBooleanProperty(false);

    private void addKeyHandlers() {
        setOnKeyPressed(ke -> {
            var keyCode = ke.getCode();
            switch (keyCode) {
                case CONTROL:
                case COMMAND: cmdCtrlKeyPressed.set(true); break;
                case Q: if(!cmdCtrlKeyPressed.get()) gameManager.quitGame(); break;
                default: if(keyCode.isArrowKey()) move(Direction.valueFor(keyCode)); break;
            }
        });

        setOnKeyReleased(ke -> {
            var keyCode = ke.getCode();

            if (keyCode.equals(KeyCode.CONTROL) || keyCode.equals(KeyCode.COMMAND)) {
                cmdCtrlKeyPressed.set(false);
                return;
            }
        });
    }

    private void addSwipeHandlers() {
        setOnSwipeUp(e -> move(Direction.UP));
        setOnSwipeRight(e -> move(Direction.RIGHT));
        setOnSwipeLeft(e -> move(Direction.LEFT));
        setOnSwipeDown(e -> move(Direction.DOWN));
    }

    private void move(Direction direction) {
        gameManager.move(direction);
    }
	
	public GameManager getGameManager() {
		return gameManager;
	}
}
