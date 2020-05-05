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
import javafx.animation.ParallelTransition;
import javafx.scene.Group;
import view.windows.Animations;
import view.windows.GameBoard;

public class GameManager extends Group{
	
	private GameBoard board;
	private int score;
	private Map<Pair<Integer,Integer>,Tile> grid;
	private Set<Pair<Integer,Integer>> selected;
	private int gridSize;
	private int maxvalue;
	private Random randX;
	private Random randY;
	private Pair<Integer,Integer> position0;
	private Pair<Integer,Integer> position1;
	private Tile tile0;
	private Tile tile1;
	private int x;
	private int y;	
	private List<Integer> traversalX;
	private List<Integer> traversalY;
	
	private Animations animation;
	private Set<Tile> mergedToBeRemoved=new HashSet<>();
	private int myScore;
	private Set<Pair<Integer, Integer>> positions=new HashSet<>();
	
<<<<<<< HEAD
	public GameManager(int gridSize) {//costruttore per la grandezza della griglia di default 4x4
		this.gridSize=gridSize;
		this.score=0;
		this.maxvalue=4;
		this.grid=new HashMap<>();
		this.animation=new Animations();
		this.selected= new HashSet<>();
=======
	public GameManager() {}
	
	public GameManager(int gridSize) { //costruttore per la grandezza della griglia di default 4x4	
		this();
		this.score=0;		
		this.animation=new Animations();		
		this.gridSize=gridSize;	
>>>>>>> 40f88b2d7ea0e426b1d48b5d1f71e6ac42ca94f2
		this.board=new GameBoard(gridSize);
		this.selected= new HashSet<>();		
		this.getChildren().add(board);		
		initGrid();
		startGame(); 
		System.out.println(this.grid.toString());
	}
	
	private Pair<Integer,Integer> randomPosition() {
		do{			
			randX = new Random();
			randY= new Random();
			x= randX.nextInt(gridSize);
			y= randY.nextInt(gridSize);	
		}while(selected.contains(new Pair<>(x,y)));		
		selected.add(new Pair<>(x,y));
		return new Pair<>(x,y);
	
	}
	
	private void startGame() {		
		/*createnewTile();
		createnewTile();*/
		position0=randomPosition();
		position1=randomPosition();
		
		tile0 =Tile.newRandomTile();
		tile1 =Tile.newRandomTile();
	
        tile0.setPosition(position0);
        tile1.setPosition(position1);
        
        Arrays.asList(tile0,tile1).stream().filter(Objects::nonNull).forEach(t ->grid.put(t.getPosition(), t));
        
        redrawTilesInGameGrid();
	}
	
	public void addNewTile(Pair<Integer,Integer> randomPosition){	   
	   var tile=Tile.newRandomTile();
	   var parallelTransition=new ParallelTransition();
	   tile.setPosition(randomPosition);
	   tile.setScaleX(0);
	   tile.setScaleY(0);
	   board.addTile(tile);
	   grid.put(randomPosition,tile);
	   parallelTransition.getChildren().add(animation.spawnTileAnimation(tile));
	   parallelTransition.play();
	}

	private void redrawTilesInGameGrid() {
		grid.values().stream().filter(Objects::nonNull).forEach(t -> board.addTile(t));
	}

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
	
	private void sortGrid(Direction direction) {
        Collections.sort(traversalX, direction.equals(Direction.RIGHT) ? Collections.reverseOrder() : Integer::compareTo);
        Collections.sort(traversalY, direction.equals(Direction.DOWN) ? Collections.reverseOrder() : Integer::compareTo);
    }
	
	public void move(Direction direction) {
		moveTiles(direction);
			if(isWin(maxvalue)==true)	{
			board.setGameFinish(1,score);
			}
		board.updateGrid(this.grid);
		board.updateScore(myScore);
		//createnewTile();
		System.out.println(this.grid.toString());
	}

	//da risolvere: muove solo una tile alla volta non so perchè bisogna rivedere gameLoop forse (?)
	private void moveTiles(Direction direction) {	
		myScore=0;
		sortGrid(direction);
		mergedToBeRemoved.clear();
		traversalX.forEach(x->{
			traversalY.forEach(y->{
				var thisPos=new Pair<>(x,y);
				var opTile=optionalTile(thisPos);
				var farthest=findFarthestLocation(thisPos, direction);
				var nextPosition = farthest.offset(direction);
				
				//controllo che nella prossima posizione libera non ci siano altre caselle nel caso le si uniscono
				if(optionalTile(nextPosition).isPresent() && opTile.isPresent() && isMergeable(thisPos,nextPosition)) {					
					Tile tile=merge(opTile.get().getValue(),optionalTile(thisPos).get().getValue(),nextPosition);
		            grid.replace(thisPos, null);               
		            if(tile.getValue()> maxvalue) {
		            	maxvalue=tile.getValue();
		            }
					//parallelTransition.getChildren().add(animation.slidingAnimation(opTile.get(), farthest));
		            //non funziona non so perchè parte dalla posizione dove deve arrivare forse perchè optile è impostata a quella dopo
		            myScore+=tile.getValue();
		            
		            /*
		             * vinto impostare finestra di fine gioco
		             
		            if(tile.value==2048) {
		            	won=true;
		            	board.setGameWon();
		            }
		            */
		            mergedToBeRemoved.add(opTile.get());
				}
				else if(opTile.isPresent() && !farthest.equals(thisPos)) {
					var tile=opTile.get();
					//parallelTransition.getChildren().add(animation.slidingAnimation(tile,farthest));

					grid.put(farthest,tile);
					grid.replace(thisPos,null);
					
					tile.setPosition(farthest);
					
				}

	           // parallelTransition.play();
			});
		});
		
		//cerco una nuova position libera
		var findPosition=findRandomFreePosition();
		//aggiunge la tile con la opportuna animazione
		
		if(findPosition!=null) {

			addNewTile(findPosition);
			
		}
		
		System.out.println("Hai perso");
		
	}
	
	/*private boolean isGameOver(){
		return false;
	}*/
	
	public boolean isWin(int value){
		return value==2048 ? true : false;
	}
	
	private Tile merge(int value1, int value2, Pair<Integer, Integer> nextPosition) {
		var parallelTransition=new ParallelTransition();
		Tile tile= new Tile(value1+value2);
		grid.put(nextPosition, tile);
        tile.setPosition(nextPosition);
        this.score+=tile.getValue();
        parallelTransition.getChildren().add(animation.mergingAnimation(tile));
        parallelTransition.play();
        return tile;
	}
	
	//aggiungo il push
	private boolean isMergeable(Pair<Integer, Integer> thisPos, Pair<Integer, Integer> nextPosition) {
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
    
    
    
    private Pair<Integer,Integer> findRandomFreePosition() {
        //mi cerco nella griglia tutte le posizioni in cui non c'è una tile
    	var freePositions = positions.stream().filter(l -> grid.get(l) == null).collect(Collectors.toList());
        
        //caso in cui la griglia è piena di celle nella move tiles fare il check dead
        if (freePositions.isEmpty()) {
            return null;
        }
        
        //ritorna una qualsiasi delle posizioni libere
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

	public void quitGame() {
		System.exit(0);
	}

	public int getScore() {
		return this.score;
	}
	
	public void setGrid(Map<Pair<Integer,Integer>,Tile> testGrid) {
		this.grid=testGrid;
	}

	public Map<Pair<Integer,Integer>,Tile> getGrid() {
		return this.grid;
	}

}
