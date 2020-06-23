package game.logics;

/**
 * Interface of AlternativeTile.
 */
public interface AlternativeTileI {

    /**
     * This method return the value of an alternative tile.
     * 
     * @return value
     */
    int getValue();

    /**
     * This method return the position of an alternative tile.
     * 
     * @return position
     */
    Pair<Integer, Integer> getPosition();

    /**
     * This method set the position of an alternative tile.
     * 
     * @param position
     */
    void setPosition(Pair<Integer, Integer> position);
}
