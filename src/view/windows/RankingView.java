package view.windows;

import java.io.IOException;
import java.util.ArrayList;

import game.score.Highscore;
import game.score.RankingManager;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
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
	//private Label types;
	private Group gridGroup;
	private VBox vBox;
	private ArrayList<Highscore> score;
	
	public RankingView() {
		this.rankingM= new RankingManager();
		this.background=new Rectangle();
		this.rankingL= new Label();
		this.turnBack= new Button();
		this.title=new Label();
		//this.types= new Label();
		setBackgroundColor();
		setTitle();
		createGrid();
		setButtons();
		//setTypes();
		//setRanking();
	}
	
	private void setTitle() {
		this.title.setText("RANKING");
		this.title.setAlignment(Pos.CENTER);
		this.title.setPrefSize(500, 75);
		this.title.getStyleClass().add("game-title");
		this.title.setLayoutX(((SCREEN_WIDTH/2)-250));
		this.getChildren().add(this.title);
	}	
	
	/*
	private void setTypes() {
		this.types.setPrefSize(500,50);
		this.types.setLayoutX((SCREEN_WIDTH/2)-250);
		this.types.setLayoutY(150);
		this.types.setAlignment(Pos.CENTER_RIGHT);
		this.types.setText("");
		this.types.getStyleClass().add("ranking");
		this.getChildren().add(this.types);
	}

	private void setRanking() {
		this.rankingL.setPrefSize(500,500);
		this.rankingL.setLayoutX((SCREEN_WIDTH/2)-250);
		this.rankingL.setLayoutY(150);
		this.rankingL.setAlignment(Pos.CENTER_RIGHT);
		this.rankingL.setAccessibleText(getAccessibleText());
		this.rankingL.setText(this.rankingM.getHighscoreString());
		this.rankingL.getStyleClass().add("ranking");
        this.getChildren().add(this.rankingL);
	}*/
	
	private void createGrid() {		
		GridPane gridPane = new GridPane();	    
	    gridPane.setPrefSize(750, 500);   
	    gridPane.setLayoutX((SCREEN_WIDTH/2)-375);
	    gridPane.setLayoutY(150);
	    //Setting the Grid alignment 
	    gridPane.setAlignment(Pos.CENTER);       
	    //Arranging all the nodes in the grid	    
	    this.score=rankingM.getHighscore();
	    for(int rows=0; rows<11; rows++) {
    		for(int cols=0; cols <6; cols++) {    			
    			gridPane.add(createCell(rows,cols,this.score), cols, rows); 
    		}
    	}
	    this.getChildren().add(gridPane);
    }
	
	private Label createCell(int rows, int cols, ArrayList<Highscore> score) {	
		Label cell= new Label();
		cell.setAlignment(Pos.CENTER_RIGHT);
	    cell.setPrefSize(200, 200);
		cell.getStyleClass().add("ranking-cell");
		switch(rows) {
		case 0: 
			switch(cols) {
				case 0: cell.setText("N.");break;
				case 1: cell.setText("SCORE");break;
				case 2: cell.setText("NAME");break;
				case 3: cell.setText("MODE");break;
				case 4: cell.setText("GRID SIZE");break;
			}break;
		default:
			rows=rows-1;
			switch(cols) {
				case 0: cell.setText(Integer.toString(rows+1));break;
				case 1: cell.setText(Integer.toString(score.get(rows).getScore()));break;
				case 2: cell.setText(score.get(rows).getName());break;
				case 3: cell.setText("MODE");break;
				case 4: cell.setText("GRID SIZE");break;
			}break;
		}		
        return cell;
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
