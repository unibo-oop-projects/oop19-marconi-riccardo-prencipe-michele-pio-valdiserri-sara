package view.windows;

import view.utils.FXMLPath;
import javafx.scene.layout.*;
import javafx.scene.control.TextArea;
import java.io.IOException;
import controller.game.GameController;
import game.logics.Game2048;
import game.logics.GameManagerI;
import game.logics.GameMode;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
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
	  private Label txtLogin;
	  private Rectangle gameFinish;
	  private Button turnBack;
	  private Button reset;
	  private Button save;
	  private TextArea textArea;
	  private GameMode mode;
	  private GameController controller;
	  private GameManagerI.GameStatus status;
	  //private TextArea ranking;
	  private static final int SCREEN_WIDTH = 900;
	  private static final int SCREEN_HEIGTH = 700;  
	  
	  
	  
	  public EndGameView(GameMode gameMode,GameController gameController){
		  this.textFinal=new Label(); 
		  this.txtLogin= new Label();
		  this.gameFinish= new Rectangle();
		  this.turnBack= new Button();
		  this.reset= new Button();
		  this.save= new Button();
		  this.mode=gameMode;
		  this.textArea = new TextArea();
		  this.status=gameController.getGameStatus();
		  this.gameFinish.setWidth(SCREEN_WIDTH);
		  this.gameFinish.setHeight(SCREEN_HEIGTH);
		  this.controller=gameController;
	  }	
	
   public void setWin(int score) { 
	        this.gameFinish.setFill(Color.ORANGE);
	        this.textFinal.setPrefSize(500, 200);
			 this.textFinal.setText("  YOU WIN!\nSCORE: " + score);
			 this.textFinal.setBackground(getBackground());
			 this.textFinal.setAlignment(Pos.CENTER);
			 this.textFinal.setLayoutX((SCREEN_WIDTH/2)-250);
			 this.textFinal.setLayoutY(180);
			 this.textFinal.getStyleClass().add("game-title");
			 this.gameFinish.setOpacity(0.7);
	        endGame();
	    }

	public void setLost(int score) {
		this.gameFinish.setFill(Color.BLACK);
		this.textFinal.setAlignment(Pos.CENTER);
   		this.textFinal.setText("GAME \n OVER");
   		this.textFinal.setLayoutX(320);
   	    this.textFinal.setLayoutY(150);
   		this.textFinal.getStyleClass().add("gameover-title");
   		this.gameFinish.setOpacity(0.7);
   		endGame();
    }
	
    public void endGame() {
    	this.txtLogin.setText("INSERT YOUR USERNAME HERE\n       TO SAVE YOUR SCORE:");
    	this.txtLogin.setPrefSize(500, 100);
    	this.txtLogin.setAlignment(Pos.CENTER);
   		this.txtLogin.setLayoutX((SCREEN_WIDTH/2)-250);
   		this.txtLogin.setLayoutY(450);   		
   		switch(this.status) {
   		case WIN: this.txtLogin.getStyleClass().add("gamewin-words");break;
   		case LOST: this.txtLogin.getStyleClass().add("gameover-words");break;
   		default: break;
		}
    	this.getChildren().add(gameFinish);
    	insertUsername();
		this.getChildren().add(textFinal);
		this.getChildren().add(txtLogin);
		//ranking();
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
		
		 this.save.setPrefSize(70, 40);
		 this.save.setLayoutX(600);
		 this.save.setLayoutY(580);		
		 this.save.setText("SAVE");
		 this.save.getStyleClass().add("reset-button");
		 this.save.setOnAction(e -> pressSave());
		 this.getChildren().add(save);
    }

  //this method generates a new game when you press "Reset" button
  	void pressRT(ActionEvent e) {
      	Button btn = (Button)e.getSource();
          btn.getScene().getWindow().hide();
          new Game2048().startGame(GameController.getGridDim(),this.mode);
  	}

  	//this method open a FXML file when you press "Turn Back" button
  	void pressTB(){
  		System.out.println("Clicco turnback");
      	this.getChildren().clear();
          Parent root;
          
          if(GameController.getGridDim()==4) {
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
  	
  	void pressSave() {
  		this.controller.addRankingScore(textArea.getText().toString());
  		this.save.setDisable(true);
  		//ranking.setText(controller.getRankingManager().getHighscoreString());
  		System.out.println("Salvato");
  	}
  	
  	public void insertUsername(){
  		textArea.setPrefSize(350,40);
        textArea.setLayoutX((SCREEN_WIDTH/2)-220);
        textArea.setLayoutY(580);
        textArea.setAccessibleText(getAccessibleText());
        this.getChildren().add(textArea);
    }
  	
  	/*
  	public void ranking(){
  		ranking.setPrefSize(350,40);
        ranking.setLayoutX(0);
        ranking.setLayoutY(0);
        ranking.setAccessibleText(getAccessibleText());
        this.getChildren().add(ranking);
    }*/
}
    
    
