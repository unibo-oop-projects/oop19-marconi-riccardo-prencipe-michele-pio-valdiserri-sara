package controller.scene;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.layout.Pane;
import view.sceneLoader.FXMLPath;

public class MenuController{	
	
	@FXML
	private Pane rootPane;
	
	@FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

	private double xoffset;

	private double yoffset;

    @FXML
    void pressHowToPlay(ActionEvent event) throws IOException {
    	System.out.println("CIAO");
        this.rootPane.getChildren().clear();
        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.HOWTOPLAY.getPath()));
        this.rootPane.getChildren().add(root);
    }

    @FXML
    void pressModeSelection(ActionEvent event) throws IOException {
        this.rootPane.getChildren().clear();
        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.MODE.getPath()));
        this.rootPane.getChildren().add(root);
    }

	@FXML
	public void initialize() {
		
	}
}
