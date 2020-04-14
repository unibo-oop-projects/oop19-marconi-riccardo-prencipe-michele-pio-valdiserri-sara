package game.logics;

import javafx.scene.Group;
import view.windows.GameBoard;

public class GameManager extends Group{
	
	private GameBoard board;
	
	public GameManager(int gridSize) {  //costruttore per la grandezza della griglia di default 4x4
		board=new GameBoard();
		this.getChildren().add(board);
		
		startGame();
	}
	
	private void startGame() {
		board.startGame();
	}

	
	public void move(Direction direction) {
		// TODO 
	}

	public void quitGame() {
		// TODO Auto-generated method stub
		
	}

	
}
