package game.logics;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
/*import javafx.animation.ParallelTransition;
import view.utils.Animations;*/

public class AlternativeManager extends GameManager{

	private Map<Pair<Integer,Integer>,AlternativeTile> alternativeTilesGrid;
	private AlternativeTile alternativeTile;	
	private List<Integer> traversalX;
	private List<Integer> traversalY;
	private int size;
	private int value;
	//private Animations animation=new Animations();
	
	public AlternativeManager(int gridSize) {
		super(gridSize);
		this.size=gridSize;
		initTilesGrid();
	}
	
	private void initTilesGrid() {	
		this.alternativeTilesGrid=new HashMap<>();
		this.traversalX=IntStream.range(0, size).boxed().collect(Collectors.toList());
		this.traversalY=IntStream.range(0, size).boxed().collect(Collectors.toList());
		alternativeTilesGrid.clear();
		positions.clear();
		traversalX.forEach(x->{
			traversalY.forEach(y->{
				positions.add(new Pair<>(x,y));
				alternativeTilesGrid.put(new Pair<>(x,y),null);
			});
		});
	}
	
	public void addAlternativeTile(int value, Pair<Integer, Integer> randomPosition) {
		   this.alternativeTile = new AlternativeTile(value,randomPosition);		   
		   //var parallelTransition=new ParallelTransition();
		   alternativeTile.setPosition(randomPosition);
		   //parallelTransition.getChildren().add(animation.spawnAlternativeTileAnimation(alternativeTile));
		   alternativeTilesGrid.put(randomPosition,alternativeTile);
		   //parallelTransition.play();
	}
	
	public void controlAlternativePos() {
		//var parallelTransition=new ParallelTransition();
		//var mergingTransition=new ParallelTransition();
		traversalX.forEach(x->{
			traversalY.forEach(y->{
				var pos= new Pair<Integer,Integer>(x,y);
				if((grid.get(pos)!=null) && (alternativeTilesGrid.get(pos)!=null)) {
					this.value=grid.get(pos).getValue()*alternativeTilesGrid.get(pos).getValue();
					switch (this.value) {
					case 0: 
						//parallelTransition.getChildren().add(animation.deadTileAnimation(grid.get(pos)));
						grid.replace(pos, null);
						break;
					default:						
						var tile = new Tile(this.value);
						tile.setPosition(pos);
						grid.replace(pos, tile);
						myScore=myScore+this.value;
						//mergingTransition.getChildren().add(animation.mergingAnimation(tile));
						//mergingTransition.play();
						break;
					}
					//if(parallelTransition.getChildren().size()>0) {
						//parallelTransition.setOnFinished(e->{
						//});
					//}
					//parallelTransition.play();
					alternativeTilesGrid.remove(pos);
				}				
			});
		});
		
	}	
	
	public Map<Pair<Integer,Integer>,AlternativeTile> getAlternativeGrid(){
		return this.alternativeTilesGrid;		
	}
	
}
