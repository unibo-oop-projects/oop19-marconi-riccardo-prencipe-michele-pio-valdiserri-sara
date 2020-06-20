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

    /**
     * Constructor. 
     * 
     * @param value
     */
    public Tile(int value) {
	this.position = null;
	this.value = value;
	this.merged = false;
    }

    /**
     * This method return a Tile with value '0', this tile is empty.
     * 
     * @return
     */
    static Tile empty() {
	return new Tile(0);
    }

    /**
     * This method create a new Tile, with the lowest value of the powers of 2. 
     * The value of the new tile is chosen randomly between 2 or 4.
     * 
     * @return
     */
    public static Tile newRandomTile() {
	return new Tile(Math.random() < 0.3 ? TILE2 : TILE4);
    }

    /**
     * This method return the value of the tile.
     */
    public int getValue() {
	return value;
    }

    /**
     * This method return the position of the Tile.
     */
    public Pair<Integer, Integer> getPosition() {
	return position;
    }

    /**
     *This method sets the position of the tile inside the grid.
     *
     */
    public void setPosition(Pair<Integer, Integer> p) {
	this.position = p;
    }

    /**
     * 
     */
    public void setMerged(boolean b) {
	merged = b;
    }

    /**
     * 
     */
    public boolean isMerged() {
	return merged;
    }
}
