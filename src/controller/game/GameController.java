package controller.game;

import game.logics.GameManager;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;

import java.awt.event.KeyEvent;

import game.logics.Direction;

public class GameController extends Pane {
	
	private final static int GRID_SIZE=4;
	private boolean isKeyPressed=false;
	private GameManager gameManager;	
	private KeyCode control=KeyCode.CONTROL;
	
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
				
				case ESCAPE: gameManager.quitGame();System.out.println("tasto premuto " + e.getCode());break;
				case S: move(Direction.DOWN);System.out.println("tasto premuto " + e.getCode());break;
				case D: move(Direction.RIGHT);System.out.println("tasto premuto " + e.getCode());break;
				case A: move(Direction.LEFT);System.out.println("tasto premuto " + e.getCode());break;
				case W: move(Direction.UP);System.out.println("tasto premuto " + e.getCode());break;
				default: System.out.println("tasto premuto " + e.getCode() + " premi le freccie per muoverti");
				
				}
			}			
		});
		
		this.setOnKeyReleased(ke->{
			isKeyPressed=false;
		});
		
		this.setOnKeyTyped(e ->{
			if(isKeyPressed) {
				//TODO
			}
		});
	}

	private void move(Direction direction) {
        gameManager.move(direction);
    }
	
	public GameManager getGameManager() {
		return gameManager;
	}

}
