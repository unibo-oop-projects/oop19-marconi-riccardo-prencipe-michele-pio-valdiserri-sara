package game.logics;

/*import static game.logics.Value._0;
import static game.logics.Value._2;
import static game.logics.Value._4;
*/
import java.lang.Math;

import javafx.geometry.Pos;
import javafx.scene.control.Label;


/**
 * this class describe how the tile is made 
 * 
 * @author VALDISERRI SARA 
 *
 */

public class Tile extends Label{
	
	//private final Value value; // c'è bisogno di un campo per la position con i metodi getter and setter
	private final int value;
	private Pair<Integer,Integer> position;
	private final int squareSize = 90;
	
	public Tile(int value){
		this.position = null;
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
	
    
}

