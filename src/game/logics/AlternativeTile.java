package game.logics;

import javafx.geometry.Pos;
import javafx.scene.control.Label;

public class AlternativeTile implements AlternativeTileI{
	
	private int value;
	private Pair<Integer,Integer> position;
	final static private int squareSize=90;
	
	public AlternativeTile(int valueI, Pair<Integer,Integer> positionI){
		this.value = valueI;
		this.position= positionI;
        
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
