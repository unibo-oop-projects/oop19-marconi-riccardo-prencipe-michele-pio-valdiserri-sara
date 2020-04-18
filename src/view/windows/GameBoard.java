package view.windows;
import java.awt.Font;

import javax.swing.JButton;

import com.sun.javafx.text.TextLine;

import game.logics.Tile;
import game.logics.Value;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.OverrunStyle;
import javafx.scene.layout.Background;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.TextAlignment;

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
		setGrid();
		setButtons();
	}

	private void setButtons() {
		Button turnBack= new Button();
		turnBack.setPrefSize(100, 40);
		turnBack.setLayoutX(768);
		turnBack.setLayoutY(595);		
		turnBack.setText("TURN BACK");
		turnBack.getStyleClass().add("turnback-button");
		this.getChildren().add(turnBack);
		
		Button reset= new Button();
		reset.setPrefSize(100, 40);
		reset.setLayoutX(768);
		reset.setLayoutY(530);		
		reset.setText("RESET");
		reset.getStyleClass().add("reset-button");
		this.getChildren().add(reset);
	}

	private void setScore() {
		Label score = new Label();
		score.setText("SCORE:");
		score.getStyleClass().add("game-score");
		score.autosize();
		score.setLayoutY(90);
		score.setLayoutX(390);
		this.getChildren().add(score);
	}

	private void setTitle() {
		Label title = new Label();
		title.setText("CLASSIC MODE");
		title.getStyleClass().add("game-title");
		title.autosize();
		title.setLayoutX((210));
		title.setTextAlignment(TextAlignment.CENTER);
		this.getChildren().add(title);
	}

	private void setGrid() {
		GridPane grid = new GridPane();
		grid.setPrefSize(COLS*50, ROWS*50);
		Rectangle cells;
		for (int i=0; i<ROWS; i++) {
			for (int j=0; j<COLS; j++) {
				cells = new Rectangle();
				cells.getStyleClass().add("game-grid-cell");
				grid.add(cells,i,j);
			}			
		}
		grid.setLayoutX((885 - cellsDim*COLS)/2);
		grid.setLayoutY(200);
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
