package game.logics;

import controller.game.GameController;
import javafx.geometry.Pos;

/**
 * this class describe how the tile is made 
 * 
 * @author RICCARDO MARCONI
 *
 **/

public class GreenTile extends Tile {
	
	private final int value;
	private Pair<Integer,Integer> position;
	private boolean merged;
	
	public GreenTile(int value){
		super(value);
		this.position = null;
		final int squareSize = GameController.getSquareSize();
		int gridSize=GameController.getGridDim();
        setMinSize(squareSize, squareSize);
        setMaxSize(squareSize, squareSize);
        setPrefSize(squareSize, squareSize);
        setAlignment(Pos.CENTER);
		this.value=2;
		setText("x"+Integer.toString(value));
		getStyleClass().addAll("game-label", "game-greentile-" + value + "-" + gridSize);		
	}
		
	public int getValue() {
		return value;
	}

	public Pair<Integer,Integer> getPosition() {
		return position;
	}
	
	public void setPosition(Pair<Integer,Integer> p) {
		this.position=p;
	}

	public void setMerged(boolean b) {
		merged=b;
	}
	public boolean isMerged() {
		return merged;
	}

}
