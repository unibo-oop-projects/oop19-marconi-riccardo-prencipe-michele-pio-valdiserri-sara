package game.logics;

public interface AlternativeTileI {

    int getValue();

    Pair<Integer, Integer> getPosition();

    void setPosition(Pair<Integer, Integer> p);
}
