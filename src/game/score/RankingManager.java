package game.score;

import java.util.ArrayList;

import game.logics.GameMode;

/**
 * This is interface to memorize data in a file.
 *
 */
public interface RankingManager {

    /**
     * This method add a score.
     * 
     * @param name
     * @param score
     * @param gameMode
     * @param size
     */
    void addScore(String name, int score, GameMode gameMode, int size);

    /**
     * 
     * @param i
     * @return the name at position i
     */
    String getNameAtPosition(int i);

    /**
     * @param i
     * @return the score at position i
     */
    int getScoreAtPosition(int i);

    /**
     * Clear the file.
     */
    void clear();

    /**
     * @return if the file is present
     */
    boolean isPresent();

    /**
     * @return the array list of all scores
     */
    ArrayList<HighScore> getHighscore();

}
