package view.windows;

import java.util.Map;

import game.logics.AlternativeTile;
import game.logics.Pair;
import game.logics.Tile;

public interface GameBoardI {

    /**
     * This method update the score of the game.
     * 
     * @param score
     */
    void updateScore(int score);

    /**
     * This method update the grid when the mode is set on classic.
     * 
     * @param grid
     */
    void updateGridClassic(Map<Pair<Integer, Integer>, Tile> grid);

    /**
     * This method update the grid when the mode is set on alternative.
     * 
     * @param tiles
     * @param alternativeTiles
     */
    void updateGridAlternative(Map<Pair<Integer, Integer>, Tile> tiles,
            Map<Pair<Integer, Integer>, AlternativeTile> alternativeTiles);

}
