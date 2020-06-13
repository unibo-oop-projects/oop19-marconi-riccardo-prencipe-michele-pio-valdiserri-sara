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
import javafx.scene.Group;

public class GameManager extends Group implements GameManagerI {
    
    protected Map<Pair<Integer, Integer>, Tile> grid;
    private int gridSize;
    private Pair<Integer, Integer> position0;
    private Pair<Integer, Integer> position1;
    private Tile tile0;
    private Tile tile1;
    private List<Integer> traversalX;
    private List<Integer> traversalY;
    private static final int MAX_VALUE_TO_WIN=2048;
    protected int myScore;
    protected Set<Pair<Integer, Integer>> positions = new HashSet<>();
    private int maxValue;
    private GameManagerI.GameStatus status;
    private boolean tilesMoved = false;
    private int mergePossible;

    public GameManager(int gridSize) {
	this.status = GameManagerI.GameStatus.PLAYING;
	this.gridSize = gridSize;
	initGrid();
	startGame();
	System.out.println(this.grid.toString());
    }

    @Override
    public void initGrid() {
	this.grid = new HashMap<>();
	this.traversalX = IntStream.range(0, gridSize).boxed().collect(Collectors.toList());
	this.traversalY = IntStream.range(0, gridSize).boxed().collect(Collectors.toList());
	grid.clear();
	positions.clear();
	traversalX.forEach(x -> {
	    traversalY.forEach(y -> {
		positions.add(new Pair<>(x, y));
		grid.put(new Pair<>(x, y), null);
	    });
	});
    }

    @Override
    public void startGame() {
	position0 = findRandomFreePosition();

	tile0 = Tile.newRandomTile();
	tile1 = Tile.newRandomTile();

	tile0.setPosition(position0);

	Arrays.asList(tile0).stream().filter(Objects::nonNull).forEach(t -> grid.put(t.getPosition(), t));

	position1 = findRandomFreePosition();

	tile1.setPosition(position1);

	Arrays.asList(tile1).stream().filter(Objects::nonNull).forEach(t -> grid.put(t.getPosition(), t));

    }

    @Override
    public void addNewTile(Pair<Integer, Integer> randomPosition) {
	var tile = Tile.newRandomTile();
	tile.setPosition(randomPosition);
	grid.put(randomPosition, tile);
    }

    private void sortGrid(Direction direction) {
	Collections.sort(traversalX,
		direction.equals(Direction.RIGHT) ? Collections.reverseOrder() : Integer::compareTo);
	Collections.sort(traversalY,
		direction.equals(Direction.DOWN) ? Collections.reverseOrder() : Integer::compareTo);
    }

    @Override
    public void moveTiles(Direction direction) {
	myScore = 0;
	sortGrid(direction);
	tilesMoved = false;
	traversalX.forEach(x -> {
	    traversalY.forEach(y -> {
		var thisPos = new Pair<>(x, y);
		var opTile = optionalTile(thisPos);
		var farthest = findFarthestLocation(thisPos, direction);
		var nextPosition = farthest.offset(direction);
		if (optionalTile(nextPosition).isPresent() && opTile.isPresent() && isMergeable(thisPos, nextPosition)
			&& !(optionalTile(nextPosition).get().isMerged())) {
		    Tile tile = merge(opTile.get().getValue(), optionalTile(thisPos).get().getValue(), nextPosition);
		    grid.replace(thisPos, null);
		    myScore += tile.getValue();
		    this.maxValue = tile.getValue();
		    if (maxValue == MAX_VALUE_TO_WIN) {
			this.status = GameManagerI.GameStatus.WIN;
		    }
		} else if (opTile.isPresent() && !farthest.equals(thisPos)) {
		    var tile = opTile.get();
		    grid.put(farthest, tile);
		    grid.replace(thisPos, null);
		    tile.setPosition(farthest);
		}
	    });
	});
	tilesMoved = true;
	grid.values().stream().filter(Objects::nonNull).forEach(t -> t.setMerged(false));
    }

    @Override
    public boolean lostControl() {
	if (findRandomFreePosition() == null) {
	    if (isDirectionMergePossible(Direction.LEFT) == false && isDirectionMergePossible(Direction.RIGHT) == false
		    && isDirectionMergePossible(Direction.UP) == false
		    && isDirectionMergePossible(Direction.DOWN) == false) {
		this.status = GameManagerI.GameStatus.LOST;
		return true;
	    }
	}
	return false;
    }

    private boolean isDirectionMergePossible(Direction direction) {
	mergePossible = 0;
	for (int x = 0; x < gridSize - 1; x++) {
	    for (int y = 0; y < gridSize - 1; y++) {
		var thisPos = new Pair<>(x, y);
		var opTile = optionalTile(thisPos);
		var nextPosition = thisPos.offset(direction);
		if (optionalTile(nextPosition).isPresent() && opTile.isPresent()
			&& isMergeable(thisPos, nextPosition)) {
		    mergePossible++;
		}
	    }
	}
	return mergePossible != 0;
    }

    private Tile merge(int value1, int value2, Pair<Integer, Integer> nextPosition) {
	Tile tile = new Tile(value1 + value2);
	tile.setMerged(true);
	grid.put(nextPosition, tile);
	tile.setPosition(nextPosition);
	return tile;
    }

    @Override
    public boolean isMergeable(Pair<Integer, Integer> thisPos, Pair<Integer, Integer> nextPosition) {
	var first = optionalTile(thisPos).get();
	var second = optionalTile(nextPosition).get();
	return first.getValue() == second.getValue();
    }

    private boolean isValidPosition(Pair<Integer, Integer> pos) {
	return pos.getX() >= 0 && pos.getX() < gridSize && pos.getY() >= 0 && pos.getY() < gridSize;
    }
    
    private Optional<Tile> optionalTile(Pair<Integer, Integer> pos) {
	return Optional.ofNullable(grid.get(pos));
    }

    @Override
    public Pair<Integer, Integer> findRandomFreePosition() {
	var freePositions = positions.stream().filter(l -> grid.get(l) == null).collect(Collectors.toList());
	if (freePositions.isEmpty()) {
	    return null;
	}
	return freePositions.get(new Random().nextInt(freePositions.size()));
    }

    
    private Pair<Integer, Integer> findFarthestLocation(Pair<Integer, Integer> pos, Direction direction) {
	Pair<Integer, Integer> farthest;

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
    public Map<Pair<Integer, Integer>, Tile> getGrid() {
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
	return status == GameManagerI.GameStatus.WIN;
    }
}
