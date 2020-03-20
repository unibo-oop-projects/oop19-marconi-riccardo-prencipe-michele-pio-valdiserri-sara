package controller.scene;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import view.sceneLoader.FXMLPath;

public class HowToPlayController {

	    @FXML
	    private ResourceBundle resources;

	    @FXML
	    private URL location;

	    @FXML
	    private BorderPane rootPane;

	    @FXML
	    void pressTurnBackHTP(ActionEvent event) throws IOException {
	    	this.rootPane.getChildren().clear();
	        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.MAINMENU.getPath()));
	        this.rootPane.getChildren().add(root);
	    }
	    @FXML
	    void pressXHowToPlay(ActionEvent event) {
	    	System.exit(0);
	    }
	    @FXML
	    void initialize() {
	        assert rootPane != null : "fx:id=\"rootPane\" was not injected: check your FXML file 'HowToPlay.fxml'.";

	    }

}
