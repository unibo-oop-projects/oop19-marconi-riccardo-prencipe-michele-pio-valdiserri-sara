package view.windows;

import view.utils.FXMLPath;
import view.windows.GameBoard;
import javafx.scene.layout.*;

import java.io.IOException;

import game.logics.Game2048;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
/**
 * 
 * @author VALDISERRI SARA 
 *
 */

public class EndGameView extends Pane{
	
	  private Label textFinal;
	  private Rectangle gameFinish;
	  private Button turnBack;
	  private Button reset;
	  private static final int SCREEN_WIDTH = 900;
	  private static final int SCREEN_HEIGTH = 700;
	  
	  public EndGameView(){
		  this.textFinal=new Label(); 
		  this.gameFinish= new Rectangle();
		  this.turnBack= new Button();
		  this.reset= new Button();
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
	   this.turnBack.setOnAction(e -> pressTB());		
	   this.getChildren().add(turnBack);
	   
	   this.reset.setPrefSize(80, 80);
		this.reset.setLayoutX(800);
		this.reset.setLayoutY(490);		
		this.reset.setText("RESET");
		this.reset.getStyleClass().add("reset-button");
		this.reset.setOnAction(e -> pressRT(e));		
		this.getChildren().add(reset);
    }
    
  //this method generates a new game when you press "Reset" button
  	void pressRT(ActionEvent e) {
      	Button btn = (Button)e.getSource();
          btn.getScene().getWindow().hide();
          new Game2048().startGame(GameBoard.getGridDim());
  	}

  	//this method open a FXML file when you press "Turn Back" button
  	void pressTB(){
  		System.out.println("Clicco turnback");
      	this.getChildren().clear();
          Parent root;
          
          if(GameBoard.getGridDim()==4) {
  			try {
  				root = FXMLLoader.load(getClass().getResource(FXMLPath.MODE.getPath()));
  		        this.getChildren().add(root);
  			} catch (IOException e) {
  				// TODO Auto-generated catch block
  				e.printStackTrace();
  			}
          }
          else {
          	try {
  				root = FXMLLoader.load(getClass().getResource(FXMLPath.CUSTOM.getPath()));
  		        this.getChildren().add(root);
  			} catch (IOException e) {
  				// TODO Auto-generated catch block
  				e.printStackTrace();
  			}
          }
  	}
}
    
    
