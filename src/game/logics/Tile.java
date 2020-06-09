package game.logics;

import java.lang.Math;

import controller.game.GameController;
import javafx.geometry.Pos;
import javafx.scene.control.Label;

/**
 * this class describe how the tile is made 
 * 
 * @author VALDISERRI SARA 
 *
 */

public class Tile extends Label implements TileI{
	
	private final int value;
	private Pair<Integer,Integer> position;
	private boolean merged;
	
	public Tile(int value){
		this.position = null;
		/*final int squareSize = GameController.getSquareSize();
		int gridSize=GameController.getGridDim();*/
        /*setMinSize(squareSize, squareSize);
        setMaxSize(squareSize, squareSize);
        setPrefSize(squareSize, squareSize);
        setAlignment(Pos.CENTER);*/
		this.value=value;
		/*
		setText(Integer.toString(value));
		getStyleClass().addAll("game-label", "game-tile-" + value + "-" + gridSize);*/		
	}
	
	static Tile empty() {
		return new Tile(0);
	}
	
	public static Tile newRandomTile(){
		return new Tile(Math.random() < 0.3 ? 2 : 4);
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

