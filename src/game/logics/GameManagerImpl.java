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

/**
 * This class is the "mind" of the game, it deals with logic, how to move the
 * tiles, updating the score.
 *
 */
public class GameManagerImpl implements GameManager {

    private static final int MAX_VALUE_TO_WIN = 2048;

    /**
     * This field is the grid of the game.
     */
    protected Map<Pair<Integer, Integer>, Tile> grid;

    /**
     * This field count the score of the game.
     */
    protected int myScore;

    /**
     * This contains the free positions of the game.
     */
    protected Set<Pair<Integer, Integer>> positions = new HashSet<>();

    private final int gridSize;
    private List<Integer> traversalX;
    private List<Integer> traversalY;
    private int maxValue;
    private GameManager.GameStatus status;
    private boolean tilesMoved;
    private int mergePossible;

    /**
     * Constructor.
     * 
     * @param gridSize
     */
    public GameManagerImpl(final int gridSize) {
        this.status = GameManager.GameStatus.PLAYING;
        this.gridSize = gridSize;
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
        final Pair<Integer, Integer> position0 = findRandomFreePosition();
        positions.add(position0);
        final Pair<Integer, Integer> position1 = findRandomFreePosition();

        final Tile tile0 = Tile.newRandomTile();
        final Tile tile1 = Tile.newRandomTile();

        tile0.setPosition(position0);
        tile1.setPosition(position1);

        Arrays.asList(tile0, tile1).stream().filter(Objects::nonNull).forEach(t -> grid.put(t.getPosition(), t));

    }

    @Override
    public void addNewTile(final Pair<Integer, Integer> randomPosition) {
        final var tile = Tile.newRandomTile();
        tile.setPosition(randomPosition);
        grid.put(randomPosition, tile);
    }

    private void sortGrid(final Direction direction) {
        Collections.sort(traversalX,
                direction.equals(Direction.RIGHT) ? Collections.reverseOrder() : Integer::compareTo);
        Collections.sort(traversalY,
                direction.equals(Direction.DOWN) ? Collections.reverseOrder() : Integer::compareTo);
    }

    @Override
    public void moveTiles(final Direction direction) {
        myScore = 0;
        sortGrid(direction);
        tilesMoved = false;
        traversalX.forEach(x -> {
            traversalY.forEach(y -> {
                final var thisPos = new Pair<>(x, y);
                final var opTile = optionalTile(thisPos);
                final var farthest = findFarthestPosition(thisPos, direction);
                final var nextPosition = farthest.offset(direction);
                if (optionalTile(nextPosition).isPresent() && opTile.isPresent() && isMergeable(thisPos, nextPosition)
                        && !(optionalTile(nextPosition).get().isMerged())) {
                    final Tile tile = merge(opTile.get().getValue(), optionalTile(thisPos).get().getValue(),
                            nextPosition);
                    grid.replace(thisPos, null);
                    myScore += tile.getValue();
                    this.maxValue = tile.getValue();
                    if (maxValue == MAX_VALUE_TO_WIN) {
                        this.status = GameManager.GameStatus.WIN;
                    }
                } else if (opTile.isPresent() && !farthest.equals(thisPos)) {
                    final var tile = opTile.get();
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
            if (!isDirectionMergePossible(Direction.LEFT) && !isDirectionMergePossible(Direction.RIGHT)
                    && !isDirectionMergePossible(Direction.UP) && !isDirectionMergePossible(Direction.DOWN)) {
                this.status = GameManager.GameStatus.LOST;
                return true;
            }
        }
        return false;
    }

    /**
     * 
     * @param direction
     * @return if there is merging possible
     */
    private boolean isDirectionMergePossible(final Direction direction) {
        mergePossible = 0;
        sortGrid(direction);
        traversalX.forEach(x -> {
            traversalY.forEach(y -> {
                final var thisPos = new Pair<>(x, y);
                final var opTile = optionalTile(thisPos);
                final var nextPosition = thisPos.offset(direction);
                if (optionalTile(nextPosition).isPresent() && opTile.isPresent()
                        && isMergeable(thisPos, nextPosition)) {
                    mergePossible++;
                }
            });
        });
        return mergePossible != 0;
    }

    /**
     * @param value1
     * @param value2
     * @param nextPosition
     * @return new tile merged with another
     */
    private Tile merge(final int value1, final int value2, final Pair<Integer, Integer> nextPosition) {
        final Tile tile = new Tile(value1 + value2);
        tile.setMerged(true);
        grid.put(nextPosition, tile);
        tile.setPosition(nextPosition);
        return tile;
    }

    @Override
    public boolean isMergeable(final Pair<Integer, Integer> thisPos, final Pair<Integer, Integer> nextPosition) {
        final var first = optionalTile(thisPos).get();
        final var second = optionalTile(nextPosition).get();
        return first.getValue() == second.getValue();
    }

    /**
     * This method return if a position is valid in the grid.
     * 
     * @param pos
     * @return return boolean
     */
    private boolean isValidPosition(final Pair<Integer, Integer> pos) {
        return pos.getX() >= 0 && pos.getX() < gridSize && pos.getY() >= 0 && pos.getY() < gridSize;
    }

    private Optional<Tile> optionalTile(final Pair<Integer, Integer> pos) {
        return Optional.ofNullable(grid.get(pos));
    }

    @Override
    public Pair<Integer, Integer> findRandomFreePosition() {
        final var freePositions = positions.stream().filter(l -> grid.get(l) == null).collect(Collectors.toList());
        if (freePositions.isEmpty()) {
            return null;
        }
        return freePositions.get(new Random().nextInt(freePositions.size()));
    }

    /**
     * @param pos
     * @param direction
     * @return the farthest location from pos in that direction
     */
    private Pair<Integer, Integer> findFarthestPosition(final Pair<Integer, Integer> pos, final Direction direction) {
        Pair<Integer, Integer> farthest;
        Pair<Integer, Integer> position = pos;
        do {
            farthest = position;
            position = farthest.offset(direction);
        } while (isValidPosition(position) && !optionalTile(position).isPresent());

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

    @Override
    public void quitGame() {
        System.exit(0);
    }

    @Override
    public boolean isTileMoved() {
        return tilesMoved;
    }

    @Override
    public boolean winControl() {
        return status == GameManager.GameStatus.WIN;
    }
}
