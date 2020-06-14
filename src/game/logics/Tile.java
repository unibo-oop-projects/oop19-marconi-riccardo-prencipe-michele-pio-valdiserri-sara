package game.logics;

import java.lang.Math;
/**
 * This class describe how the tile is made.
 */

public class Tile implements TileI {

    private final static int TILE2=2;
    private final static int TILE4=4;    
    
    private final int value;
    private Pair<Integer, Integer> position;
    private boolean merged;

    public Tile(int value) {
	this.position = null;
	this.value = value;
	this.merged = false;
    }

    static Tile empty() {
	return new Tile(0);
    }

    public static Tile newRandomTile() {
	return new Tile(Math.random() < 0.3 ? TILE2 : TILE4);
    }

    public int getValue() {
	return value;
    }

    public Pair<Integer, Integer> getPosition() {
	return position;
    }

    public void setPosition(Pair<Integer, Integer> p) {
	this.position = p;
    }

    public void setMerged(boolean b) {
	merged = b;
    }

    public boolean isMerged() {
	return merged;
    }
}
