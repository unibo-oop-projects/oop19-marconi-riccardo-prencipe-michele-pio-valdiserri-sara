package controller.scene;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import view.sceneLoader.FXMLPath;
/**
 * this class manage the how to play scene of the game
 * 
 * @author MARCONI RICCARDO
 *
 */
public class HowToPlayController {

		/**
		 * Field of the scene's panel
		 */
	    @FXML
	    private BorderPane rootPane;

	    /**
	     * This method allows to turn back to main menu 
 	     * 
	     * @param event
	     * @throws IOException
	     */
	    @FXML
	    void pressTurnBackHTP(ActionEvent event) throws IOException {
	    	this.rootPane.getChildren().clear();
	        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.MAINMENU.getPath()));
	        this.rootPane.getChildren().add(root);
	    }

	    /**
	     * This method initialize a root pane if it doesn't exist
	     */
	    @FXML
	    void initialize() {
	        assert rootPane != null : "fx:id=\"rootPane\" was not injected: check your FXML file 'HowToPlay.fxml'.";
	    }

}
