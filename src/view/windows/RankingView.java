package view.windows;

import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

public class RankingView extends Pane{

	private static final int SCREEN_WIDTH = 900;
	private static final int SCREEN_HEIGTH = 700;
	private Rectangle background;
	private Label ranking;
	
	public RankingView() {
		this.background=new Rectangle();
		ranking= new Label();
		setBackgroundColor();
		setRanking();
	}	

	private void setRanking() {
  		ranking.setPrefSize(350,40);
        ranking.setLayoutX(0);
        ranking.setLayoutY(0);
        ranking.setAccessibleText(getAccessibleText());
        this.getChildren().add(ranking);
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
}
