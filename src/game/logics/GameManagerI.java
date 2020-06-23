package game.logics;

import java.util.Map;

/**
 *
 * This is the interface for gameManager.
 *
 */
public interface GameManagerI {

    /**
     * Enumeration for the game status.
     *
     */
    enum GameStatus {
        EXIT, PLAYING, WIN, LOST,
    }

    /**
     * This method initialize a new grid with its positions.
     */
    void initGrid();

    /**
     * This method start a new game with two new tile in two random positions.
     */
    void startGame();

    /**
     * This method deals with add a new tile in random position.
     * 
     * @param randomPosition
     */
    void addNewTile(Pair<Integer, Integer> randomPosition);

    /**
     * 
     * This method moves the tiles from a starting position towards its farthest
     * square in the direction with the necessary checks.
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

    /**
     * This method return the game status.
     * 
     * @return gameStatus
     */
    GameStatus getGameStatus();

    /**
     * @return a new random free position
     */
    Pair<Integer, Integer> findRandomFreePosition();

    /**
     * This method allow to quit the game.
     */
    void quitGame();

    /**
     * @param thisPos
     * @param nextPosition
     * @return if two tiles are merge able.
     */
    boolean isMergeable(Pair<Integer, Integer> thisPos, Pair<Integer, Integer> nextPosition);

    /**
     * @return if you are won
     */
    boolean winControl();

    /**
     * @return if you are lost
     */
    boolean lostControl();

    /**
     * @return if tile were moved
     */
    boolean isTileMoved();

}
