package controller.scene;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import view.sceneLoader.FXMLPath;

/**
 * This class manage the mode selection scene of the game
 * 
 * @author MARCONI RICCARDO
 *
 */
public class ModeSelectionController {
		
	    /**
	     * Fields to allow user to move window of the game.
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
	    void pressTurnBackCM(ActionEvent event) throws IOException {
	    	this.rootPane.getChildren().clear();
	        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.MAINMENU.getPath()));
	        this.rootPane.getChildren().add(root);
	    }
	    
	    @FXML
	    void pressAlternative(ActionEvent event) throws IOException {
	    	//TODO
	    }

	    @FXML
	    void pressClassic(ActionEvent event) throws IOException {
	    	this.rootPane.getChildren().clear();
	        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.CLASSIC.getPath()));
	        this.rootPane.getChildren().add(root);
	    }

	    @FXML
	    void pressCustom(ActionEvent event) {
	    	//TODO
	    }
	    
	    /**
	     * This method initialize a root pane if it doesn't exist
	     */
	    @FXML
	    void initialize() {
	        assert rootPane != null : "fx:id=\"rootPane\" was not injected: check your FXML file 'ModeSelection.fxml'.";
	    }

}
