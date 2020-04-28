package view.windows;

import game.logics.Tile;
import game.logics.Value;

import java.awt.List;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import controller.game.GameController;
import controller.game.GameLoop;
import game.logics.GameManager;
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
	private Label points;
	private int gridSize;
	private int ROWS;
	private int COLS;
	public static final int SCREEN_WIDTH = 900;
	public static final int SCREEN_HEIGTH = 700;
	private static final double CELL_SIZE=105;	
	private Group gridGroup;
	private VBox vBox;	
	
	private Button turnBack;
	private Button reset;
	private ArrayList<Tile> tiles=new ArrayList<>();
	
	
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
	
	private void setButtons() {
		Button turnBack= new Button();
		turnBack.setPrefSize(80, 80);
		turnBack.setLayoutX(800);
		turnBack.setLayoutY(580);		
		turnBack.setText("TURN\nBACK");
		turnBack.getStyleClass().add("turnback-button");
		turnBack.setOnAction(e -> pressTB());
		
		this.getChildren().add(turnBack);
		
		Button reset= new Button();
		reset.setPrefSize(80, 80);
		reset.setLayoutX(800);
		reset.setLayoutY(480);		
		reset.setText("RESET");
		reset.getStyleClass().add("reset-button");
		reset.setOnAction(e -> pressRT());
		
		this.getChildren().add(reset);
	}
	
	private void pressRT() {
		System.out.println("Clicco reset");
		gridGroup.getChildren().removeAll(tiles);
		tiles.clear();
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

	private void setPoints() {
		Label points = new Label();
		points.setText("0");
		points.getStyleClass().add("game-points");
		points.setPrefSize(100, 70);
		points.setLayoutY(120);
		points.setAlignment(Pos.CENTER);
		points.setLayoutX((SCREEN_WIDTH/2)-50);
		this.getChildren().add(points);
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
        var cell = new Rectangle(i *CELL_SIZE,j * CELL_SIZE, CELL_SIZE,CELL_SIZE);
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
        hBottom.setMinSize(450,450);
        hBottom.setPrefSize(450, 450);
        hBottom.setMaxSize(450, 450);
        hBottom.getChildren().add(gridGroup);

        vBox.getChildren().add(hBottom);
        vBox.setLayoutX((SCREEN_WIDTH-CELL_SIZE*ROWS)/2 - 6);
        vBox.setLayoutY(230);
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
	
<<<<<<< HEAD
	public void addTile(Tile tile){
        double layoutX = tile.getPosition().getX()*CELL_SIZE+ 5;
        double layoutY = tile.getPosition().getY()*CELL_SIZE +5;

        tile.setLayoutX(layoutX);
        tile.setLayoutY(layoutY);
        gridGroup.getChildren().add(tile);
    }
=======
	public Tile addTile(int x, int y){
		Tile tile = new Tile(Tile.randomTile());
		tile.setLayoutX(x*cellsDim+5);
		tile.setLayoutY(y*cellsDim+5);
		return tile;
		
	}
>>>>>>> a6b9eff721774b4e66fc7a3c158537dd34bd8b66
	
	public void startGame() {
		
		System.out.println("Inizia il gioco");
	}

	
	//questo metodo deve aggiornare la label dello score
	public void updateScore(int score) {
		points.setText(Integer.toString(score));
	}

	//questo metodo deve ridisegnare la griglia 
<<<<<<< HEAD
	public void updateGrid(Map<Pair<Integer,Integer>,Tile> grid) {
		//da implementare (?) o fa già gameManager(?)
=======
	public void updateGrid(HashMap<Tile, Pair<Integer, Integer>> grid) {
		// TODO Auto-generated method stub
		//prova di esempio,ridisegno la griglia 
		for(int i=0;i<ROWS;i++) {
			for(int j=0;j<COLS;j++) {
				Tile tile=new Tile(2); //si puo anche fare con il metodo addTile ma da errore perchè tile non viene istanziato (cambiare costruttore di tile)
				tile.setLayoutX(i*cellsDim+8);
				tile.setLayoutY(j*cellsDim+8); //servono campi per i numeri 
				tiles.add(tile);
			}
		}
		createGrid();
		gridGroup.getChildren().addAll(tiles);
		vBox.getChildren().add(gridGroup);
		System.out.println("Griglia aggiornata");
>>>>>>> a6b9eff721774b4e66fc7a3c158537dd34bd8b66
	}
	
}
