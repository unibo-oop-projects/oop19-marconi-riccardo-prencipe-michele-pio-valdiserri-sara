package game.logics;

public interface TileI {

    int getValue();

    Pair<Integer, Integer> getPosition();

    void setPosition(Pair<Integer, Integer> p);

    void setMerged(boolean b);

    boolean isMerged();

}
