package game.logics;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import controller.game.GameController;
import javafx.animation.ParallelTransition;
import javafx.scene.Group;
import view.windows.Animations;

public class GameManager extends Group implements GameManagerI{
	
	private int score;
	protected Map<Pair<Integer,Integer>,Tile> grid;
	private int gridSize;
	private Pair<Integer,Integer> position0;
	private Pair<Integer,Integer> position1;
	private Tile tile0;
	private Tile tile1;	
	private List<Integer> traversalX;
	private List<Integer> traversalY;
	
	private Animations animation;
	private Set<Tile> mergedToBeRemoved=new HashSet<>();
	protected int myScore;
	protected Set<Pair<Integer, Integer>> positions=new HashSet<>();
	private boolean isMerged=false;
	private int maxValue;
	private GameManagerI.GameStatus status;
	private boolean tilesMoved=false;
	private int mergePossible;
	
	public GameManager(int gridSize) { //costruttore per la grandezza della griglia di default 4x4	
		this.score=0;	
		this.maxValue=4;
		this.status=GameManagerI.GameStatus.PLAYING;
		this.animation=new Animations();		
		this.gridSize=gridSize;	
		initGrid();
		startGame();
		System.out.println(this.grid.toString());
	}
	
	@Override
	public void initGrid() {	
		this.grid=new HashMap<>();	
		this.traversalX=IntStream.range(0, gridSize).boxed().collect(Collectors.toList());
		this.traversalY=IntStream.range(0, gridSize).boxed().collect(Collectors.toList());
		grid.clear();
		positions.clear();
		traversalX.forEach(x->{
			traversalY.forEach(y->{
				positions.add(new Pair<>(x,y));
				grid.put(new Pair<>(x,y),null);
			});
		});
	}
	
	/*cambiare per ripetizione di codice*/
	@Override
	public void startGame() {
		position0=findRandomFreePosition();
				
		tile0 =Tile.newRandomTile();
		tile1 =Tile.newRandomTile();
		
        tile0.setPosition(position0);
        
        Arrays.asList(tile0).stream().filter(Objects::nonNull).forEach(t ->grid.put(t.getPosition(), t));
        
        position1=findRandomFreePosition();
        
        tile1.setPosition(position1);
        
        Arrays.asList(tile1).stream().filter(Objects::nonNull).forEach(t ->grid.put(t.getPosition(), t));
        
	}
	
	@Override
	public void addNewTile(Pair<Integer,Integer> randomPosition){	   
	   var tile=Tile.newRandomTile();
	   var parallelTransition=new ParallelTransition();
	   tile.setPosition(randomPosition);
	   tile.setScaleX(0);
	   tile.setScaleY(0);
	   grid.put(randomPosition,tile);
	   parallelTransition.getChildren().add(animation.spawnTileAnimation(tile));
	   parallelTransition.play();
	}
	
	private void sortGrid(Direction direction) {
        Collections.sort(traversalX, direction.equals(Direction.RIGHT) ? Collections.reverseOrder() : Integer::compareTo);
        Collections.sort(traversalY, direction.equals(Direction.DOWN) ? Collections.reverseOrder() : Integer::compareTo);
    }

	@Override
	public void moveTiles(Direction direction) {
		myScore=0;
		sortGrid(direction);
		mergedToBeRemoved.clear();
		tilesMoved=false;
		var parallelTransition=new ParallelTransition();
		traversalX.forEach(x->{
			traversalY.forEach(y->{
				var thisPos=new Pair<>(x,y);
				var opTile=optionalTile(thisPos);
				var farthest=findFarthestLocation(thisPos, direction);
				var nextPosition = farthest.offset(direction);//controllo che nella prossima posizione libera non ci siano altre caselle nel caso le si uniscono
				if(optionalTile(nextPosition).isPresent() && opTile.isPresent() && isMergeable(thisPos,nextPosition) && !(optionalTile(nextPosition).get().isMerged())) {					
					Tile tile=merge(opTile.get().getValue(),optionalTile(thisPos).get().getValue(),nextPosition);
		            grid.replace(thisPos, null);   
					parallelTransition.getChildren().add(animation.slidingAnimation(opTile.get(), farthest));
		            myScore+=tile.getValue();
		            this.maxValue=tile.getValue();
		            mergedToBeRemoved.add(opTile.get());
		            if(maxValue==2048) {
		        		this.status=GameManagerI.GameStatus.WIN;
		            }
				}
				else if(opTile.isPresent() && !farthest.equals(thisPos)) {
					var tile=opTile.get();
					parallelTransition.getChildren().add(animation.slidingAnimation(tile,farthest));
					grid.put(farthest,tile);
					grid.replace(thisPos,null);					
					tile.setPosition(farthest);					
				}
			});
		});
		if(parallelTransition.getChildren().size()>0) {
			tilesMoved=true;
			parallelTransition.setOnFinished(e->{
				grid.values().stream().filter(Objects::nonNull).forEach(t->t.setMerged(false));
			});
			parallelTransition.play();
			 
		}
	}	
	
