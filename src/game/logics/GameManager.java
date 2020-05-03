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
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BinaryOperator;
import java.util.function.IntBinaryOperator;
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
	private Random randX;
	private Random randY;
	private Pair<Integer,Integer> position0;
	private Pair<Integer,Integer> position1;
	private Pair<Integer,Integer> position;
	private Tile tile0;
	private Tile tile1;
	private Tile tile;
	private int x;
	private int y;
	
	private List<Integer> traversalX;
	private List<Integer> traversalY;
	
	private Animations animation;
	private Set<Tile> mergedToBeRemoved=new HashSet<>();
	private boolean clearMerge;
	private boolean merged;
	private int oldScore;
	private int myScore;
	
	public GameManager(int gridSize) {//costruttore per la grandezza della griglia di default 4x4
		this.gridSize=gridSize;
		this.score=0;
		this.grid=new HashMap<>();
		this.animation=new Animations();
		this.selected= new HashSet<>();
		this.board=new GameBoard(gridSize);
		this.getChildren().add(board);
		this.traversalX=IntStream.range(0, gridSize).boxed().collect(Collectors.toList());
		this.traversalY=IntStream.range(0, gridSize).boxed().collect(Collectors.toList());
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
		createnewTile();
		createnewTile();
		/*position0=randomPosition();
		position1=randomPosition();
		
		tile0 =Tile.newRandomTile();
		tile1 =Tile.newRandomTile();
		
        tile0.setPosition(position0);
        tile1.setPosition(position1);
        
        Arrays.asList(tile0,tile1).stream().filter(Objects::nonNull).forEach(t ->grid.put(t.getPosition(), t));
        
        grid.put(position0, tile0);
        grid.put(position1, tile1);*/
        redrawTilesInGameGrid();
        board.startGame(grid);
	}
	
	public void createnewTile(){
	   position=randomPosition();
	   tile=Tile.newRandomTile();
	   tile.setPosition(position);
	  Arrays.asList(tile).stream().filter(Objects::nonNull).forEach(t->grid.put(t.getPosition(), t));
	   grid.put(position,tile);
	}

	private void redrawTilesInGameGrid() {
		grid.values().stream().filter(Objects::nonNull).forEach(t -> board.addTile(t));
	}

	public void initGrid() {
		traversalX.forEach(x->{
			traversalY.forEach(y->{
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
		board.updateGrid(this.grid);
<<<<<<< HEAD
		board.updateScore(myScore);
=======
		createnewTile();
		board.updateScore(this.score);
>>>>>>> 8e1ae105abd16160c776776bc664387272249a1a
		System.out.println(this.grid.toString());
	}

	//da risolvere: muove solo una tile alla volta non so perchè bisogna rivedere gameLoop forse (?)
	private void moveTiles(Direction direction) {	
		myScore=0;
		sortGrid(direction);
		var parallelTransition=new ParallelTransition();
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
		            
					//parallelTransition.getChildren().add(animation.slidingAnimation(opTile.get(), farthest));
		            //non funziona non so perchè parte dalla posizione dove deve arrivare forse perchè optile è impostata a quella dopo
		            myScore=tile.getValue();
		            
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
					parallelTransition.getChildren().add(animation.slidingAnimation(tile,farthest));

		            parallelTransition.play();
					grid.put(farthest,tile);
					grid.replace(thisPos,null);
					
					tile.setPosition(farthest);
					
				}
				/*aggiungere una nuova tile in una nuova posizione valida tra quelle rimanenti e check lose*/
			});
		});
		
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

	public Map<Pair<Integer,Integer>,Tile> getGrid() {
		return this.grid;
	}	

}
