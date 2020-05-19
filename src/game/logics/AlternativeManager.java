package game.logics;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javafx.animation.ParallelTransition;
import view.windows.Animations;

public class AlternativeManager extends GameManager implements GameManagerI {

	private Animations animation;
	private Map<Pair<Integer,Integer>,BlackTile> blackTilesPos;
	private Map<Pair<Integer,Integer>,GreenTile> greenTilesPos;	
	private GreenTile greenTile;
	private BlackTile blackTile;
	private int size;
	
	public AlternativeManager(int gridSize) {
		super(gridSize);
		this.size=gridSize;
		initTilesGrid();
	}
	
	public void initTilesGrid() {	
		this.blackTilesPos=new HashMap<>();
		this.greenTilesPos=new HashMap<>();
		this.traversalX=IntStream.range(0, size).boxed().collect(Collectors.toList());
		this.traversalY=IntStream.range(0, size).boxed().collect(Collectors.toList());
		blackTilesPos.clear();
		greenTilesPos.clear();
		positions.clear();
		traversalX.forEach(x->{
			traversalY.forEach(y->{
				positions.add(new Pair<>(x,y));
				greenTilesPos.put(new Pair<>(x,y),null);
				blackTilesPos.put(new Pair<>(x,y),null);
			});
		});
	}
	
	public void addGreenTile(Pair<Integer, Integer> randomPosition) {
		   this.greenTile = new GreenTile();
		   var parallelTransition=new ParallelTransition();
		   greenTile.setPosition(randomPosition);
		   positions.remove(randomPosition);
		   greenTilesPos.put(randomPosition,greenTile);
		   //parallelTransition.getChildren().add(animation.spawnTileAnimation(greenTile));
		   parallelTransition.play();
	}

	public void addBlackTile(Pair<Integer, Integer> randomPosition) {
		   this.blackTile=new BlackTile();
		   var parallelTransition=new ParallelTransition();
		   blackTile.setPosition(randomPosition);
		   positions.remove(randomPosition);
		   blackTilesPos.put(randomPosition,blackTile);
		   //parallelTransition.getChildren().add(animation.spawnTileAnimation(blackTile));
		   parallelTransition.play();
	}
	
	public Map<Pair<Integer,Integer>,GreenTile> getGreenGrid(){
		return this.greenTilesPos;		
	}
	
	public Map<Pair<Integer,Integer>,BlackTile> getBlackGrid(){
		return this.blackTilesPos;		
	}
	
	public void controlGreenPos() {
		traversalX.forEach(x->{
			traversalY.forEach(y->{
				var pos= new Pair<Integer,Integer>(x,y);
				if((grid.get(pos)!=null) && (greenTilesPos.get(pos)!=null)) {
					var tile = new Tile(grid.get(pos).getValue()*2);
					tile.setPosition(pos);
					grid.replace(pos, tile);
					greenTilesPos.remove(pos);
					positions.add(pos);
				}				
			});
		});
	}
	
	public void controlBlackPos() {
		traversalX.forEach(x->{
			traversalY.forEach(y->{
				var pos= new Pair<Integer,Integer>(x,y);
				if((grid.get(pos)!=null) && (blackTilesPos.get(pos)!=null)) {
					grid.replace(pos, null);
					blackTilesPos.remove(pos);
					positions.add(pos);
				}			
			});
		});		
	}
	
}
