package puzzle;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * A* Search for the 8-puzzle problem.
 *
 * <p>A* expands nodes in order of increasing {@code f = g + h}, where:
 * <ul>
 *   <li>{@code g} is the path cost from the start state to the current node,</li>
 *   <li>{@code h} is an admissible heuristic estimating the cost from the
 *       current node to the goal.</li>
 * </ul>
 *
 * <p>This implementation uses the <em>Manhattan distance</em> heuristic, which
 * counts the sum of horizontal and vertical distances each tile must travel to
 * reach its goal position. Manhattan distance is admissible (never
 * over-estimates) and consistent (satisfies the triangle inequality), so A*
 * with this heuristic is both complete and optimal.
 *
 * <p>The algorithm uses a priority queue (min-heap) keyed on {@code f}, and a
 * closed set to avoid re-expanding already-visited states.
 */
public class AStar {

    private int nodesExpanded;

    public AStar() {
        this.nodesExpanded = 0;
    }

    /**
     * Solves the puzzle from {@code initial} using A* Search.
     *
     * @param initial the starting board configuration
     * @return a {@link UCS.SearchResult} containing the solution path and
     *         statistics, or a failed result if no solution exists
     */
    public UCS.SearchResult solve(Board initial) {
        if (!initial.isSolvable()) {
            return UCS.SearchResult.failure("Board is not solvable.");
        }

        nodesExpanded = 0;

        // frontier: min-heap ordered by f = g + h
        PriorityQueue<Node> frontier = new PriorityQueue<>();
        // explored: board state -> best f found so far
        Map<Board, Integer> explored = new HashMap<>();

        int h0 = initial.manhattanDistance();
        Node root = new Node(initial, h0);
        frontier.add(root);

        while (!frontier.isEmpty()) {
            Node current = frontier.poll();
            Board currentBoard = current.getBoard();

            if (currentBoard.isGoal()) {
                return UCS.SearchResult.success(current.getPath(), current.getG(), nodesExpanded);
            }

            // Skip if we have already reached this state with a lower or equal f
            if (explored.containsKey(currentBoard)
                    && explored.get(currentBoard) <= current.getF()) {
                continue;
            }
            explored.put(currentBoard, current.getF());
            nodesExpanded++;

            for (Board.Move move : currentBoard.getNeighbors()) {
                Board nextBoard = move.getResult();
                int nextG = current.getG() + 1;
                int nextH = nextBoard.manhattanDistance();
                int nextF = nextG + nextH;

                if (!explored.containsKey(nextBoard)
                        || explored.get(nextBoard) > nextF) {
                    Node child = new Node(nextBoard, current, move.getAction(), nextG, nextH);
                    frontier.add(child);
                }
            }
        }

        return UCS.SearchResult.failure("No solution found.");
    }

    /** Returns the number of nodes expanded during the last call to {@link #solve}. */
    public int getNodesExpanded() {
        return nodesExpanded;
    }
}
