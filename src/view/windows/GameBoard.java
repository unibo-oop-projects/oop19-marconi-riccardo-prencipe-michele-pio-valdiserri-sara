package view.windows;

import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

public class GameBoard extends Pane{
	
	public GameBoard() {
		Label lbl=new Label();
		lbl.setLayoutX(100);
		lbl.setLayoutY(100);
		lbl.setText("ciao");
		this.getChildren().add(lbl);
	}

	public void startGame() {
		// TODO Auto-generated method stub
		
	}
		
}
