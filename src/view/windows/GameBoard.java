package view.windows;

import game.logics.Tile;
import game.logics.Value;

import java.awt.List;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import controller.game.GameController;
import controller.game.GameLoop;
import game.logics.Pair;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import view.utils.FXMLPath;

public class GameBoard extends Pane{
	
	private GameBoard board;
	private int gridSize;
	private int ROWS;
	private int COLS;
	public static final int SCREEN_WIDTH = 885;
	public static final int SCREEN_HEIGTH = 662;
	private static int cellsDim=100;	
	private Group gridGroup;
	private VBox vBox;	
	
	private Button turnBack;
	private Button reset;
	
	public GameBoard(int gridSize) {
		this.gridSize=gridSize;
		this.ROWS=gridSize;
		this.COLS=gridSize;
		setBackgroundColor();
		setTitle();
		setScore();
		setPoints();
		createGrid();
		setButtons();
	}

	private void setPoints() {
		Label points = new Label();
		points.setText("0");
		points.setAlignment(Pos.CENTER);
		points.getStyleClass().add("game-points");
		points.setPrefSize(100, 70);
		points.setLayoutY(120);
		points.setLayoutX((SCREEN_WIDTH/2)-50);
		this.getChildren().add(points);
	}
	
	

	private void setButtons() {
		Button turnBack= new Button();
		turnBack.setPrefSize(100, 40);
		turnBack.setLayoutX(750);
		turnBack.setLayoutY(590);		
		turnBack.setText("TURN BACK");
		turnBack.getStyleClass().add("turnback-button");
		turnBack.setOnAction(e -> pressTB());
		
		this.getChildren().add(turnBack);
		
		Button reset= new Button();
		reset.setPrefSize(100, 40);
		reset.setLayoutX(750);
		reset.setLayoutY(530);		
		reset.setText("RESET");
		reset.getStyleClass().add("reset-button");
		reset.setOnAction(e -> pressRT());
		
		this.getChildren().add(reset);
	}
	
	private void pressRT() {
		System.out.println("Clicco reset");
		board = new GameBoard(gridSize);
	}

	private void pressTB(){
		System.out.println("Clicco turnback");
    	this.getChildren().clear();
        Parent root;
		try {
			root = FXMLLoader.load(getClass().getResource(FXMLPath.MODE.getPath()));
	        this.getChildren().add(root);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private void setScore() {  //quando si prova a cambiare lo score non si può ,c'è bisogno di un campo
		Label score = new Label();
		score.setText("SCORE:");
		score.setAlignment(Pos.CENTER);
		score.getStyleClass().add("game-score");
		score.setPrefSize(200, 100);
		score.setLayoutY(55);
		score.setLayoutX((SCREEN_WIDTH/2)-100);
		this.getChildren().add(score);
	}

	private void setTitle() {
		Label title = new Label();
		title.setText("CLASSIC MODE");
		title.setAlignment(Pos.CENTER);
		title.setPrefSize(500, 75);
		title.getStyleClass().add("game-title");
		title.setLayoutX(((SCREEN_WIDTH/2)-250));
		this.getChildren().add(title);
	}
	
	private Rectangle createCell(int i, int j) {
        var cell = new Rectangle(i * cellsDim, j * cellsDim, cellsDim,cellsDim);
        cell.getStyleClass().add("game-grid-cell");
        return cell;
	}

    private void createGrid() {
        gridGroup=new Group();
        vBox=new VBox();
    	for(int i=0;i<ROWS;i++) {
    		for(int j=0;j<ROWS;j++) {
    			gridGroup.getChildren().add(createCell(j,i));
    		}
    	}
    	
        gridGroup.setManaged(false);
        gridGroup.setLayoutX(5); //fare un campo statico con bordo della cella
        gridGroup.setLayoutY(5); 

        var hBottom = new HBox();
        hBottom.getStyleClass().add("game-backGrid");
        hBottom.setMinSize(450,450);
        hBottom.setPrefSize(450, 450);
        hBottom.setMaxSize(450, 450);
        hBottom.getChildren().add(gridGroup);

        vBox.getChildren().add(hBottom);
        vBox.setLayoutX((SCREEN_WIDTH-cellsDim*ROWS)/2);
        vBox.setLayoutY(225);
        this.getChildren().add(vBox);
    }
	

	private void setBackgroundColor() {
		Rectangle background=new Rectangle();
		background.setLayoutX(0);
		background.setWidth(SCREEN_WIDTH);
		background.setHeight(SCREEN_HEIGTH);		
		background.setFill(Color.ORANGE);
		background.setStroke(Paint.valueOf("#793101"));
		this.getChildren().add(background);
	}	
	
	public Tile addTile(int x, int y){
		Tile tile = new Tile(Value._0);
		tile=Tile.randomTile();
		tile.setLayoutX(x*cellsDim+5);
		tile.setLayoutY(y*cellsDim+5);
		return tile;
		
	}
	
	public void startGame() {
		System.out.println("Inizia il gioco");
	}

	
	//questo metodo deve aggiornare la label dello score
	public void updateScore(int score) {
		//TODO 
		//servono dei campi all'interno di questa classe,per aggiornare lo score
	}

	//questo metodo deve ridisegnare la griglia 
	public void updateGrid(HashMap<Tile, Pair<Integer, Integer>> grid) {
		// TODO Auto-generated method stub
		//prova di esempio,ridisegno la griglia 
		/*ArrayList<Tile> tiles=new ArrayList<>();
		for(int i=0;i<ROWS;i++) {
			for(int j=0;j<COLS;j++) {
				Tile tile=new Tile(Value._1024); //si puo anche fare con il metodo addTile ma da errore perchè tile non viene istanziato (cambiare costruttore di tile)
				tile.setLayoutX(i*cellsDim+5);
				tile.setLayoutY(j*cellsDim+5); //servono campi per i numeri 
				tiles.add(tile);
			}
		}
		createGrid();
		gridGroup.getChildren().addAll(tiles);
		vBox.getChildren().add(gridGroup);*/
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
		
}
