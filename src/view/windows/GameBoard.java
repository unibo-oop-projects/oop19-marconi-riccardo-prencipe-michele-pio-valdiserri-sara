package view.windows;

import game.logics.Tile;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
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
 * This class manage the view of the game.
 */
public class GameBoard extends Pane {

	private Label score;
	private Label points;
	private Label title;
	private Label movePoints;
	private Rectangle background;
	private Group gridGroup;
	private VBox vBox;
	private HBox hBottom;
	private HBox scoreGroup;
	private Button turnBack;
	private Button reset;
	private AlternativeTileView alternativeTileV;
	private TileView tileV;
	private static int gridSize;
	private static final int SCREEN_WIDTH = 900;
	private static final int SCREEN_HEIGTH = 700;
	private GameController gameController;
	private GameMode mode;
	private int cellSize;
	private int width;
	private int squareSize;

	/**
	 * Constructor.
	 * 
	 * @param size
	 * @param gameMode
	 * @param gameController
	 */
	public GameBoard(int size, GameMode gameMode, GameController gameController) {

		gridSize = size;
		this.mode = gameMode;
		this.gameController = gameController;
		this.background = new Rectangle();
		this.score = new Label();
		this.points = new Label();
		this.title = new Label();
		this.movePoints = new Label();
		this.turnBack = new Button();
		this.reset = new Button();
		switch (gridSize) {
		case 4:
			cellSize = 105;
			this.squareSize = 90;
			this.width = 8;
			break;
		case 5:
			cellSize = 95;
			this.squareSize = 85;
			this.width = 5;
			break;
		case 6:
			cellSize = 80;
			this.squareSize = 73;
			this.width = 4;
			break;
		case 7:
			cellSize = 70;
			this.squareSize = 65;
			this.width = 3;
			break;
		}
		setBackgroundColor();
		setTitle();
		setScore();
		setMovePoints();
		createGrid();
		setButtons();
	}

	/**
	 * This method set the buttons of the view.
	 */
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

	/**
	 * This method start a new Game with the same size and mode.
	 * 
	 * @param e
	 */
	private void pressRT(ActionEvent e) {
		Button btn = (Button) e.getSource();
		btn.getScene().getWindow().hide();
		new Game2048().startGame(gridSize, this.mode);
	}

