package game.logics;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javafx.animation.ParallelTransition;
import view.windows.Animations;

public class AlternativeManager extends GameManager implements GameManagerI {

	private Animations animation;
	private Map<Pair<Integer,Integer>,AlternativeTile> alternativeTilesPos;
	private AlternativeTile alternativeTile;	
	private List<Integer> traversalX;
	private List<Integer> traversalY;
	private int size;
	private int value;
	
	public AlternativeManager(int gridSize) {
		super(gridSize);
		this.size=gridSize;
		initTilesGrid();
	}
	
	private void initTilesGrid() {	
		this.alternativeTilesPos=new HashMap<>();
		this.traversalX=IntStream.range(0, size).boxed().collect(Collectors.toList());
		this.traversalY=IntStream.range(0, size).boxed().collect(Collectors.toList());
		alternativeTilesPos.clear();
		positions.clear();
		traversalX.forEach(x->{
			traversalY.forEach(y->{
				positions.add(new Pair<>(x,y));
				alternativeTilesPos.put(new Pair<>(x,y),null);
			});
		});
	}
	
	public void addAlternativeTile(int value, Pair<Integer, Integer> randomPosition) {
		   this.alternativeTile = new AlternativeTile(value,randomPosition);		   
		   var parallelTransition=new ParallelTransition();
		   alternativeTile.setPosition(randomPosition);
		   positions.remove(randomPosition);
		   alternativeTilesPos.put(randomPosition,alternativeTile);
		   //parallelTransition.getChildren().add(animation.spawnTileAnimation(alternativeTile));
		   parallelTransition.play();
	}
	
	public Map<Pair<Integer,Integer>,AlternativeTile> getAlternativePos(){
		return this.alternativeTilesPos;		
	}
	
	public void controlAlternativePos() {
		traversalX.forEach(x->{
			traversalY.forEach(y->{
				var pos= new Pair<Integer,Integer>(x,y);
				if((grid.get(pos)!=null) && (alternativeTilesPos.get(pos)!=null)) {
					this.value=grid.get(pos).getValue()*alternativeTilesPos.get(pos).getValue();
					switch (this.value) {
					case 0: 
						grid.replace(pos, null);				
						break;
					default: 
						var tile = new Tile(this.value);
						tile.setPosition(pos);
						grid.replace(pos, tile);
						break;
					}
					alternativeTilesPos.remove(pos);
					positions.add(pos);
				}				
			});
		});
	}
	
}
