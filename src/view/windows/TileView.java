package view.windows;

import game.logics.Tile;
import javafx.geometry.Pos;
import javafx.scene.control.Label;

public class TileView extends Label{

	public TileView(Tile tile, int squareSize, int gridSize) {
		this.setMinSize(squareSize, squareSize);
        this.setMaxSize(squareSize, squareSize);
        this.setPrefSize(squareSize, squareSize);
        this.setAlignment(Pos.CENTER);
		int value=tile.getValue();
		this.setText(Integer.toString(value));
		this.getStyleClass().addAll("game-label", "game-tile-" + value + "-" + gridSize);
	}	

}
