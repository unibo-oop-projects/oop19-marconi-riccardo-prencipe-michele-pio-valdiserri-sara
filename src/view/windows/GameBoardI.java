package view.windows;

import java.util.Map;

import game.logics.AlternativeTile;
import game.logics.Pair;
import game.logics.Tile;

public interface GameBoardI {

    void updateScore(int score);

    void updateGridClassic(Map<Pair<Integer, Integer>, Tile> grid);

    void updateGridAlternative(Map<Pair<Integer, Integer>, Tile> tiles,
            Map<Pair<Integer, Integer>, AlternativeTile> alternativeTiles);

}