	@Override
	public boolean lostControl(){
		if(findRandomFreePosition()==null) {
			if(isDirectionMergePossible(Direction.LEFT)==false && isDirectionMergePossible(Direction.RIGHT)==false && isDirectionMergePossible(Direction.UP)==false && isDirectionMergePossible(Direction.DOWN)==false) {
				this.status=GameManagerI.GameStatus.LOST;
				return true;
			}
		}
		return false;
	}
	
	private boolean isDirectionMergePossible(Direction direction){
		mergePossible=0;
		for(int x=0; x<gridSize-1; x++){
			for(int y=0; y<gridSize-1; y++){
		             var thisPos=new Pair<>(x,y);
		             var opTile=optionalTile(thisPos);
		             var nextPosition = thisPos.offset(direction);
		             if(optionalTile(nextPosition).isPresent() && opTile.isPresent() && isMergeable(thisPos,nextPosition)) {	
		            	 mergePossible++;
	            }
			}
		}		
		return mergePossible!=0;
	}
	
	
	private Tile merge(int value1, int value2, Pair<Integer, Integer> nextPosition) {
		var parallelTransition=new ParallelTransition();
		Tile tile= new Tile(value1+value2);
		tile.setMerged(true);
		grid.put(nextPosition, tile);
        tile.setPosition(nextPosition);
        this.score+=tile.getValue();
        parallelTransition.getChildren().add(animation.mergingAnimation(tile));
        parallelTransition.play();
        return tile;
	}
	
	@Override
	public boolean isMergeable(Pair<Integer, Integer> thisPos, Pair<Integer, Integer> nextPosition) {
		var first= optionalTile(thisPos).get();
		var second=optionalTile(nextPosition).get();
		return first.getValue()==second.getValue();
	}
	
	//ritorna vero se è una posizione valida
	private boolean isValidPosition(Pair<Integer,Integer> pos) {
		return pos.getX() >= 0 && pos.getX() < gridSize && pos.getY() >= 0 && pos.getY() < gridSize;
	}
	
	//ritorna un optionalTile passandogli una certa position
    private Optional<Tile> optionalTile(Pair<Integer,Integer> pos) {
        return Optional.ofNullable(grid.get(pos));
    }
    
    @Override
    public Pair<Integer,Integer> findRandomFreePosition() {
    	var freePositions = positions.stream().filter(l -> grid.get(l) == null).collect(Collectors.toList());
        if (freePositions.isEmpty()) {
            return null;
        }        
        return freePositions.get(new Random().nextInt(freePositions.size()));
    }
    
    //data una certa position ritorna la più lontana in quella direzione
    private Pair<Integer,Integer> findFarthestLocation(Pair<Integer,Integer> pos, Direction direction) {
        Pair<Integer,Integer> farthest;
        
        do {
            farthest = pos;
            pos = farthest.offset(direction);
        } while (isValidPosition(pos) && !optionalTile(pos).isPresent());

        return farthest;
    }

	@Override
	public int getScore() {
		return this.myScore;
	}

	@Override
	public Map<Pair<Integer,Integer>,Tile> getGrid() {
		return this.grid;
	}

	@Override
	public GameStatus getGameStatus() {
		return this.status;
	}

	public void quitGame() {
		System.exit(0);
	}

	public boolean isTilesMoved() {
		return tilesMoved;
	}

	@Override
	public boolean winControl() {
		return status==GameManagerI.GameStatus.WIN;
	}
}
