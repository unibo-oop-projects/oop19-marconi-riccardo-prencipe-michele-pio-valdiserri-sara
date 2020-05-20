package game.logics;

import javafx.geometry.Pos;
import javafx.scene.control.Label;

public class AlternativeTile extends Label implements AlternativeTileI{
	
	private int value;
	private Pair<Integer,Integer> position;
	final static private int squareSize=90;
	
	public AlternativeTile(int valueI, Pair<Integer,Integer> positionI){
		super();
		this.value = valueI;
		this.position= positionI;
        setMinSize(squareSize, squareSize);
        setMaxSize(squareSize, squareSize);
        setPrefSize(squareSize, squareSize);
        setAlignment(Pos.CENTER);
		switch(value) {
			case 0: getStyleClass().addAll("game-label", "game-blacktile"); this.setText("x0");break;
			case 2: getStyleClass().addAll("game-label", "game-greentile"); this.setText("x2");break;
		}
	}
	
	@Override
	public int getValue() {
		return this.value;
	}

	@Override
	public Pair<Integer, Integer> getPosition() {
		return this.position;
	}

	@Override
	public void setPosition(Pair<Integer, Integer> p) {
		this.position=p;
	}
	
}
