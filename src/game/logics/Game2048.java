package game.logics;

import controller.game.GameController;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;
import view.utils.ImageViewObject;

public class Game2048 extends Stage {	
	
	private GameController gameController;
	
	public Game2048() {
		this.setTitle("2048");
		this.setResizable(false);
		this.setHeight(400);
		this.setWidth(400);
		this.getIcons().add(ImageViewObject.LOGO.getImage());
	}
	
	
	public void startGame() {
		this.gameController=new GameController();
		this.setScene(new Scene(gameController));
		this.show();
	}
	
}
