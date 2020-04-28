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
<<<<<<< HEAD
	private Pair<Integer,Integer> position;
	/*public final static Tile TWO = new Tile(_2);
    public final static Tile FOUR = new Tile(_4);*/

  /*
    public Tile(Value value){
    	final int squareSize = 90;
        setMinSize(squareSize, squareSize);
        setMaxSize(squareSize, squareSize);
        setPrefSize(squareSize, squareSize);
        setAlignment(Pos.CENTER);

        this.value = value;
        setText(""+value.getValue());
        getStyleClass().addAll("game-label", "game-tile-" + value.getValue());
    }
    */
	public Tile(int value){
		this.position = null;
		final int squareSize = 90;
        setMinSize(squareSize, squareSize);
=======
	private final int squareSize = 90;
	
	
	public Tile(int value){
		setMinSize(squareSize, squareSize);
>>>>>>> a6b9eff721774b4e66fc7a3c158537dd34bd8b66
        setMaxSize(squareSize, squareSize);
        setPrefSize(squareSize, squareSize);
        setAlignment(Pos.CENTER);

		this.value=value;
<<<<<<< HEAD
		setText(""+value);
		 getStyleClass().addAll("game-label", "game-tile-" + value);
		
=======
		setText(Integer.toString(value));
		getStyleClass().addAll("game-label", "game-tile-" + value);		
>>>>>>> a6b9eff721774b4e66fc7a3c158537dd34bd8b66
	}
	
<<<<<<< HEAD

    /**
     * test the tile is empty or not. empty means it's value field is Value._0.
     */
	/*
    boolean empty() {
       return value == _0;
    }
    */
	static Tile empty() {
		return new Tile(0);
	}

    /**
     * This method generate random the value of the new Tile
     * 
     */
	/*
    public static Tile randomTile() {
        return Math.random() < 0.3 ? FOUR : TWO;
    }
    */
	public static Tile newRandomTile(){
		return new Tile(Math.random() < 0.3 ? 4 : 2);
=======
	boolean empty() {
		return value==0;
	}
	
	public static int randomTile(){
		return Math.random() < 0.3 ? 4 : 2;
>>>>>>> a6b9eff721774b4e66fc7a3c158537dd34bd8b66
	}
	
	public int getValue() {
		return value;
	}
<<<<<<< HEAD

	public Pair<Integer,Integer> getPosition() {
		return position;
	}
	
	public void setPosition(Pair<Integer,Integer> p) {
		this.position=p;
	}
	
    
=======
>>>>>>> a6b9eff721774b4e66fc7a3c158537dd34bd8b66
}

