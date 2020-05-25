package controller.scene;

import java.io.IOException;
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

import game.logics.Game2048;
import game.logics.GameMode;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import view.utils.FXMLPath;

public class CustomSelectionController {
	
	private Random r;

    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

    @FXML // fx:id="rootPane"
    private AnchorPane rootPane; // Value injected by FXMLLoader

    @FXML
    void pressRandom(ActionEvent event) {
    	r=new Random();
    	Button btn = (Button)event.getSource();
        btn.getScene().getWindow().hide();
        new Game2048().startGame(r.nextInt(4)+4, GameMode.CLASSIC);
    }

    @FXML
    void press5X5(ActionEvent event) {
    	Button btn = (Button)event.getSource();
        btn.getScene().getWindow().hide();
        new Game2048().startGame(5, GameMode.CLASSIC);
    }

    @FXML
    void press6X6(ActionEvent event) {
    	Button btn = (Button)event.getSource();
        btn.getScene().getWindow().hide();
        new Game2048().startGame(6, GameMode.CLASSIC);
    }

    @FXML
    void press7X7(ActionEvent event) {
    	Button btn = (Button)event.getSource();
        btn.getScene().getWindow().hide();
        new Game2048().startGame(7, GameMode.CLASSIC);
    }
    
    @FXML
    void pressTBCustom(ActionEvent event) throws IOException {
    	this.rootPane.getChildren().clear();
        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.MODE.getPath()));
        this.rootPane.getChildren().add(root);
    }

    @FXML // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
        assert rootPane != null : "fx:id=\"rootPane\" was not injected: check your FXML file 'HowToPlay.fxml'.";
    }
}
