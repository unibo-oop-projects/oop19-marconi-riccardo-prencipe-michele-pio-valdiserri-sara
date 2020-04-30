package game.logics;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

import javafx.scene.Group;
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
	private Tile tile0;
	private Tile tile1;
	private int x;
	private int y;
	
	public GameManager(int gridSize) {  //costruttore per la grandezza della griglia di default 4x4
		this.gridSize=gridSize;
		this.grid=new HashMap<>();
		this.selected= new HashSet<>();
		this.board=new GameBoard(gridSize);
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
		position0=randomPosition();
		position1=randomPosition();
		
		tile0 =Tile.newRandomTile();
		tile1 =Tile.newRandomTile();
		
        tile0.setPosition(position0);
        tile1.setPosition(position1);
        
        Arrays.asList(tile0,tile1).stream().filter(Objects::nonNull).forEach(t ->grid.put(t.getPosition(), t));
        
        grid.put(position0, tile0);
        grid.put(position1, tile1);
        redrawTilesInGameGrid();
        board.startGame(grid);
	}

	private void redrawTilesInGameGrid() {
		grid.values().stream().filter(Objects::nonNull).forEach(t -> board.addTile(t));
	}

	public void initGrid() {
			for(int i=0;i<gridSize;i++) {
				for(int j=0;j<gridSize;j++) {
					grid.put(new Pair<>(j,i), null); //non andava bene con tile.empty() perchè forse è meglio con gli optional
				}
			}
	}
	
	public void move(Direction direction) {
		moveTiles(direction);
		board.updateGrid(this.grid);
		System.out.println(this.grid.toString());
	}

	//da risolvere: muove solo una tile alla volta non so perchè bisogna rivedere gameLoop forse (?)
	private void moveTiles(Direction direction) {		
		for(int i=0;i<gridSize;i++){
			for(int j=0;j<gridSize;j++) {
				var thisPos=new Pair<>(j,i);
				var farthest=findFarthestLocation(thisPos, direction); 
				var opTile = optionalTile(thisPos);
				
	             //se c'è una tile in quella posizione e non è in posizione più lontana in quella direzione allora si muove
	             if (opTile.isPresent() && !farthest.equals(thisPos)) {
		            var tile = opTile.get();
		            //mette in position più lontana la tile in position (j,i) 	
		            grid.put(farthest, tile);
		            //mette a null la vecchia position
		            grid.replace(thisPos, null);
		            
		            tile.setPosition(farthest);
	             }
			}
		}
		redrawTilesInGameGrid();
		//non so se bisogna ridisegnarle qui o in gameBoard(?)
	    // caccia eccezioni perchè vengono aggiunti figli tile duplicati e non istanziati al group( nodo di javafx della griglia è duplicato visto che lo ridisegni sopra senza istanziarne un altro)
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
