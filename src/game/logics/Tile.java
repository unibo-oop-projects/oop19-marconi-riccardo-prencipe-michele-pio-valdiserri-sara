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
	private final int squareSize = 90;
	
	
	public Tile(int value){
		setMinSize(squareSize, squareSize);
        setMaxSize(squareSize, squareSize);
        setPrefSize(squareSize, squareSize);
        setAlignment(Pos.CENTER);

		this.value=value;
		setText(Integer.toString(value));
		getStyleClass().addAll("game-label", "game-tile-" + value);		
	}
	
	boolean empty() {
		return value==0;
	}
	
	public static int randomTile(){
		return Math.random() < 0.3 ? 4 : 2;
	}
	
	public int getValue() {
		return value;
	}
}

