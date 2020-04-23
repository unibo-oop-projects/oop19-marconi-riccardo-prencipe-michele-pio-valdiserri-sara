package controller.game;

import game.logics.GameManager;
import javafx.scene.layout.Pane;
import game.logics.Direction;


public class GameController extends Pane {
	
	private final static int GRID_SIZE=4;
	private boolean isKeyPressed;
	private GameManager gameManager;
	
	public GameController() {
        gameManager = new GameManager(GRID_SIZE);
        getChildren().add(gameManager);
		this.addKeyListener();
    }

    private void move(Direction direction) {
        gameManager.move(direction);
    }
	
	public GameManager getGameManager() {
		return gameManager;
	}
	
	private void addKeyListener() {
		
		gameManager.getScene().setOnKeyPressed(e -> {			
			if (!isKeyPressed) {
			      isKeyPressed = true;
			      switch(e.getCode()) {			      
			      	case Q: gameManager.quitGame(); break;
			      	case UP: move(Direction.UP); break;
			      	case DOWN: move(Direction.DOWN); break;
			      	case LEFT: move(Direction.LEFT); break;
			      	case RIGHT: move(Direction.RIGHT); break;
			      	default: System.out.println("Premere un tasto"); break;
			      }
			}
		});		
		
		gameManager.getScene().setOnKeyReleased(e -> {
				isKeyPressed=false;
		});
		
	}
}