	/**
	 * This method allow to return to the mode selection or custom mode selection
	 * windows.
	 */
	private void pressTB() {
		this.getChildren().clear();
		Parent root;
		this.gameController.setGameStatusExit();
		if (gridSize == 4) {
			try {
				root = FXMLLoader.load(getClass().getResource(FXMLPath.MODE.getPath()));
				this.getChildren().add(root);
			} catch (IOException e) {
				e.printStackTrace();
			}
		} else {
			try {
				root = FXMLLoader.load(getClass().getResource(FXMLPath.CUSTOM.getPath()));
				this.getChildren().add(root);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	/**
	 * This method set the move points.
	 */
	private void setMovePoints() {
		this.movePoints.getStyleClass().add("game-points");
		this.movePoints.setLayoutY(94);
		this.movePoints.setAlignment(Pos.CENTER_RIGHT);
		this.movePoints.setPrefSize(100, 70);
		this.movePoints.setLayoutX(SCREEN_WIDTH / 2);
		this.getChildren().add(this.movePoints);
	}

	/**
	 * This method set the score of the game.
	 */
	private void setScore() {
		this.scoreGroup = new HBox();
		this.scoreGroup.setMinSize(240, 100);
		this.scoreGroup.setPrefSize(240, 100);
		this.scoreGroup.setMaxSize(240, 100);

		this.scoreGroup.setLayoutX((SCREEN_WIDTH / 2) - 145);
		this.scoreGroup.setLayoutY(100);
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
		this.scoreGroup.getChildren().add(score);
		this.scoreGroup.getChildren().add(points);
		this.getChildren().add(this.scoreGroup);
	}

	/**
	 * This method set the title according to the game mode.
	 */
	private void setTitle() {
		if (this.mode == GameMode.CLASSIC) {
			switch (gridSize) {
			case 4:
				this.title.setText("CLASSIC MODE");
				break;
			case 5:
				this.title.setText("5x5 MODE");
				break;
			case 6:
				this.title.setText("6x6 MODE");
				break;
			case 7:
				this.title.setText("7x7 MODE");
				break;
			}
		} else {
			this.title.setText("ALTERNATIVE MODE");
		}
		this.title.setAlignment(Pos.CENTER);
		this.title.setPrefSize(700, 75);
		this.title.getStyleClass().add("game-title");
		this.title.setLayoutX(((SCREEN_WIDTH / 2) - 350));
		this.getChildren().add(this.title);
	}

	/**
	 * This method return a cell to the grid.
	 * 
	 * @param i
	 * @param j
	 * @return
	 */
	private Rectangle createCell(int i, int j) {
		var cell = new Rectangle(i * cellSize, j * cellSize, cellSize, cellSize);
		switch (gridSize) {
		case 4:
			cell.getStyleClass().add("game-grid-cell4");
			break;
		case 5:
			cell.getStyleClass().add("game-grid-cell5");
			break;
		case 6:
			cell.getStyleClass().add("game-grid-cell6");
			break;
		case 7:
			cell.getStyleClass().add("game-grid-cell7");
			break;
		}
		return cell;
	}

	/**
	 * This method create the grid.
	 */
	private void createGrid() {
		this.gridGroup = new Group();
		this.vBox = new VBox();
		for (int i = 0; i < gridSize; i++) {
			for (int j = 0; j < gridSize; j++) {
				gridGroup.getChildren().add(createCell(j, i));
			}
		}
		this.gridGroup.setManaged(false);
		this.gridGroup.setLayoutX(5); // fare un campo statico con bordo della cella
		this.gridGroup.setLayoutY(5);

		this.hBottom = new HBox();
		this.hBottom.setMinSize(450, 450);
		this.hBottom.setPrefSize(450, 450);
		this.hBottom.setMaxSize(450, 450);
		this.hBottom.getChildren().add(gridGroup);

		this.vBox.getChildren().add(hBottom);
		this.vBox.setLayoutX((SCREEN_WIDTH - cellSize * gridSize) / 2 - 6);

		switch (gridSize) {
		case 4:
			vBox.setLayoutY(236);
			break;
		case 5:
			vBox.setLayoutY(185);
			break;
		case 6:
			vBox.setLayoutY(180);
			break;
		case 7:
			vBox.setLayoutY(172);
			break;
		}
		this.getChildren().add(this.vBox);
	}

	/**
	 * This method create the background of the window game.
	 */
	private void setBackgroundColor() {
		this.background.setLayoutX(0);
		this.background.setWidth(SCREEN_WIDTH);
		this.background.setHeight(SCREEN_HEIGTH);
		this.background.setFill(Color.ORANGE);
		this.background.setStroke(Paint.valueOf("#793101"));
		this.getChildren().add(this.background);
	}

	/**
	 * This method add a tile in the grid.
	 * 
	 * @param tile
	 */
	public void addTile(Tile tile) {
		double layoutX = tile.getPosition().getX() * cellSize + width;
		double layoutY = tile.getPosition().getY() * cellSize + width;
		this.tileV = new TileView(tile, squareSize, gridSize);
		this.tileV.setLayoutX(layoutX);
		this.tileV.setLayoutY(layoutY);
		this.gridGroup.getChildren().add(tileV);
	}

	/**
	 * This method update the score of the game.
	 * 
	 * @param score
	 */
	public void updateScore(int score) {
		animateScore(score);
		int myScore = Integer.parseInt(points.getText()) + score;
		this.points.setText(Integer.toString(myScore));
	}

	/**
	 * This method animate the score updating.
	 * 
	 * @param score
	 */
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
		timeline.setOnFinished(e -> {
			this.movePoints.setText(Integer.toString(score));
		});
	}

	/**
	 * This method update the grid when the mode is set on classic.
	 * 
	 * @param grid
	 */
	public void updateGridClassic(Map<Pair<Integer, Integer>, Tile> grid) {
		this.gridGroup.getChildren().clear();
		createGrid();
		grid.values().stream().filter(Objects::nonNull).forEach(t -> this.addTile(t));
	}

	/**
	 * This method update the grid when the mode is set on alternative.
	 * 
	 * @param tiles
	 * @param alternativeTiles
	 */
	public void updateGridAlternative(Map<Pair<Integer, Integer>, Tile> tiles,
			Map<Pair<Integer, Integer>, AlternativeTile> alternativeTiles) {
		this.gridGroup.getChildren().clear();
		createGrid();
		alternativeTiles.values().stream().filter(Objects::nonNull).forEach(t -> this.addAlternativeTiles(t));
		tiles.values().stream().filter(Objects::nonNull).forEach(t -> this.addTile(t));
	}

	/**
	 * This method add an alternative tile in the grid.
	 * 
	 * @param t
	 */
	private void addAlternativeTiles(AlternativeTile t) {
		double layoutX = t.getPosition().getX() * cellSize + width;
		double layoutY = t.getPosition().getY() * cellSize + width;
		this.alternativeTileV = new AlternativeTileView(t);
		this.alternativeTileV.setLayoutX(layoutX);
		this.alternativeTileV.setLayoutY(layoutY);
		this.gridGroup.getChildren().add(alternativeTileV);
	}
}
