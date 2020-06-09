package view.windows;
import game.logics.Tile;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import controller.game.GameController;
import game.logics.AlternativeTile;
import game.logics.Game2048;
import game.logics.GameMode;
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
import javafx.scene.text.TextAlignment;
import javafx.util.Duration;
import view.utils.FXMLPath;
/**
 * This class creates the view of the game.
 * 
 * @author RICCARDO MARCONI
 *
 */
public class GameBoard extends Pane {

	private Label score;
	private Label points;
	private Label title;
	private Label movePoints;
	private Label timeLabel;
	private Label time;
	private Rectangle background;
	private Group gridGroup;
	private VBox vBox;
	private Button turnBack;
	private Button reset;
	private static int gridSize;
	private static final int SCREEN_WIDTH = 900;
	private static final int SCREEN_HEIGTH = 700;
	private GameMode mode;
	private static int cellSize;
	private int width;
	private GameController gameController;
	
	//Constructor
	public GameBoard(int size, GameMode gameMode, GameController gameController) {
		gridSize=size;
		this.mode=gameMode;
		this.gameController=gameController;
		this.width=GameController.getWidthDim();
		this.background=new Rectangle();
		this.score=new Label();
		this.points=new Label();
		this.title = new Label();
		this.movePoints=new Label();
		this.turnBack= new Button();
		this.reset= new Button();

		switch(gridSize) {		
			case 4:	cellSize=105;break;
			case 5: cellSize=95;break;
			case 6: cellSize=80;break;
			case 7:	cellSize=70;break;
		}		
		setBackgroundColor();
		setTitle();
		setScore();
		if(gameMode.equals(GameMode.ALTERNATIVE)) {
			this.timeLabel=new Label();
			this.time=new Label();
			setTime();
		}
		setMovePoints();
		createGrid();
		setButtons();
	}
	
	private void setTime() {
	var timegroup = new HBox();
	timegroup.setMinSize(250,80);
	timegroup.setPrefSize(250,80);
	timegroup.setMaxSize(250,80);
	timegroup.setLayoutX((SCREEN_WIDTH/2)-160);
	timegroup.setLayoutY(150);
	this.time.setText("TIME:");
	this.time.setAlignment(Pos.CENTER_RIGHT);
	this.time.setTextAlignment(TextAlignment.RIGHT);
	this.time.getStyleClass().add("game-time");
	this.time.setPrefSize(150, 80);

	//label da modificare col tempo mich
	this.timeLabel.getStyleClass().add("game-time-label");
	this.timeLabel.setAlignment(Pos.CENTER);
	this.timeLabel.setPrefSize(100,80);
	this.timeLabel.setText("00:00");
	timegroup.getChildren().add(time);
	timegroup.getChildren().add(timeLabel);
	this.getChildren().add(timegroup);
		
	}

	//this method set buttons "Turn Back" and "Reset".
	private void setButtons() {
		this.turnBack.setPrefSize(80, 80);
		this.turnBack.setLayoutX(800);
		this.turnBack.setLayoutY(590);		
		this.turnBack.setText("TURN\nBACK");
		this.turnBack.getStyleClass().add("turnback-button");
		this.turnBack.setOnAction(e -> pressTB());		
		this.getChildren().add(this.turnBack);
		
		this.reset.setPrefSize(80, 80);
		this.reset.setLayoutX(800);
		this.reset.setLayoutY(490);		
		this.reset.setText("RESET");
		this.reset.getStyleClass().add("reset-button");
		this.reset.setOnAction(e -> pressRT(e));		
		this.getChildren().add(this.reset);
	}
	
	//this method generates a new game when you press "Reset" button
	void pressRT(ActionEvent e) {
    	Button btn = (Button)e.getSource();
        btn.getScene().getWindow().hide();
        new Game2048().startGame(gridSize,this.mode);
	}

