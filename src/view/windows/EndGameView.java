package view.windows;

import view.windows.GameBoard;
import javafx.scene.layout.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class EndGameView extends Pane{
	
	  private Label textFinal;
	  private Rectangle gameFinish;
	  private Button turnBack;
	  private GameBoard board;
	  private static final int SCREEN_WIDTH = 900;
	  private static final int SCREEN_HEIGTH = 700;
	  
	  public EndGameView(){
		  this.textFinal=new Label(); 
		  this.gameFinish= new Rectangle();
		  this.turnBack= new Button();
		  this.gameFinish.setWidth(SCREEN_WIDTH);
		  this.gameFinish.setHeight(SCREEN_HEIGTH);
	  }
	
	
   public void setWin(int score) { 
	        this.gameFinish.setFill(Color.ORANGE);
			 this.textFinal.setText("YOU WIN as SCORE:\n           " + score);
			 this.textFinal.setBackground(getBackground());
			 this.textFinal.setLayoutX(170);
			 this.textFinal.setLayoutY(200);
			 this.textFinal.getStyleClass().add("game-title");
	        endGame();
			//setButtons();	
	    }   

	public void setGameOver(int score) {
		this.gameFinish.setFill(Color.BLACK);
   		this.textFinal.setText("GAME \n OVER");
   		this.textFinal.setLayoutX(320);
   	    this.textFinal.setLayoutY(200);
   		this.textFinal.getStyleClass().add("gameover-title");
   		endGame();
    }
	
    public void endGame() {
    	this.getChildren().add(gameFinish);
		this.getChildren().add(textFinal);
		setButtons();	
	}
	
	
    private void setButtons() {
       this.turnBack.setPrefSize(80, 80);
	   this.turnBack.setLayoutX(800);
	   this.turnBack.setLayoutY(590);		
	   this.turnBack.setText("TURN\nBACK");
	   this.turnBack.getStyleClass().add("turnback-button");
	   this.turnBack.setOnAction(e -> board.pressTB());		
	   this.getChildren().add(turnBack);
    }
}
    
    
