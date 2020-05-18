package game.logics;

import controller.game.GameController;
import javafx.geometry.Pos;
import javafx.scene.control.Label;

/**
 * this class describe how the tile is made 
 * 
 * @author RICCARDO MARCONI
 *
 **/

public class BlackTile extends Label implements TileI{
	
	private final int value;
	private Pair<Integer,Integer> position;
	private boolean merged;
	
	public BlackTile(){
		this.position = null;
		final int squareSize = GameController.getSquareSize();
        setMinSize(squareSize, squareSize);
        setMaxSize(squareSize, squareSize);
        setPrefSize(squareSize, squareSize);
        setAlignment(Pos.CENTER);
		this.value=0;
		setText("x"+Integer.toString(value));
		getStyleClass().addAll("game-label", "game-blacktile");		
	}
	
	@Override
	public int getValue() {
		return value;
	}
	
	@Override
	public Pair<Integer,Integer> getPosition() {
		return position;
	}
	
	@Override
	public void setPosition(Pair<Integer,Integer> p) {
		this.position=p;
	}

	@Override
	public void setMerged(boolean b) {
		merged=b;
	}
	
	@Override
	public boolean isMerged() {
		return merged;
	}
}