	//this method open a FXML file when you press "Turn Back" button
	void pressTB(){
    	this.getChildren().clear();    	
        Parent root;
        this.gameController.setGameStatusExit();
        if(gridSize==4) {
			try {
				root = FXMLLoader.load(getClass().getResource(FXMLPath.MODE.getPath()));
		        this.getChildren().add(root);		        
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }
        else {
        	try {
				root = FXMLLoader.load(getClass().getResource(FXMLPath.CUSTOM.getPath()));
		        this.getChildren().add(root);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }
	}
	
	//this method set the animation of the points
	private void setMovePoints() {
		this.movePoints.getStyleClass().add("game-points");
		this.movePoints.setLayoutY(94);
		this.movePoints.setAlignment(Pos.CENTER_RIGHT);
		this.movePoints.setPrefSize(100, 70);
		this.movePoints.setLayoutX(SCREEN_WIDTH/2);
		this.getChildren().add(this.movePoints);
	}
	
	//this method set the label of the score
	private void setScore() {
		var scoregroup = new HBox();
		scoregroup.setMinSize(240,100);
		scoregroup.setPrefSize(240,100);
		scoregroup.setMaxSize(240,100);

		scoregroup.setLayoutX((SCREEN_WIDTH/2)-145);
		scoregroup.setLayoutY(100);
		this.score.setText("SCORE:");
		this.score.setAlignment(Pos.CENTER_RIGHT);
		this.score.setTextAlignment(TextAlignment.RIGHT);
		this.score.getStyleClass().add("game-score");
		this.score.setPrefSize(130, 50);
		this.getChildren().add(this.score);
		
		this.points.setText(Integer.toString(0));
		this.points.getStyleClass().add("game-points");
		this.points.setPrefSize(110, 50);
		this.points.setAlignment(Pos.CENTER_RIGHT);
		this.getChildren().add(this.points);
		scoregroup.getChildren().add(score);
		scoregroup.getChildren().add(points);
		this.getChildren().add(scoregroup);
	}

	//this method set the label of the title
	private void setTitle() {		
		if(this.mode==GameMode.CLASSIC) {
			switch(gridSize) {		
				case 4:	this.title.setText("CLASSIC MODE");break;
				case 5: this.title.setText("5x5 MODE");break;
				case 6: this.title.setText("6x6 MODE");break;
				case 7: this.title.setText("7x7 MODE");break;
			}
		}
		else {
			this.title.setText("ALTERNATIVE MODE");
		}
		this.title.setAlignment(Pos.CENTER);
		this.title.setPrefSize(700, 75);
		this.title.getStyleClass().add("game-title");
		this.title.setLayoutX(((SCREEN_WIDTH/2)-350));
		this.getChildren().add(this.title);
	}
	
	//this method generates a cell of the grid
	private Rectangle createCell(int i, int j) {
        var cell = new Rectangle(i *cellSize, j * cellSize, cellSize, cellSize);        
        switch(gridSize) {		
			case 4:	cell.getStyleClass().add("game-grid-cell4"); break;
			case 5: cell.getStyleClass().add("game-grid-cell5"); break;
			case 6: cell.getStyleClass().add("game-grid-cell6"); break;
			case 7:	cell.getStyleClass().add("game-grid-cell7"); break;
        }
        return cell;
	}

	//this method create the grid of the game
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
        vBox.setLayoutX((SCREEN_WIDTH - cellSize * gridSize)/2 - 6);
        
        switch(gridSize) {		
			case 4:	vBox.setLayoutY(236); break;
			case 5: vBox.setLayoutY(185); break;
			case 6: vBox.setLayoutY(180); break;
			case 7: vBox.setLayoutY(172); break;
        }
        this.getChildren().add(this.vBox);
    }	

    //this method set the background of the window
	private void setBackgroundColor() {
		this.background.setLayoutX(0);
		this.background.setWidth(SCREEN_WIDTH);
		this.background.setHeight(SCREEN_HEIGTH);		
		this.background.setFill(Color.ORANGE);
		this.background.setStroke(Paint.valueOf("#793101"));
		this.getChildren().add(this.background);
	}	
	
	//this method add a tile in the grid
	public void addTile(Tile tile){
        double layoutX = tile.getPosition().getX()* cellSize + width;
        double layoutY = tile.getPosition().getY()* cellSize + width;  
        Label lbl=new Label();
        final int squareSize = GameController.getSquareSize();
		int gridSize=GameController.getGridDim();
        lbl.setMinSize(squareSize, squareSize);
        lbl.setMaxSize(squareSize, squareSize);
        lbl.setPrefSize(squareSize, squareSize);
        lbl.setAlignment(Pos.CENTER);
		int value=tile.getValue();
		lbl.setText(Integer.toString(value));
		lbl.setLayoutX(layoutX);
		lbl.setLayoutY(layoutY);
		lbl.getStyleClass().addAll("game-label", "game-tile-" + value + "-" + gridSize);
        gridGroup.getChildren().add(lbl);
    }
	
	//this method update the score
	public void updateScore(int score) {	
		animateScore(score);
		int myScore=Integer.parseInt(points.getText())+score;
		this.points.setText(Integer.toString(myScore));
	}

	//method of the animation of the points
	private void animateScore(int score) {
        if (score == 0) {
            return;
        }
        final var timeline = new Timeline();
        this.movePoints.setText("+" + score);
        this.movePoints.setOpacity(1);

        double posX = movePoints.localToScene(movePoints.getWidth() / 2d, 0).getX();
        this.movePoints.setTranslateX(0);
        this.movePoints.setTranslateX(movePoints.sceneToLocal(posX, 0).getX() - movePoints.getWidth() / 2d);
        this.movePoints.setLayoutY(20);

        final var kvO = new KeyValue(movePoints.opacityProperty(), 0);
        final var kvY = new KeyValue(movePoints.layoutYProperty(), 100);

        var animationDuration = Duration.millis(600);
        final KeyFrame kfO = new KeyFrame(animationDuration, kvO);
        final KeyFrame kfY = new KeyFrame(animationDuration, kvY);

        timeline.getKeyFrames().add(kfO);
        timeline.getKeyFrames().add(kfY);
        timeline.play();
        timeline.setOnFinished(e->{
        this.movePoints.setText(Integer.toString(score));
        });
    }

	//this method updates the grid
	public void updateGridClassic(Map<Pair<Integer,Integer>,Tile> grid) {
		this.gridGroup.getChildren().clear();
		createGrid();
		grid.values().stream().filter(Objects::nonNull).forEach(t->this.addTile(t));
	}
	
	//this method removes the tiles in the grid
	public void removeTiles(Set<Tile> mergedToBeRemoved) {
		this.gridGroup.getChildren().removeAll(mergedToBeRemoved);
	}
	
	public void updateGridAlternative(Map<Pair<Integer,Integer>,Tile> tiles, Map<Pair<Integer,Integer>,AlternativeTile> alternativeTiles) {
		this.gridGroup.getChildren().clear();
		createGrid();
		alternativeTiles.values().stream().filter(Objects::nonNull).forEach(t->this.addAlternativeTiles(t));
		tiles.values().stream().filter(Objects::nonNull).forEach(t->this.addTile(t));
	}

	private void addAlternativeTiles(AlternativeTile t) {
        double layoutX = t.getPosition().getX()* cellSize + width;
        double layoutY = t.getPosition().getY()* cellSize + width;
        Label at=new Label();
        int value=t.getValue();
        at.setMinSize(90,90);
        at.setMaxSize(90, 90);
        at.setPrefSize(90, 90);
        at.setAlignment(Pos.CENTER);
		switch(value) {
			case 0: at.getStyleClass().addAll("game-label", "game-blacktile"); at.setText("x0");break;
			case 2: at.getStyleClass().addAll("game-label", "game-greentile"); at.setText("x2");break;
		}
        at.setLayoutX(layoutX);
        at.setLayoutY(layoutY);        
        gridGroup.getChildren().add(at);
	}
	
}

