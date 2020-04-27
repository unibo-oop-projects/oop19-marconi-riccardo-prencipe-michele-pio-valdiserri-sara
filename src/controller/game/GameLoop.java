package controller.game;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.List;
import java.awt.image.BufferedImage;

import game.logics.Game2048;
import game.logics.GameManager;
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
	//serve un costruttore(?)


	  /**
	   * Start the game thread.
	   */
	  public void startGame() {
	    thread = new Thread(this);
	    thread.start();
	  }

	  /**
	  * Stop the game thread.
	  */
	  public void stopGame() {
	    thread = null;
	  }

	  @Override
	  public void run() {
	    final int fps = 100;
	    final long msPerFrame = 1000 * 1000000 / fps;
	    long lastTime = 0;
	    long elapsed;
	    int msSleep;
	    int nanoSleep;
	    final Thread thisThread = Thread.currentThread();
	    while (thread == thisThread) {
	      update();
	      render();
	      elapsed = (lastTime + msPerFrame - System.nanoTime());
	      msSleep = (int) (elapsed / 1000000);
	      nanoSleep = (int) (elapsed % 1000000);
	      if (msSleep <= 0) {
	        lastTime = System.nanoTime();
	        continue;
	      }
	      try {
	        Thread.sleep(msSleep, nanoSleep);
	      } catch (final InterruptedException e) {
	        e.printStackTrace();
	      }
	      lastTime = System.nanoTime();
	    }
	  }


	private void render() {
		Platform.runLater(()->{
			board.updateScore(gameManager.getScore());
			board.updateGrid(gameManager.getGrid());	
		});
	}


	private void update() {
		//non so cosa devo fare qui
	}

}
