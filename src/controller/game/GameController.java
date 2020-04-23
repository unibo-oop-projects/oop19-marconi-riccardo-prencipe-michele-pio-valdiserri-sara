package controller.game;

import game.logics.GameManager;
import javafx.scene.layout.Pane;

import game.logics.Direction;

public class GameController extends Pane {
	
	private final static int GRID_SIZE=4;
	private boolean isKeyPressed=false;
	private GameManager gameManager;
	
	public GameController() {
        gameManager = new GameManager(GRID_SIZE);
        getChildren().add(gameManager);
        this.addKeyListener();
    }

    private void addKeyListener() {
    	
		this.setOnKeyPressed(e->{
			if(!isKeyPressed) {
				isKeyPressed=true;
				switch(e.getCode()) {
				
				case Q: gameManager.quitGame();break;
				case DOWN: move(Direction.DOWN);break;
				case RIGHT: move(Direction.RIGHT);break;
				case LEFT: move(Direction.LEFT);break;
				case UP: move(Direction.UP);break;
				default: System.out.println("tasto premuto " + e.getCode() + " premi le freccie per muoverti");
				
				}
			}			
		});
		
		this.setOnKeyReleased(ke->{
			isKeyPressed=false;
		});
	}

	private void move(Direction direction) {
        gameManager.move(direction);
    }
	
	public GameManager getGameManager() {
		return gameManager;
	}

}
