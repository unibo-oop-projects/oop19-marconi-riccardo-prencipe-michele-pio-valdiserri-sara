package game.logics;

/**
 * This class describe the alternative tile of the game.
 */
public class AlternativeTile implements AlternativeTileI {

    private int value;
    private Pair<Integer, Integer> position;

    /**
     * Constructor.
     * 
     * @param valueI
     * @param positionI
     */
    public AlternativeTile(int valueI, Pair<Integer, Integer> positionI) {
	this.value = valueI;
	this.position = positionI;

    }

    @Override
    public int getValue() {
	return this.value;
    }

    @Override
    public Pair<Integer, Integer> getPosition() {
	return this.position;
    }

    @Override
    public void setPosition(Pair<Integer, Integer> p) {
	this.position = p;
    }

}
