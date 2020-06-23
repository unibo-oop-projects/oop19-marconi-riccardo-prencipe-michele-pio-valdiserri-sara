package game.logics;

import controller.game.GameController;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.utils.ImageViewObject;

/**
 * Frame for the game
 *
 */
public class Game2048 extends Stage {

    private GameController gameController;
    private Scene scene;

    public Game2048() {
        this.setTitle("2048");
        this.setResizable(false);
        this.setHeight(737);
        this.setWidth(914);
        this.centerOnScreen();
        this.getIcons().add(ImageViewObject.LOGO.getImage());
    }

    /**
     * This method start a game.
     * 
     * @param size
     * @param mode
     */
    public void startGame(final int size, final GameMode mode) {
        this.gameController = new GameController(size, mode);
        this.scene = new Scene(gameController);
        this.scene.getStylesheets().add("view/style/style.css");
        this.setScene(scene);
        this.show();
    }
}
