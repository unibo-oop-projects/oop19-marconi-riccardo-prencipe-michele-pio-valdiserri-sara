package controller.scene;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import view.utils.FXMLPath;

public class RankingController {

    /**
     * Fields to allow user to move window of the game.
     */
    @FXML
    private AnchorPane rootPane;
    

    @FXML
    private Text score;

    
    /**
     * This method allows to turn back to main menu 
	     * 
     * @param event
     * @throws IOException
     */
    @FXML
    void pressTurnBackRanking(ActionEvent event) throws IOException {
    	this.rootPane.getChildren().clear();
        Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.MAINMENU.getPath()));
        this.rootPane.getChildren().add(root);
    }
    
    
    
    /**
     * This method initialize a root pane if it doesn't exist
     */
    @FXML
    void initialize() {
        assert rootPane != null : "fx:id=\"rootPane\" was not injected: check your FXML file 'Ranking.fxml'.";
    }
}
