package puzzle;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SearchAlgorithmsTest {

    // -------------------------------------------------------------------------
    // Helper boards
    // -------------------------------------------------------------------------

    /** Already at goal – zero moves required. */
    private static final int[] GOAL_TILES = {1, 2, 3, 4, 5, 6, 7, 8, 0};

    /** 1 move from goal (blank at index 7, tile 8 at index 8). */
    private static final int[] ONE_MOVE = {1, 2, 3, 4, 5, 6, 7, 0, 8};

    /** 2 moves from goal. */
    private static final int[] TWO_MOVES = {1, 2, 3, 4, 5, 6, 0, 7, 8};

    /** A harder configuration (requires several moves). */
    private static final int[] HARDER = {1, 3, 0, 4, 2, 6, 7, 5, 8};

    /** Unsolvable: tiles 7 and 8 are swapped from the goal. */
    private static final int[] UNSOLVABLE = {1, 2, 3, 4, 5, 6, 8, 7, 0};

    // =========================================================================
    // UCS tests
    // =========================================================================

    @Test
    void ucs_goalState_returnsCostZero() {
        UCS.SearchResult result = new UCS().solve(new Board(GOAL_TILES));
        assertTrue(result.isSuccess());
        assertEquals(0, result.getCost());
        assertTrue(result.getActions().isEmpty());
    }

    @Test
    void ucs_oneMove_returnsCostOne() {
        UCS.SearchResult result = new UCS().solve(new Board(ONE_MOVE));
        assertTrue(result.isSuccess());
        assertEquals(1, result.getCost());
        assertEquals(1, result.getActions().size());
    }

    @Test
    void ucs_twoMoves_returnsCostTwo() {
        UCS.SearchResult result = new UCS().solve(new Board(TWO_MOVES));
        assertTrue(result.isSuccess());
        assertEquals(2, result.getCost());
        assertEquals(2, result.getActions().size());
    }

    @Test
    void ucs_harder_findsOptimalSolution() {
        UCS.SearchResult result = new UCS().solve(new Board(HARDER));
        assertTrue(result.isSuccess());
        // Verify the solution by replaying the actions
        assertTrue(replayActions(new Board(HARDER), result.getActions()));
    }

    @Test
    void ucs_unsolvable_returnsFailure() {
        UCS.SearchResult result = new UCS().solve(new Board(UNSOLVABLE));
        assertFalse(result.isSuccess());
    }

    @Test
    void ucs_nodesExpanded_isPositiveForNonTrivialPuzzle() {
        UCS ucs = new UCS();
        ucs.solve(new Board(HARDER));
        assertTrue(ucs.getNodesExpanded() > 0);
    }

    @Test
    void ucs_solutionPath_validActionsOnly() {
        UCS.SearchResult result = new UCS().solve(new Board(HARDER));
        assertTrue(result.isSuccess());
        List<String> validActions = List.of("UP", "DOWN", "LEFT", "RIGHT");
        for (String action : result.getActions()) {
            assertTrue(validActions.contains(action),
                    "Unexpected action: " + action);
        }
    }

    // =========================================================================
    // A* tests
    // =========================================================================

    @Test
    void astar_goalState_returnsCostZero() {
        UCS.SearchResult result = new AStar().solve(new Board(GOAL_TILES));
        assertTrue(result.isSuccess());
        assertEquals(0, result.getCost());
        assertTrue(result.getActions().isEmpty());
    }

    @Test
    void astar_oneMove_returnsCostOne() {
        UCS.SearchResult result = new AStar().solve(new Board(ONE_MOVE));
        assertTrue(result.isSuccess());
        assertEquals(1, result.getCost());
        assertEquals(1, result.getActions().size());
    }

    @Test
    void astar_twoMoves_returnsCostTwo() {
        UCS.SearchResult result = new AStar().solve(new Board(TWO_MOVES));
        assertTrue(result.isSuccess());
        assertEquals(2, result.getCost());
        assertEquals(2, result.getActions().size());
    }

    @Test
    void astar_harder_findsOptimalSolution() {
        UCS.SearchResult result = new AStar().solve(new Board(HARDER));
        assertTrue(result.isSuccess());
        assertTrue(replayActions(new Board(HARDER), result.getActions()));
    }

    @Test
    void astar_unsolvable_returnsFailure() {
        UCS.SearchResult result = new AStar().solve(new Board(UNSOLVABLE));
        assertFalse(result.isSuccess());
    }

    @Test
    void astar_nodesExpanded_isPositiveForNonTrivialPuzzle() {
        AStar astar = new AStar();
        astar.solve(new Board(HARDER));
        assertTrue(astar.getNodesExpanded() > 0);
    }

    @Test
    void astar_solutionPath_validActionsOnly() {
        UCS.SearchResult result = new AStar().solve(new Board(HARDER));
        assertTrue(result.isSuccess());
        List<String> validActions = List.of("UP", "DOWN", "LEFT", "RIGHT");
        for (String action : result.getActions()) {
            assertTrue(validActions.contains(action),
                    "Unexpected action: " + action);
        }
    }

    // =========================================================================
    // Comparative tests: UCS and A* must agree on optimal cost
    // =========================================================================

    @Test
    void ucsAndAstar_agreeOnOptimalCost_easyPuzzle() {
        Board board = new Board(ONE_MOVE);
        int ucsCost = new UCS().solve(board).getCost();
        int astarCost = new AStar().solve(board).getCost();
        assertEquals(ucsCost, astarCost);
    }

    @Test
    void ucsAndAstar_agreeOnOptimalCost_harderPuzzle() {
        Board board = new Board(HARDER);
        int ucsCost = new UCS().solve(board).getCost();
        int astarCost = new AStar().solve(board).getCost();
        assertEquals(ucsCost, astarCost);
    }

    @Test
    void astar_expandsFewerOrEqualNodesThanUCS() {
        Board board = new Board(HARDER);

        UCS ucs = new UCS();
        ucs.solve(board);

        AStar astar = new AStar();
        astar.solve(board);

        // A* with Manhattan distance should expand fewer or equal nodes than UCS
        assertTrue(astar.getNodesExpanded() <= ucs.getNodesExpanded(),
                String.format("A* (%d) should expand <= nodes than UCS (%d)",
                        astar.getNodesExpanded(), ucs.getNodesExpanded()));
    }

    // =========================================================================
    // Helper
    // =========================================================================

    /**
     * Replays the sequence of actions from the given starting board, and
     * returns {@code true} if the final state is the goal.
     */
    private boolean replayActions(Board start, List<String> actions) {
        Board current = start;
        for (String action : actions) {
            boolean moved = false;
            for (Board.Move move : current.getNeighbors()) {
                if (move.getAction().equals(action)) {
                    current = move.getResult();
                    moved = true;
                    break;
                }
            }
            if (!moved) return false;
        }
        return current.isGoal();
    }
}
