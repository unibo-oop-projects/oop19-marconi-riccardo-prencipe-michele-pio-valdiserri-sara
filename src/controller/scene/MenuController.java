package controller.scene;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.Pane;
import view.sceneLoader.FXMLPath;

/**
 * this class manage the main menu of the game
 * 
 * @author MARCONI RICCARDO
 *
 */
public class MenuController{	
	
	/**
	 * Field of the scene's panel
	 */
	@FXML
	private Pane rootPane;
	

	/**
     * This method allows to turn to how to play window
	 * 
     * @param event
     * @throws IOException
    */
    @FXML
    void pressHowToPlay(ActionEvent event) throws IOException {
    	this.rootPane.getChildren().clear();
        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.HOWTOPLAY.getPath()));
        this.rootPane.getChildren().add(root);
    }
    
    /**
     * This method allows to turn to start game window
	 * 
     * @param event
     * @throws IOException
    */
    @FXML
    void pressModeSelection(ActionEvent event) throws IOException {
        this.rootPane.getChildren().clear();
        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.MODE.getPath()));
        this.rootPane.getChildren().add(root);
    }
    
    /**
     * This method allows to turn to ranking window
	 * 
     * @param event
     * @throws IOException
    */
    @FXML
    void pressRanking(ActionEvent event) throws IOException {
        this.rootPane.getChildren().clear();
        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.RANKING.getPath()));
        this.rootPane.getChildren().add(root);
    }

    /**
     * This method initialize a root pane if it doesn't exist
     */
	@FXML
	public void initialize() {
        assert rootPane != null : "fx:id=\"rootPane\" was not injected: check your FXML file 'HowToPlay.fxml'.";
	}
}
