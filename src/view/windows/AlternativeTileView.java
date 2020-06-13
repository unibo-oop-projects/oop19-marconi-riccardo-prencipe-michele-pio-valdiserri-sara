package view.windows;

import game.logics.AlternativeTile;
import javafx.geometry.Pos;
import javafx.scene.control.Label;

public class AlternativeTileView extends Label {

	public AlternativeTileView(AlternativeTile at) {
		this.setMinSize(90, 90);
		this.setMaxSize(90, 90);
		this.setPrefSize(90, 90);
		this.setAlignment(Pos.CENTER);
		switch (at.getValue()) {
		case 0:
			this.getStyleClass().addAll("game-label", "game-blacktile");
			this.setText("x0");
			break;
		case 2:
			this.getStyleClass().addAll("game-label", "game-greentile");
			this.setText("x2");
			break;
		}
	}
}
