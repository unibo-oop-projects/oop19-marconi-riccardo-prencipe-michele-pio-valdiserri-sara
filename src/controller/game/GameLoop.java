package controller.game;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.List;
import java.awt.image.BufferedImage;

import game.logics.Game2048;
import game.logics.GameManager;
import game.logics.GameManagerI;
import javafx.application.Platform;
import javafx.event.Event;
import javafx.event.EventDispatchChain;
import javafx.event.EventDispatcher;
import javafx.stage.Stage;
import view.windows.GameBoard;

public class GameLoop implements Runnable{

	private volatile Thread thread;
	private GameBoard board;
	private GameManager gameManager;

	  /**
	   * Constructor.
	   * @param control 
	   * 
	   * 
	   */
	public GameLoop(GameController gameController){
		run();
	}


	  /**
	   * Start the game thread.
	   */
	  public void startGame() {
	    thread = new Thread(this);
	    thread.start();
	  }


	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}

	  /**
	  * Stop the game thread.
	  public void stopGame() {
	    thread = null;
	  }

	    @Override
	    public final void run() {
	        switch (mode) {
	        case CLASSIC:
	            this.game = new BasicGame();
	            break;
	        case STANDARD:
	            this.game = new ClassicGame();
	            break;
	        case SURVIVAL:
	            this.game = new SurvivalGame();
	            break;
	        default:
	            System.out.println("Errore. Non dovrebbe mai entrare qui.");
	            break;
	        }

	        GameManagerI.GameStatus status = null;
	        while (status != GameManagerI.GameStatus.WIN && status != GameManagerI.GameStatus.LOST) {
	            status = this.game.getStatus();

	            switch (status) {
	            case START:
	                this.game.initOnStart();
	                obs.updateAllEntities(this.game.getAllEntities());
	                break;
	            case RUNNING:
	                this.game.updateModel();
	                obs.updateAllEntities(this.game.getAllEntities());
	                obs.updateScoreLives(this.game.getScore(), this.game.getLives());
	                break;
	            case PAUSE:
	                this.obs.updateAllEntities(this.game.getAllEntities()); //utile per riaggiornare quando i PU finiscono ed il gioco è in pausa.
	                break;
	            default: //win or lost
	                break;
	            }

	            try {
	                Thread.sleep(MILLISEC_TO_REFRESH);
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        }
	        Platform.runLater(new Runnable() {
	            @Override
	            public void run() {
	                doAtEndGame();
	            }
	        });
	    }


	private void render() {
		Platform.runLater(()->{
			board.updateScore(gameManager.getScore());
			board.updateGrid(gameManager.getGrid());	
		});
	}

	private void update() {
		//non so cosa devo fare qui
	}*/

}
