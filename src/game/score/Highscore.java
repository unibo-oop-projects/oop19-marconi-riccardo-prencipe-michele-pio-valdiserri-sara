package game.score;

import java.io.Serializable;

public class Highscore implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8908872185743083323L;
	
	private static final int MAX_STRING = 10;
	private String name;
	private final int score;
	
	public Highscore(String name, int score) {
		  if (name.length() > MAX_STRING) {
		      this.name = name.substring(0, MAX_STRING - 1);
		    } else {
		      this.name = name;
		    }
		    this.score = score;
	}

	public String getName() {
		return name;
	}

	public int getScore() {
		return score;
	}
	
	  @Override
	  public String toString() {
	    return name + " has scored: " + score;
	  }

	
	

}
