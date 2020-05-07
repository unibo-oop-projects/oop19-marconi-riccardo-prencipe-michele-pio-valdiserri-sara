package view.windows;

import game.logics.Tile;
import java.io.IOException;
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

public class GameBoard extends Pane {

	private Label score;
	private Label points;
	private Label title;
	private Label movePoints;
	private Label textfinal;
	private Rectangle background;
	private Rectangle gamefinish;
	private Group gridGroup;
	private VBox vBox;
	private Button turnBack;
	private Button reset;
	private static int gridSize;
	private static final int SCREEN_WIDTH = 900;
	private static final int SCREEN_HEIGTH = 700;
	private static int cellSize;
	private static int squareSize;
	private static int width;
	
	//Constructor
	public GameBoard(int size) {
		gridSize=size;		
		this.background=new Rectangle();
		this.score=new Label();
		this.points=new Label();
		this.title = new Label();
		this.movePoints=new Label();
		this.textfinal=new Label();
		this.turnBack= new Button();
		this.reset= new Button();

		switch(gridSize) {
			case 3: cellSize=120; squareSize=105; width=8;break;			
			case 4:	cellSize=105; squareSize=90; width=8; break;
			case 5: cellSize=95; squareSize=85; width=5; break;
			case 6: cellSize=80; squareSize=73; width=4; break;
			case 7:	cellSize=70; squareSize=65; width=3; break;
		}
		
		setBackgroundColor();
		setTitle();
		setScore();
		setPoints();
		setMovePoints();
		createGrid();
		setButtons();
	}
	
	//this method set buttons "Turn Back" and "Reset".
	private void setButtons() {
		this.turnBack.setPrefSize(80, 80);
		this.turnBack.setLayoutX(800);
		this.turnBack.setLayoutY(590);		
		this.turnBack.setText("TURN\nBACK");
		this.turnBack.getStyleClass().add("turnback-button");
		this.turnBack.setOnAction(e -> pressTB());		
		this.getChildren().add(turnBack);
		
		this.reset.setPrefSize(80, 80);
		this.reset.setLayoutX(800);
		this.reset.setLayoutY(490);		
		this.reset.setText("RESET");
		this.reset.getStyleClass().add("reset-button");
		this.reset.setOnAction(e -> pressRT(e));		
		this.getChildren().add(reset);
	}
	
	//this method generates a new game when you press "Reset" button
	private void pressRT(ActionEvent e) {
    	Button btn = (Button)e.getSource();
        btn.getScene().getWindow().hide();
        new Game2048().startGame(gridSize);
	}

	//this method open a FXML file when you press "Turn Back" button
	private void pressTB(){
		System.out.println("Clicco turnback");
    	this.getChildren().clear();
        Parent root;
        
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
		this.movePoints.setAlignment(Pos.CENTER);
		this.movePoints.setPrefSize(100, 70);
		this.movePoints.setLayoutX(SCREEN_WIDTH/2);
		this.getChildren().add(movePoints);
	}
	
	//this method set the label of the points
	private void setPoints() {
		this.points.setText(Integer.toString(0));
		this.points.getStyleClass().add("game-points");
		this.points.setPrefSize(100, 70);
		this.points.setLayoutY(94);
		this.points.setAlignment(Pos.CENTER);
		this.points.setLayoutX((SCREEN_WIDTH/2));
		this.getChildren().add(points);
	}
	
	//this method set the label of the score
	private void setScore() {
		this.score.setText("SCORE:");
		this.score.setAlignment(Pos.CENTER);
		this.score.getStyleClass().add("game-score");
		this.score.setPrefSize(200, 100);
		this.score.setLayoutY(79);
		this.score.setLayoutX((SCREEN_WIDTH/2)-150);
		this.getChildren().add(score);
	}

	//this method set the label of the title
	private void setTitle() {
		this.title.setText("CLASSIC MODE");
		this.title.setAlignment(Pos.CENTER);
		this.title.setPrefSize(500, 75);
		this.title.getStyleClass().add("game-title");
		this.title.setLayoutX(((SCREEN_WIDTH/2)-250));
		this.getChildren().add(title);
	}
	
