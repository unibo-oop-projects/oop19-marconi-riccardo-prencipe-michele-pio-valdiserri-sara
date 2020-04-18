package view.windows;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

public class GameBoard extends Pane{
	
	private int gridSize;
	private int ROWS;
	private int COLS;
	private static int cellsDim=90;	
	
	public GameBoard(int gridSize) {
		this.gridSize=gridSize;
		this.ROWS=gridSize;
		this.COLS=gridSize;
		setBackgroundColor();
		setTitle();
		setScore();
		setPoints();
		setGrid();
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

	private void setGrid() {
		GridPane grid = new GridPane();
		grid.setMaxSize(COLS*50, ROWS*50);
		grid.setAlignment(Pos.CENTER);
		Rectangle cells;
		for (int i=1; i<ROWS; i++) {
			for (int j=1; j<COLS; j++) {
				cells = new Rectangle();
				cells.getStyleClass().add("game-grid-cell");
				grid.add(cells,i,j);
			}			
		}
		grid.setLayoutX((885 - cellsDim*(COLS-1))/2);
		grid.setLayoutY(270);
		grid.getStyleClass().add("game-grid");
		grid.setGridLinesVisible(true);
		this.getChildren().add(grid);
	}

	private void setBackgroundColor() {
		Rectangle background = new Rectangle();
		background.setLayoutX(0);
		background.setWidth(885);
		background.setHeight(662);		
		background.setFill(Color.ORANGE);
		background.setStroke(Paint.valueOf("#793101"));
		this.getChildren().add(background);
	}

	public void startGame() {
	}
		
}
