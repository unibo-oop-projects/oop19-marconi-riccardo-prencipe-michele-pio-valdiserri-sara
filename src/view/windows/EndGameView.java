package view.windows;

import view.utils.FXMLPath;
import view.utils.ImageViewObject;
import view.windows.GameBoard;
import javafx.scene.layout.*;
import javafx.scene.control.TextArea;
import java.io.IOException;
import javafx.scene.layout.VBox;
import game.logics.Game2048;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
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
	  private static final int SCREEN_WIDTH = 900;
	  private static final int SCREEN_HEIGTH = 700;
	  
	  public EndGameView(){
		  this.textFinal=new Label(); 
		  this.txtLogin= new Label();
		  this.gameFinish= new Rectangle();
		  this.turnBack= new Button();
		  this.reset= new Button();
		  this.save= new Button();
		  this.gameFinish.setWidth(SCREEN_WIDTH);
		  this.gameFinish.setHeight(SCREEN_HEIGTH);
	  }
	
	
   public void setWin(int score) { 
	        this.gameFinish.setFill(Color.ORANGE);
			 this.textFinal.setText("YOU WIN as SCORE:\n           " + score);
			 this.textFinal.setBackground(getBackground());
			 this.textFinal.setLayoutX(170);
			 this.textFinal.setLayoutY(180);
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
    	this.txtLogin.setText("Insert your Username here to save your score:");
   		this.txtLogin.setLayoutX(150);
   		this.txtLogin.setLayoutY(450);
   		this.txtLogin.getStyleClass().add("game-score");
    	this.getChildren().add(gameFinish);
    	insertUsername();
		this.getChildren().add(textFinal);
		this.getChildren().add(txtLogin);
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
		
		 /*this.save.setPrefSize(120, 80);
		 this.save.setLayoutX(300);
		 this.save.setLayoutY(510);		
		 this.save.setText("SAVE");
		 this.save.getStyleClass().add("reset-button");
		 this.save.setOnAction(e -> insertUsername());	
		 this.getChildren().add(save);*/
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
  	
  	public void insertUsername(){
  		TextArea textArea = new TextArea();
  		textArea.textProperty();
        VBox vbox = new VBox(textArea);
        vbox.setPrefSize(400,70);
        vbox.setLayoutX(200);
        vbox.setLayoutY(510);
        this.getChildren().add(vbox);
        
  		/*Stage stage= new Stage();
        stage.setTitle("Login");
		stage.setResizable(false);
		stage.setHeight(150);
		stage.setWidth(400);
		stage.getIcons().add(ImageViewObject.LOGO.getImage());
		
        TextArea textArea = new TextArea();

        VBox vbox = new VBox(textArea);
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();*/
    }
}
    
    
