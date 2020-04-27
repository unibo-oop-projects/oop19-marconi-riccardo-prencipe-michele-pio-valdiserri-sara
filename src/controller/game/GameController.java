package controller.game;

import game.logics.GameManager;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import view.utils.FXMLPath;

import java.io.IOException;

import game.logics.Direction;
import game.logics.Game2048;

public class GameController extends Pane {
	
	private final static int GRID_SIZE=4;
	private boolean isKeyPressed=false;
	private GameManager gameManager;	
	
	public GameController() {
        gameManager = new GameManager(GRID_SIZE);
        getChildren().add(gameManager);
        this.addKeyListener();
        new GameLoop(); //aggiunto un gameLoop non so se va bene non ho provato a stampare gli fps,forse bisgona aggiungere in questa classe un metodo start(?) e stop(?)
    }

    private void addKeyListener() {
    	
		this.setOnKeyPressed(e->{
			if(!isKeyPressed) {
				isKeyPressed=true;
				switch(e.getCode()) {
				
				case ESCAPE: gameManager.quitGame();System.out.println("Hai premuto " + e.getCode());break;
				case S: move(Direction.DOWN);System.out.println("Hai premuto " + e.getCode());break;
				case D: move(Direction.RIGHT);System.out.println("Hai premuto " + e.getCode());break;
				case A: move(Direction.LEFT);System.out.println("Hai premuto " + e.getCode());break;
				case W: move(Direction.UP);System.out.println("Hai premuto " + e.getCode());break;
				default: System.out.println("Tasto errato: " + e.getCode() + " usa 'A' 'W' 'S' 'D' per muovere la griglia");
				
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
    
    @FXML
    void pressTurnBack(ActionEvent event) throws IOException {
    	this.getChildren().clear();
        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.MODE.getPath()));
        this.getChildren().add(root);
    }
    
    @FXML
    void pressReset(ActionEvent event) throws IOException {
    	gameManager.quitGame();
    	new GameController();
    }

	private void move(Direction direction) {
        gameManager.move(direction);
    }
	
	public GameManager getGameManager() {
		return gameManager;
	}

	
	

}
