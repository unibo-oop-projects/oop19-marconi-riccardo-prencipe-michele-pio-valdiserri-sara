package game.score;

import java.util.ArrayList;

public interface Ranking {

	void addScore(String name, int score);

	ArrayList<Highscore> getScores();

	//String getHighscoreString();

	String getNameAtPosition(int i);

	int getScoreAtPosition(int i);

	void clear();

	boolean isPresent();
	
	ArrayList<Highscore> getHighscore();
}
