package view.utils;

import controller.game.GameController;
import game.logics.AlternativeTile;
import game.logics.Pair;
import game.logics.Tile;
import javafx.animation.Animation;
import javafx.animation.Interpolator;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;

public class Animations {
	private static final Duration MOVE_TILE = Duration.millis(100);
	private static final Duration SPAWN_TILE = Duration.millis(125);
	private static final Duration MERGING_TILE = Duration.millis(105);
	private static final Duration SPAWN_ALTERNATIVE=Duration.millis(150);
	private static final Duration DEAD_TILE=Duration.millis(300);
	
	

    public ScaleTransition spawnTileAnimation(Tile tile) {
        /*final var scaleTransition = new ScaleTransition(SPAWN_TILE, tile);
        scaleTransition.setToX(1.0);
        scaleTransition.setToY(1.0);
        scaleTransition.setInterpolator(Interpolator.EASE_OUT);       
        return scaleTransition;*/
    	return null;
    }
    
    public TranslateTransition slidingAnimation(Tile tile, Pair<Integer,Integer> newPosition) {
    	/*TranslateTransition t = new TranslateTransition(MOVE_TILE, tile);
    	
    	int tileLayoutX=(int) (tile.getLayoutX()-GameController.getWidthDim());
		int newPosLayoutX=newPosition.getX()*(GameController.getSquareSize()+GameController.getWidthDim()*2-1);
		
		int tileLayoutY=(int) (tile.getLayoutY()-GameController.getWidthDim());
		int newPosLayoutY=newPosition.getY()*(GameController.getSquareSize()+GameController.getWidthDim()*2-1);
		
		t.setInterpolator(Interpolator.EASE_IN);
		t.setFromX(tileLayoutX-newPosLayoutX);  // da cambiare 
    	
		t.setFromY(tileLayoutY-newPosLayoutY);  // da cambiare 
    	
    	
    	t.setToX(0);
    	t.setToY(0);
    	
    	return t;*/
    	return null;
    }

    public SequentialTransition mergingAnimation(Tile tile) {
        /*final var scale0 = new ScaleTransition(MERGING_TILE, tile);
        scale0.setToX(1.2);
        scale0.setToY(1.2);
        scale0.setInterpolator(Interpolator.EASE_IN);

        final var scale1 = new ScaleTransition(MERGING_TILE, tile);
        scale1.setToX(1.0);
        scale1.setToY(1.0);
        scale1.setInterpolator(Interpolator.EASE_OUT);

        return new SequentialTransition(scale0, scale1);*/
    	return null;
    }

    public ScaleTransition spawnAlternativeTileAnimation(AlternativeTile tile) {
        /*System.out.println("prova spawn");
    	final var scaleTransition = new ScaleTransition(SPAWN_ALTERNATIVE, tile);
        scaleTransition.setFromX(0.0);
        scaleTransition.setFromY(0.0);
    	
    	scaleTransition.setToX(1.0);
        scaleTransition.setToY(1.0);
        
        scaleTransition.setInterpolator(Interpolator.EASE_OUT); 
        
        return scaleTransition;*/
    	return null;
    }

	public ScaleTransition deadTileAnimation(Tile tile) {
		/*final var scaleTransition = new ScaleTransition(DEAD_TILE, tile);
        scaleTransition.setFromX(1.0);
        scaleTransition.setFromY(1.0);
    	
    	scaleTransition.setToX(0.0);
        scaleTransition.setToY(0.0);
        
        scaleTransition.setInterpolator(Interpolator.EASE_OUT); 
        
        return scaleTransition;*/
		return null;
    }
	
	public SequentialTransition x2Animation(Tile tile) {
        /*final var scale0 = new ScaleTransition(MERGING_TILE, tile);        
        scale0.setToX(1.2);
        scale0.setToY(1.2);
        scale0.setInterpolator(Interpolator.EASE_IN);

        final var scale1 = new ScaleTransition(MERGING_TILE, tile);
        scale1.setToX(1.0);
        scale1.setToY(1.0);
        scale1.setInterpolator(Interpolator.EASE_OUT);

        return new SequentialTransition(scale0, scale1);*/
		return null;
    }
}