	//this method generates a cell of the grid
	private Rectangle createCell(int i, int j) {
        var cell = new Rectangle(i *cellSize, j * cellSize, cellSize, cellSize);        
        switch(gridSize) {
			case 3: cell.getStyleClass().add("game-grid-cell3");break;			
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
			case 3: vBox.setLayoutY(295);break;			
			case 4:	vBox.setLayoutY(236); break;
			case 5: vBox.setLayoutY(185); break;
			case 6: vBox.setLayoutY(180); break;
			case 7: vBox.setLayoutY(172); break;
        }
        this.getChildren().add(vBox);
    }	

    //this method set the background of the window
	private void setBackgroundColor() {
		this.background.setLayoutX(0);
		this.background.setWidth(SCREEN_WIDTH);
		this.background.setHeight(SCREEN_HEIGTH);		
		this.background.setFill(Color.ORANGE);
		this.background.setStroke(Paint.valueOf("#793101"));
		this.getChildren().add(background);
	}	
	
	//this method add a tile in the grid
	public void addTile(Tile tile){
        double layoutX = tile.getPosition().getX()* cellSize + width;
        double layoutY = tile.getPosition().getY()* cellSize + width;        
        tile.setLayoutX(layoutX);
        tile.setLayoutY(layoutY);        
        gridGroup.getChildren().add(tile);
    }
	
	//this method update the score
	public void updateScore(int score) {	
		animateScore(score);
		int myScore=Integer.parseInt(points.getText())+score;
		points.setText(Integer.toString(myScore));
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
	public void updateGrid(Map<Pair<Integer,Integer>,Tile> grid) {
		this.gridGroup.getChildren().clear();
		createGrid();
		grid.values().stream().filter(Objects::nonNull).forEach(t->this.addTile(t));
	}
	
	//this method removes the tiles in the grid
	public void removeTiles(Set<Tile> mergedToBeRemoved) {
		this.gridGroup.getChildren().removeAll(mergedToBeRemoved);
	}
	
	
	/*public void setGameFinish(int k,int score){
		gamefinish= new Rectangle();
		this.gamefinish.setWidth(SCREEN_WIDTH);
		this.gamefinish.setHeight(SCREEN_HEIGTH);
		this.gamefinish.setFill(Color.WHITESMOKE);
		this.background.getStyleClass().add("game-finish");
		this.gamefinish.getStyleClass().add("game-finish");
		this.gridGroup.getStyleClass().add("gridfinish");
		this.getChildren().add(gamefinish);
		setTextFinal(k,score);
	}
	
	public void setTextFinal(int k,int score){
		if (k==1){
			this.textfinal.setText("YOU WIN as SCORE: " + score);
			this.textfinal.setLayoutX(100);
		}
		else {
			this.textfinal.setText("GAME OVER");
			this.textfinal.setLayoutX(260);
		    
		}
		
		this.textfinal.setLayoutY(150);
		this.textfinal.getStyleClass().add("game-title");
		this.getChildren().add(textfinal);
	}
*/
     public void setGameFinish(int k, int score){
    	  gamefinish= new Rectangle();
	      this.gamefinish.setWidth(SCREEN_WIDTH);
		  this.gamefinish.setHeight(SCREEN_HEIGTH);
		if(k==1) {
			this.gamefinish.setFill(Color.WHITESMOKE);
			this.background.getStyleClass().add("game-finish");
			this.gamefinish.getStyleClass().add("game-finish");
			this.gridGroup.getStyleClass().add("gridfinish");
			this.textfinal.setText("YOU WIN as SCORE:\n           " + score);
			this.textfinal.setLayoutX(170);
			this.textfinal.setLayoutY(280);
			this.textfinal.getStyleClass().add("game-title");
		}
		else {
		  this.textfinal.setText("GAME \n OVER");
		  this.textfinal.setLayoutX(320);
		  this.textfinal.setLayoutY(200);
		  this.textfinal.getStyleClass().add("game-finish-gameover");
		}
		this.getChildren().add(gamefinish);
		this.getChildren().add(textfinal);
		
		
	}
	
	public static int getSquareSize() {
		return squareSize;
	}

	public static int getGridDim() {
		// TODO Auto-generated method stub
		return gridSize;
	}	
	
	public static int getCellDim() {		
		return cellSize;
	}	
	
	public static int getWidthDim() {		
		return width;
	}	
}

