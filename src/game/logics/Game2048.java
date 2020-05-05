package game.logics;

import controller.game.GameController;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.utils.ImageViewObject;

public class Game2048 extends Stage {	
	
	private GameController gameController;
	public Game2048() {
		this.setTitle("2048");
		this.setResizable(false);
		this.setHeight(737);
		this.setWidth(914);
		this.centerOnScreen();
		this.getIcons().add(ImageViewObject.LOGO.getImage());
	}
	
	public void startGame() {
		this.gameController=new GameController();
		Scene scene=new Scene(gameController);		
		scene.getStylesheets().add("view/style/style.css");
		this.setScene(scene);
		this.show();
	}

	public void startGameAnotherGrid(int size) {
		this.gameController=new GameController(size);
		Scene scene=new Scene(gameController);		
		scene.getStylesheets().add("view/style/style.css");
		this.setScene(scene);
		this.show();
	}
}
