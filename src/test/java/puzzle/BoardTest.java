package puzzle;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    // Goal state
    private static final int[] GOAL_TILES = {1, 2, 3, 4, 5, 6, 7, 8, 0};

    @Test
    void testGoalIsGoal() {
        Board goal = new Board(GOAL_TILES);
        assertTrue(goal.isGoal());
    }

    @Test
    void testNonGoalIsNotGoal() {
        Board board = new Board(new int[]{1, 2, 3, 4, 5, 6, 7, 0, 8});
        assertFalse(board.isGoal());
    }

    @Test
    void testConstructorRejectsWrongLength() {
        assertThrows(IllegalArgumentException.class, () -> new Board(new int[]{1, 2, 3}));
    }

    @Test
    void testConstructorRejectsMissingBlank() {
        assertThrows(IllegalArgumentException.class,
                () -> new Board(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}));
    }

    @Test
    void testBlankIndex() {
        Board board = new Board(new int[]{1, 2, 3, 4, 0, 6, 7, 8, 5});
        assertEquals(4, board.getBlankIndex());
    }

    @Test
    void testManhattanDistanceGoal() {
        Board goal = new Board(GOAL_TILES);
        assertEquals(0, goal.manhattanDistance());
    }

    @Test
    void testManhattanDistanceOneMove() {
        // Blank at index 7 instead of 8 → tile 8 is displaced by 1
        Board board = new Board(new int[]{1, 2, 3, 4, 5, 6, 7, 0, 8});
        assertEquals(1, board.manhattanDistance());
    }

    @Test
    void testMisplacedTilesGoal() {
        Board goal = new Board(GOAL_TILES);
        assertEquals(0, goal.misplacedTiles());
    }

    @Test
    void testMisplacedTilesOneMove() {
        // tile 8 is misplaced
        Board board = new Board(new int[]{1, 2, 3, 4, 5, 6, 7, 0, 8});
        assertEquals(1, board.misplacedTiles());
    }

    @Test
    void testGetNeighborsCenter() {
        // Blank in center (index 4) should have 4 neighbors
        Board board = new Board(new int[]{1, 2, 3, 4, 0, 6, 7, 8, 5});
        List<Board.Move> neighbors = board.getNeighbors();
        assertEquals(4, neighbors.size());
    }

    @Test
    void testGetNeighborsCorner() {
        // Blank in top-left corner (index 0) should have 2 neighbors
        Board board = new Board(new int[]{0, 2, 3, 4, 5, 6, 7, 8, 1});
        List<Board.Move> neighbors = board.getNeighbors();
        assertEquals(2, neighbors.size());
    }

    @Test
    void testGetNeighborsEdge() {
        // Blank at index 1 (top middle) should have 3 neighbors
        Board board = new Board(new int[]{1, 0, 3, 4, 5, 6, 7, 8, 2});
        List<Board.Move> neighbors = board.getNeighbors();
        assertEquals(3, neighbors.size());
    }

    @Test
    void testNeighborActionLabels() {
        // Blank at center (index 4): UP, DOWN, LEFT, RIGHT are all valid
        Board board = new Board(new int[]{1, 2, 3, 4, 0, 6, 7, 8, 5});
        List<Board.Move> neighbors = board.getNeighbors();
        List<String> actions = neighbors.stream().map(Board.Move::getAction).toList();
        assertTrue(actions.contains("UP"));
        assertTrue(actions.contains("DOWN"));
        assertTrue(actions.contains("LEFT"));
        assertTrue(actions.contains("RIGHT"));
    }

    @Test
    void testNeighborMoveChangesBlankPosition() {
        // Blank at index 4; after UP it should be at index 1
        Board board = new Board(new int[]{1, 2, 3, 4, 0, 6, 7, 8, 5});
        Board.Move upMove = board.getNeighbors().stream()
                .filter(m -> m.getAction().equals("UP"))
                .findFirst().orElseThrow();
        assertEquals(1, upMove.getResult().getBlankIndex());
    }

    @Test
    void testIsSolvable() {
        Board solvable = new Board(new int[]{1, 2, 3, 4, 5, 6, 7, 0, 8});
        assertTrue(solvable.isSolvable());
    }

    @Test
    void testIsNotSolvable() {
        // Swap tiles 7 and 8 in goal → unsolvable
        Board unsolvable = new Board(new int[]{1, 2, 3, 4, 5, 6, 8, 7, 0});
        assertFalse(unsolvable.isSolvable());
    }

    @Test
    void testEquality() {
        Board a = new Board(new int[]{1, 2, 3, 4, 5, 6, 7, 0, 8});
        Board b = new Board(new int[]{1, 2, 3, 4, 5, 6, 7, 0, 8});
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void testInequality() {
        Board a = new Board(new int[]{1, 2, 3, 4, 5, 6, 7, 0, 8});
        Board b = new Board(new int[]{1, 2, 3, 4, 5, 6, 0, 7, 8});
        assertNotEquals(a, b);
    }

    @Test
    void testToStringContainsExpectedCharacters() {
        Board goal = new Board(GOAL_TILES);
        String s = goal.toString();
        // blank is represented as a space in the goal
        assertTrue(s.contains(" "));
        assertTrue(s.contains("1"));
        assertTrue(s.contains("8"));
    }
}
