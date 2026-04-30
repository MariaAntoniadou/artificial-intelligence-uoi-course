package puzzle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Represents the state of an 8-puzzle board.
 *
 * <p>The board is stored as a flat int array of length 9, where 0 denotes the
 * blank tile. Indices map to positions in a 3×3 grid:
 * <pre>
 *  0 | 1 | 2
 *  ---------
 *  3 | 4 | 5
 *  ---------
 *  6 | 7 | 8
 * </pre>
 * The goal state is {@code [1, 2, 3, 4, 5, 6, 7, 8, 0]}.
 */
public class Board {

    /** Size of one side of the puzzle grid. */
    public static final int SIZE = 3;

    /** Goal tile arrangement. */
    public static final int[] GOAL = {1, 2, 3, 4, 5, 6, 7, 8, 0};

    private final int[] tiles;
    private final int blankIndex;

    /**
     * Creates a Board from the given tile array.
     *
     * @param tiles a 9-element array; 0 represents the blank tile
     * @throws IllegalArgumentException if the array length is not 9
     */
    public Board(int[] tiles) {
        if (tiles.length != SIZE * SIZE) {
            throw new IllegalArgumentException("Tile array must have exactly 9 elements.");
        }
        this.tiles = Arrays.copyOf(tiles, tiles.length);
        int blank = -1;
        for (int i = 0; i < tiles.length; i++) {
            if (tiles[i] == 0) {
                blank = i;
                break;
            }
        }
        if (blank == -1) {
            throw new IllegalArgumentException("Tile array must contain a blank (0) tile.");
        }
        this.blankIndex = blank;
    }

    /** Returns the tile value at the given index (0–8). */
    public int getTile(int index) {
        return tiles[index];
    }

    /** Returns the index of the blank tile. */
    public int getBlankIndex() {
        return blankIndex;
    }

    /** Returns a copy of the internal tile array. */
    public int[] getTiles() {
        return Arrays.copyOf(tiles, tiles.length);
    }

    /** Returns {@code true} if this board matches the goal state. */
    public boolean isGoal() {
        return Arrays.equals(tiles, GOAL);
    }

    /**
     * Returns the Manhattan-distance heuristic: the sum of the distances of
     * each tile from its goal position (blank tile excluded).
     */
    public int manhattanDistance() {
        int distance = 0;
        for (int i = 0; i < tiles.length; i++) {
            int tile = tiles[i];
            if (tile == 0) continue;
            // Goal position for tile value t is index (t-1) in the GOAL array
            int goalIndex = tile - 1;
            int currentRow = i / SIZE;
            int currentCol = i % SIZE;
            int goalRow = goalIndex / SIZE;
            int goalCol = goalIndex % SIZE;
            distance += Math.abs(currentRow - goalRow) + Math.abs(currentCol - goalCol);
        }
        return distance;
    }

    /**
     * Returns the misplaced-tiles heuristic: the number of non-blank tiles
     * that are not in their goal position.
     */
    public int misplacedTiles() {
        int count = 0;
        for (int i = 0; i < tiles.length; i++) {
            if (tiles[i] != 0 && tiles[i] != GOAL[i]) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns a list of boards reachable by a single move of the blank tile.
     * Each element is a {@code Board} that results from sliding a neighbouring
     * tile into the blank position.
     *
     * @return list of (action, resulting board) pairs
     */
    public List<Move> getNeighbors() {
        List<Move> moves = new ArrayList<>();
        int row = blankIndex / SIZE;
        int col = blankIndex % SIZE;

        // Move blank UP (tile above slides down)
        if (row > 0) {
            moves.add(new Move("UP", swap(blankIndex, blankIndex - SIZE)));
        }
        // Move blank DOWN
        if (row < SIZE - 1) {
            moves.add(new Move("DOWN", swap(blankIndex, blankIndex + SIZE)));
        }
        // Move blank LEFT
        if (col > 0) {
            moves.add(new Move("LEFT", swap(blankIndex, blankIndex - 1)));
        }
        // Move blank RIGHT
        if (col < SIZE - 1) {
            moves.add(new Move("RIGHT", swap(blankIndex, blankIndex + 1)));
        }

        return moves;
    }

    /** Returns a new Board with the tiles at positions {@code i} and {@code j} swapped. */
    private Board swap(int i, int j) {
        int[] newTiles = Arrays.copyOf(tiles, tiles.length);
        int tmp = newTiles[i];
        newTiles[i] = newTiles[j];
        newTiles[j] = tmp;
        return new Board(newTiles);
    }

    /**
     * Returns {@code true} if this board is solvable.
     *
     * <p>An 8-puzzle configuration is solvable if and only if the number of
     * inversions is even (since the grid width is odd).
     */
    public boolean isSolvable() {
        int inversions = 0;
        for (int i = 0; i < tiles.length; i++) {
            if (tiles[i] == 0) continue;
            for (int j = i + 1; j < tiles.length; j++) {
                if (tiles[j] == 0) continue;
                if (tiles[i] > tiles[j]) {
                    inversions++;
                }
            }
        }
        return inversions % 2 == 0;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Board)) return false;
        Board other = (Board) obj;
        return Arrays.equals(this.tiles, other.tiles);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(tiles);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tiles.length; i++) {
            sb.append(tiles[i] == 0 ? " " : tiles[i]);
            if ((i + 1) % SIZE == 0) {
                sb.append("\n");
            } else {
                sb.append("|");
            }
        }
        return sb.toString();
    }

    // -------------------------------------------------------------------------

    /** A single move: an action label and the resulting board. */
    public static class Move {
        private final String action;
        private final Board result;

        public Move(String action, Board result) {
            this.action = action;
            this.result = result;
        }

        public String getAction() { return action; }
        public Board getResult() { return result; }
    }
}
