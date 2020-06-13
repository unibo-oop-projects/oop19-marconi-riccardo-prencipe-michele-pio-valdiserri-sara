package game.logics;

import java.util.Map;

/**
 *
 * this is the interface for gameManager
 *
 */
public interface GameManagerI {
    
    
    /**
     * enum for the game status
     *
     */
    enum GameStatus {
	EXIT, PLAYING, WIN, LOST,
    }

    
    /**
     * this method initialize a new grid with its positions.
     */
    void initGrid();
    
    /**
     * this method start a new game with two new tile in two random positions
     */
    void startGame();

    
    /**
     * this method deals with add a new tile in random position
     * 
     * @param randomPosition
     */
    void addNewTile(Pair<Integer, Integer> randomPosition);
    
    

    /**
     * 
     * this method moves the tiles from a starting position towards its farthest
     * square in the direction with the necessary checks
     * 
     * @param direction
     */
    void moveTiles(Direction direction);

    /**
     * @return the score update
     */
    int getScore();

    
    /**
     * @return grid with updated positions
     */
    Map<Pair<Integer, Integer>, Tile> getGrid();

    
    GameStatus getGameStatus();

    /**
     * @return a new random free position 
     */
    Pair<Integer, Integer> findRandomFreePosition();

    void quitGame();

    
    /**
     * @param thisPos
     * @param nextPosition
     * @return if two tiles are mergeable
     */
    boolean isMergeable(Pair<Integer, Integer> thisPos, Pair<Integer, Integer> nextPosition);

    boolean winControl();

    boolean lostControl();

    boolean isTilesMoved();

}
