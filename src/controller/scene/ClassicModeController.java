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

public class ClassicModeController {
	
	/**
     * Fields to allow user to move window of the game.
     */
    @FXML
    private BorderPane rootPane;
    
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    void pressReplay(ActionEvent event) {
    	//TODO
    }

    @FXML
    void pressTurnBackClassicMode(ActionEvent event) throws IOException {
    	this.rootPane.getChildren().clear();
        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.MODE.getPath()));
        this.rootPane.getChildren().add(root);
    }

    @FXML
    void initialize() {
    	//TODO
    }
}
