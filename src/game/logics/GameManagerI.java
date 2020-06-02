package game.logics;

import java.util.Map;

public interface GameManagerI {
	 enum GameStatus {
		 	EXIT,
	        PLAYING,
	        WIN,
	        LOST,
	    }
	 
	void initGrid();
	
	void startGame(); 

	void addNewTile(Pair<Integer, Integer> randomPosition);

	void moveTiles(Direction direction);

	int getScore();

	Map<Pair<Integer, Integer>, Tile> getGrid();

	GameStatus getGameStatus();

	Pair<Integer, Integer> findRandomFreePosition();

	void quitGame();
	
	boolean isMergeable(Pair<Integer, Integer> thisPos, Pair<Integer, Integer> nextPosition);

	boolean winControl();

	boolean lostControl();

	boolean isTilesMoved();
	 
}
