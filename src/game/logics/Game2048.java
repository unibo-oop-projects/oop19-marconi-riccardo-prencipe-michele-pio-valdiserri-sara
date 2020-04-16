package game.logics;

import controller.game.GameController;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.utils.ImageViewObject;

public class Game2048 extends Stage{	
	
	private GameController gameController;
	public Game2048() {
		this.setTitle("2048");
		this.setResizable(false);
		this.setHeight(700);
		this.setWidth(900);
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
	
}
