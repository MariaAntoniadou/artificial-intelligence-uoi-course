package puzzle;

/**
 * Entry point for the 8-puzzle solver demo.
 *
 * <p>Demonstrates solving a sample 8-puzzle using both Uniform Cost Search
 * (UCS) and A* Search, and prints the results to standard output.
 *
 * <p>Example initial state:
 * <pre>
 *  1 | 2 | 3
 *  ---------
 *  4 | 5 | 6
 *  ---------
 *  7 |   | 8
 * </pre>
 * Goal state:
 * <pre>
 *  1 | 2 | 3
 *  ---------
 *  4 | 5 | 6
 *  ---------
 *  7 | 8 |
 * </pre>
 */
public class Main {

    public static void main(String[] args) {
        // -----------------------------------------------------------------------
        // Example 1: easy puzzle (1 move to goal)
        // -----------------------------------------------------------------------
        System.out.println("=== Example 1: 1-move puzzle ===");
        int[] easy = {1, 2, 3, 4, 5, 6, 7, 0, 8};
        runBoth(easy);

        // -----------------------------------------------------------------------
        // Example 2: medium puzzle
        // -----------------------------------------------------------------------
        System.out.println("\n=== Example 2: medium puzzle ===");
        int[] medium = {1, 2, 3, 4, 5, 6, 0, 7, 8};
        runBoth(medium);

        // -----------------------------------------------------------------------
        // Example 3: harder puzzle
        // -----------------------------------------------------------------------
        System.out.println("\n=== Example 3: harder puzzle ===");
        int[] harder = {1, 3, 0, 4, 2, 6, 7, 5, 8};
        runBoth(harder);

        // -----------------------------------------------------------------------
        // Example 4: unsolvable configuration
        // -----------------------------------------------------------------------
        System.out.println("\n=== Example 4: unsolvable configuration ===");
        int[] unsolvable = {1, 2, 3, 4, 5, 6, 8, 7, 0}; // swapped 7 and 8 → unsolvable
        Board unsolvableBoard = new Board(unsolvable);
        System.out.println("Initial board:\n" + unsolvableBoard);
        System.out.println("Solvable: " + unsolvableBoard.isSolvable());
        UCS ucs = new UCS();
        System.out.println("UCS result: " + ucs.solve(unsolvableBoard));
    }

    private static void runBoth(int[] tiles) {
        Board board = new Board(tiles);
        System.out.println("Initial board:\n" + board);
        System.out.printf("Manhattan distance: %d  |  Misplaced tiles: %d%n",
                board.manhattanDistance(), board.misplacedTiles());

        // UCS
        UCS ucs = new UCS();
        long t0 = System.nanoTime();
        UCS.SearchResult ucsResult = ucs.solve(board);
        long ucsTime = System.nanoTime() - t0;
        System.out.printf("UCS   -> %s  (%.2f ms)%n", ucsResult, ucsTime / 1_000_000.0);

        // A*
        AStar astar = new AStar();
        t0 = System.nanoTime();
        UCS.SearchResult astarResult = astar.solve(board);
        long astarTime = System.nanoTime() - t0;
        System.out.printf("A*    -> %s  (%.2f ms)%n", astarResult, astarTime / 1_000_000.0);
    }
}
