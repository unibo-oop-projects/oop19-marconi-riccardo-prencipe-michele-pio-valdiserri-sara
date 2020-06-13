package game.score;

import java.io.Serializable;

import game.logics.GameMode;

public class Highscore implements Serializable {
    /**
     * 
     *
     * 
    **/
    private static final long serialVersionUID = -8908872185743083323L;
    private static final int MAX_STRING = 10;
    private String name;
    private final int score;
    private final GameMode mode;
    private final int gridSize;

    public Highscore(String name, int score, GameMode gameMode, int size) {
	if (name.length() > MAX_STRING) {
	    this.name = name.substring(0, MAX_STRING - 1);
	} else {
	    this.name = name;
	}
	this.score = score;
	this.gridSize = size;
	this.mode = gameMode;
    }

    public String getName() {
	return this.name;
    }

    public int getScore() {
	return this.score;
    }

    public GameMode getMode() {
	return this.mode;
    }

    public int getSize() {
	return this.gridSize;
    }
}
