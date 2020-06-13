package game.logics;

public interface TileI {

    public int getValue();

    public Pair<Integer, Integer> getPosition();

    public void setPosition(Pair<Integer, Integer> p);

    public void setMerged(boolean b);

    public boolean isMerged();

}
