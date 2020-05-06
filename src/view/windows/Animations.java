package view.windows;

import java.util.Objects;

import game.logics.Pair;
import game.logics.Tile;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class Animations {
	private static final Duration MOVE_TILE = Duration.millis(500);
	private static final Duration SPAWN_TILE = Duration.millis(125);
	private static final Duration MERGING_TILE = Duration.millis(105);
	

    public ScaleTransition spawnTileAnimation(Tile tile) {
        final var scaleTransition = new ScaleTransition(SPAWN_TILE, tile);
        scaleTransition.setToX(1.0);
        scaleTransition.setToY(1.0);
        scaleTransition.setInterpolator(Interpolator.EASE_OUT);
       
        return scaleTransition;
    }

    
    public TranslateTransition slidingAnimation(Tile tile, Pair<Integer,Integer> newPosition) {
    	TranslateTransition t = new TranslateTransition(MOVE_TILE, tile);

    	t.setInterpolator(Interpolator.EASE_IN);
    	
    	int tileLayoutX=(int)tile.getLayoutX()-GameBoard.getWidthDim();
    	int tileLayoutY=(int)tile.getLayoutY()-GameBoard.getWidthDim();
    	
    	int newPosLayoutX=newPosition.getX()*GameBoard.getCellDim();
    	int newPosLayoutY=newPosition.getY()*GameBoard.getCellDim();

    	System.out.println("OLDPOSITION "+ tileLayoutX + "," + tileLayoutY) ;
    	System.out.println("NEWPOSITION "+ newPosLayoutX + "," + newPosLayoutY) ;

    	
    	t.setFromX(tileLayoutX); 
    	t.setFromY(tileLayoutY);   
    	
    	t.setToX(newPosLayoutX);
    	t.setToY(newPosLayoutY);
    	
    	return t;
    }

    public SequentialTransition mergingAnimation(Tile tile) {
        final var scale0 = new ScaleTransition(MERGING_TILE, tile);
        scale0.setToX(1.2);
        scale0.setToY(1.2);
        scale0.setInterpolator(Interpolator.EASE_IN);

        final var scale1 = new ScaleTransition(MERGING_TILE, tile);
        scale1.setToX(1.0);
        scale1.setToY(1.0);
        scale1.setInterpolator(Interpolator.EASE_OUT);

        return new SequentialTransition(scale0, scale1);
    }


}
