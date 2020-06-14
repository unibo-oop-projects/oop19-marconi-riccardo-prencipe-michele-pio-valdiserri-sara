package game.logics;

/**
 * Interface of AlternativeTile.
 */
public interface AlternativeTileI {

	/**
	 * This method return the value of an alternative tile.
	 * 
	 * @return
	 */
	int getValue();

	/**
	 * This method return the position of an alternative tile.
	 * 
	 * @return
	 */
	Pair<Integer, Integer> getPosition();

	/**
	 * This method set the position of an alternative tile.
	 * 
	 * @param p
	 */
	void setPosition(Pair<Integer, Integer> p);
}
