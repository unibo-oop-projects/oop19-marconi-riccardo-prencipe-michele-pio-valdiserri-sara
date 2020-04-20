package view.windows;

import java.awt.Insets;

import game.logics.Tile;
import game.logics.Value;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;


public class GameBoard extends Pane{
	
	private int gridSize;
	private int ROWS;
	private int COLS;
	private static int cellsDim=100;	
	private Group gridGroup;
	
	public GameBoard(int gridSize) {
		this.gridSize=gridSize;
		this.ROWS=gridSize;
		this.COLS=gridSize;
		setBackgroundColor();
		setTitle();
		setScore();
		setPoints();
		createGrid();
		setButtons();
	}

	private void setPoints() {
		Label points = new Label();
		points.setText("0");
		points.setAlignment(Pos.CENTER);
		points.getStyleClass().add("game-points");
		points.setPrefSize(100, 70);
		points.setLayoutY(120);
		points.setLayoutX((885/2)-50);
		this.getChildren().add(points);
	}

	private void setButtons() {
		Button turnBack= new Button();
		turnBack.setPrefSize(100, 40);
		turnBack.setLayoutX(750);
		turnBack.setLayoutY(590);		
		turnBack.setText("TURN BACK");
		turnBack.getStyleClass().add("turnback-button");
		this.getChildren().add(turnBack);
		
		Button reset= new Button();
		reset.setPrefSize(100, 40);
		reset.setLayoutX(750);
		reset.setLayoutY(530);		
		reset.setText("RESET");
		reset.getStyleClass().add("reset-button");
		this.getChildren().add(reset);
	}

	private void setScore() {
		Label score = new Label();
		score.setText("SCORE:");
		score.setAlignment(Pos.CENTER);
		score.getStyleClass().add("game-score");
		score.setPrefSize(200, 100);
		score.setLayoutY(55);
		score.setLayoutX((885/2)-100);
		this.getChildren().add(score);
	}

	private void setTitle() {
		Label title = new Label();
		title.setText("CLASSIC MODE");
		title.setAlignment(Pos.CENTER);
		title.setPrefSize(500, 75);
		title.getStyleClass().add("game-title");
		title.setLayoutX(((885/2)-250));
		this.getChildren().add(title);
	}
	
	private Rectangle createCell(int i, int j) {
        var cell = new Rectangle(i * cellsDim, j * cellsDim, cellsDim,cellsDim);
        cell.getStyleClass().add("game-grid-cell");
        return cell;
	}

    private void createGrid() {
        gridGroup=new Group();
        var vBox=new VBox();
    	for(int i=0;i<ROWS;i++) {
    		for(int j=0;j<ROWS;j++) {
    			gridGroup.getChildren().add(createCell(j,i));
    		}
    	}

        gridGroup.setManaged(false);
        gridGroup.setLayoutX(0);
        gridGroup.setLayoutY(0);

        var hBottom = new HBox();
        hBottom.getStyleClass().add("game-backGrid");
        hBottom.setMinSize(450,450);
        hBottom.setPrefSize(450, 450);
        hBottom.setMaxSize(450, 450);
        hBottom.getChildren().add(gridGroup);

        vBox.getChildren().add(hBottom);
        vBox.setLayoutX((885-cellsDim*ROWS)/2);
        vBox.setLayoutY(225);
        this.getChildren().add(vBox);
    }
	

	private void setBackgroundColor() {
		Rectangle background=new Rectangle();
		background.setLayoutX(0);
		background.setWidth(885);
		background.setHeight(662);		
		background.setFill(Color.ORANGE);
		background.setStroke(Paint.valueOf("#793101"));
		this.getChildren().add(background);
	}

	
	
	public void startGame() {
		Tile tile=new Tile(Value._1024);
		gridGroup.getChildren().add(tile);
	}
		
}
