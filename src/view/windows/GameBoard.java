package view.windows;
import java.awt.Font;

import game.logics.Tile;
import game.logics.Value;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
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
	
	public GameBoard(int gridSize) {
		this.gridSize=gridSize;
		this.ROWS=gridSize;
		this.COLS=gridSize;
		setBackgroundColor();
		setGrid();
	}

	private void setGrid() {
		GridPane grid = new GridPane();
		grid.setGridLinesVisible(true);
		grid.setPrefSize(ROWS*100, ROWS*100);
		grid.setLayoutX(250);
		grid.setLayoutY(250);
		Rectangle cells;
		for (int i=0; i<ROWS; i++) {
			for (int j=0; j<COLS; j++) {
				cells = new Rectangle();
				cells.setWidth(100);
				cells.setHeight(100);
				cells.setFill(Color.valueOf("beige"));
				grid.add(cells,i,j);
			}			
		}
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
		Tile tile=new Tile(Value._1024);
		this.getChildren().add(tile);
	}
		
}
