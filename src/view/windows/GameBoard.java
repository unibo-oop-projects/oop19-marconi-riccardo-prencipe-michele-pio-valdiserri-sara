package view.windows;

import game.logics.Tile;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import game.logics.Game2048;
import game.logics.Pair;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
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
import javafx.util.Duration;
import view.utils.FXMLPath;

public class GameBoard extends Pane{
	
	private Label points;
	private Label movePoints;
	private final int gridSize;
	public static final int SCREEN_WIDTH = 900;
	public static final int SCREEN_HEIGTH = 700;
	public static final double CELL_SIZE=105;	 //occhio all'incapsulamento
	private Group gridGroup=new Group();
	private VBox vBox=new VBox();	
	
	private Map<Pair<Integer,Integer>, Tile> tiles = new HashMap<>();	
	
	public GameBoard(int gridSize) {
		this.gridSize=gridSize;
		this.points=new Label();
		this.movePoints=new Label();
		setBackgroundColor();
		setTitle();
		setScore();
		setPoints();
		setMovePoints();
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
		reset.setOnAction(e -> pressRT(e));
		
		this.getChildren().add(reset);
	}
	
	private void pressRT(ActionEvent e) {
    	Button btn = (Button)e.getSource();
        btn.getScene().getWindow().hide();
        new Game2048().startGame();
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

	private void setMovePoints() {
		movePoints.getStyleClass().add("game-points");
		movePoints.setLayoutY(94);
		movePoints.setAlignment(Pos.CENTER);
		movePoints.setPrefSize(100, 70);
		movePoints.setLayoutX(SCREEN_WIDTH/2);
		this.getChildren().add(movePoints);
	}
	
	private void setPoints() {
		points.setText(Integer.toString(0));
		points.getStyleClass().add("game-points");
		points.setPrefSize(100, 70);
		points.setLayoutY(94);
		points.setAlignment(Pos.CENTER);
		points.setLayoutX((SCREEN_WIDTH/2));
		this.getChildren().add(points);
	}

	private void setScore() {  //quando si prova a cambiare lo score non si può ,c'è bisogno di un campo
		Label score = new Label();
		score.setText("SCORE:");
		score.setAlignment(Pos.CENTER);
		score.getStyleClass().add("game-score");
		score.setPrefSize(200, 100);
		score.setLayoutY(79);
		score.setLayoutX((SCREEN_WIDTH/2)-150);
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
    	for(int i=0;i<gridSize;i++) {
    		for(int j=0;j<gridSize;j++) {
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
        vBox.setLayoutX((SCREEN_WIDTH-CELL_SIZE*gridSize)/2 - 6);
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
	
	public void addTile(Tile tile){
        double layoutX = tile.getPosition().getX()*CELL_SIZE + 8;
        double layoutY = tile.getPosition().getY()*CELL_SIZE + 8;

        tile.setLayoutX(layoutX);
        tile.setLayoutY(layoutY);
        gridGroup.getChildren().add(tile); // il problema potrebbe essere qui crea: tile duplicate perchè non vengono istanziate 
    }
	
	public void startGame(Map<Pair<Integer, Integer>, Tile> grid){		
		System.out.println("Inizia il gioco");
		this.tiles=grid;
	}

	public void updateScore(int score) {	
		animateScore(score);
		int myScore=Integer.parseInt(points.getText())+score;
		points.setText(Integer.toString(myScore));
	}

	private void animateScore(int score) {
        if (score == 0) {
            return;
        }

        final var timeline = new Timeline();
        movePoints.setText("+" + score);
        movePoints.setOpacity(1);

        double posX = movePoints.localToScene(movePoints.getWidth() / 2d, 0).getX();
        movePoints.setTranslateX(0);
        movePoints.setTranslateX(movePoints.sceneToLocal(posX, 0).getX() - movePoints.getWidth() / 2d);
        movePoints.setLayoutY(20);

        final var kvO = new KeyValue(movePoints.opacityProperty(), 0);
        final var kvY = new KeyValue(movePoints.layoutYProperty(), 100);

        var animationDuration = Duration.millis(600);
        final KeyFrame kfO = new KeyFrame(animationDuration, kvO);
        final KeyFrame kfY = new KeyFrame(animationDuration, kvY);

        timeline.getKeyFrames().add(kfO);
        timeline.getKeyFrames().add(kfY);
        timeline.play();
        timeline.setOnFinished(e->{
        	movePoints.setText(""+ score);
        });
    }

	//questo metodo deve ridisegnare la griglia 
	public void updateGrid(Map<Pair<Integer,Integer>,Tile> grid) {
		gridGroup.getChildren().clear();
		createGrid(); // ho messo che ridisegna una nuova griglia sopra,non so se è tanto ottimale forse era meglio resettare quella sotto
		grid.values().stream().filter(Objects::nonNull).forEach(t->this.addTile(t));
	}

	public void removeTiles(Set<Tile> mergedToBeRemoved) {
		gridGroup.getChildren().removeAll(mergedToBeRemoved);
	}
	
}

