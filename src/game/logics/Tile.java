package game.logics;

import java.lang.Math;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import view.windows.GameBoard;


/**
 * this class describe how the tile is made 
 * 
 * @author VALDISERRI SARA 
 *
 */

public class Tile extends Label{
	
	private final int value;
	private Pair<Integer,Integer> position;
<<<<<<< HEAD
	private final int squareSize = 90;
	private boolean merged;
=======
	
>>>>>>> 10515b66dfa0136142398652b2bda41813787cb9
	
	public Tile(int value){
		this.position = null;
		final int squareSize = GameBoard.getCellSize();
        setMinSize(squareSize, squareSize);
        setMaxSize(squareSize, squareSize);
        setPrefSize(squareSize, squareSize);
        setAlignment(Pos.CENTER);

		this.value=value;
		setText(Integer.toString(value));
		getStyleClass().addAll("game-label", "game-tile-" + value);
		
	}
	
	static Tile empty() {
		return new Tile(0);
	}
	
	public static Tile newRandomTile(){
		return new Tile(Math.random() < 0.3 ? 4 : 2);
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

