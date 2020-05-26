package game.score;

import java.util.ArrayList;

import game.logics.GameMode;

public interface Ranking {

	//void addScore(String name, int score);
	
	void addScore(String name, int score, GameMode gameMode, int size);
	
	ArrayList<Highscore> getScores();

	//String getHighscoreString();

	String getNameAtPosition(int i);

	int getScoreAtPosition(int i);

	void clear();

	boolean isPresent();
	
	ArrayList<Highscore> getHighscore();

	
}
