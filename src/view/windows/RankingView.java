package view.windows;

import java.io.IOException;

import game.score.RankingManager;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import view.utils.FXMLPath;

public class RankingView extends Pane{

	private static final int SCREEN_WIDTH = 900;
	private static final int SCREEN_HEIGTH = 700;
	private Rectangle background;
	private Label rankingL;
	private RankingManager rankingM;
	private Button turnBack;
	private Label title;
	private Label types;
	
	public RankingView() {
		this.rankingM= new RankingManager();
		this.background=new Rectangle();
		this.rankingL= new Label();
		this.turnBack= new Button();
		this.title=new Label();
		this.types= new Label();
		setBackgroundColor();
		setTitle();
		setTypes();
		setButtons();
		setRanking();
	}
	
	private void setTitle() {
		this.title.setText("RANKING");
		this.title.setAlignment(Pos.CENTER);
		this.title.setPrefSize(500, 75);
		this.title.getStyleClass().add("game-title");
		this.title.setLayoutX(((SCREEN_WIDTH/2)-250));
		this.getChildren().add(this.title);
	}	
	
	private void setTypes() {
		this.types.setPrefSize(500,50);
		this.types.setLayoutX((SCREEN_WIDTH/2)-250);
		this.types.setLayoutY(150);
		this.types.setAlignment(Pos.CENTER_LEFT);
		this.types.setText("");
		this.types.getStyleClass().add("ranking");
		this.getChildren().add(this.types);
	}

	private void setRanking() {
		this.rankingL.setPrefSize(500,500);
		this.rankingL.setLayoutX((SCREEN_WIDTH/2)-250);
		this.rankingL.setLayoutY(150);
		this.rankingL.setAlignment(Pos.CENTER_LEFT);
		this.rankingL.setAccessibleText(getAccessibleText());
		this.rankingL.setText(this.rankingM.getHighscoreString());
		this.rankingL.getStyleClass().add("ranking");
        this.getChildren().add(this.rankingL);
	}
	
	//this method set the background of the window
	private void setBackgroundColor() {
		this.background.setLayoutX(0);
		this.background.setWidth(SCREEN_WIDTH);
		this.background.setHeight(SCREEN_HEIGTH);		
		this.background.setFill(Color.ORANGE);
		this.background.setStroke(Paint.valueOf("#793101"));
		this.getChildren().add(this.background);
	}
	
	private void setButtons() {
		this.turnBack.setPrefSize(80, 80);
		this.turnBack.setLayoutX(800);
		this.turnBack.setLayoutY(590);		
		this.turnBack.setText("TURN\nBACK");
		this.turnBack.getStyleClass().add("turnback-button");
		this.turnBack.setOnAction(e -> pressTB());		
		this.getChildren().add(this.turnBack);
	}
	
	void pressTB(){
    	this.getChildren().clear();    	
        Parent root;
		try {
			root = FXMLLoader.load(getClass().getResource(FXMLPath.MAINMENU.getPath()));
	        this.getChildren().add(root);		        
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
}
