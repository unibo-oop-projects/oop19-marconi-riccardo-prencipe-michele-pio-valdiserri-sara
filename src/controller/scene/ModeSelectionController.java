package controller.scene;

import java.io.IOException;

import game.logics.Game2048;
import game.logics.GameMode;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import view.utils.FXMLPath;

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
	    	Button btn = (Button)event.getSource();
	        btn.getScene().getWindow().hide();
	        new Game2048().startGame(4, GameMode.ALTERNATIVE);
	    }

	    @FXML
	    void pressClassic(ActionEvent event) throws IOException {
	    	Button btn = (Button)event.getSource();
	        btn.getScene().getWindow().hide();
	        new Game2048().startGame(4, GameMode.CLASSIC);
	    }

	    @FXML
	    void pressCustom(ActionEvent event) throws IOException {
	    	this.rootPane.getChildren().clear();
	        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.CUSTOM.getPath()));
	        this.rootPane.getChildren().add(root);
	    }
	    
	    /**
	     * This method initialize a root pane if it doesn't exist
	     */
	    @FXML
	    void initialize() {
	        assert rootPane != null : "fx:id=\"rootPane\" was not injected: check your FXML file 'ModeSelection.fxml'.";
	    }

}
