package controller.game;

import java.io.IOException;
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;


import game.logics.Tile;
import game.logics.Value;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import view.utils.FXMLPath;

import static game.logics.Value._2;

public class ClassicModeController {
	
	/**
     * Fields to allow user to move window of the game.
     */
    @FXML
    private AnchorPane rootPane;
    
    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;
    
    @FXML 
    private Text score;    

    @FXML
    private GridPane grid;
    
    int myScore=0;
    
	private final Value value=_2;
    
    private Tile myTile=new Tile(_2);
    
    private Random rnd;

    @FXML
    void pressReset(ActionEvent event) {
    	rnd=new Random();
    	this.myScore++;
    	score.setText(myScore + "");
    	Label lbl=(Label) grid.getChildren().get(rnd.nextInt(16));
    	lbl.getStyleClass().add("game-tile-2");
    	lbl.setText("2");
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
