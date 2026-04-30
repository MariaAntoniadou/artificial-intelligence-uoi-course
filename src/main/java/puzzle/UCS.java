package puzzle;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Uniform Cost Search (UCS) for the 8-puzzle problem.
 *
 * <p>UCS expands nodes in order of increasing path cost {@code g}. Every move
 * has cost 1, so UCS behaves like breadth-first search but is generalisable to
 * variable-cost actions. It is guaranteed to find the optimal (least-cost)
 * solution.
 *
 * <p>The algorithm uses a priority queue (min-heap) keyed on {@code g}, and a
 * closed set to avoid re-expanding already-visited states.
 */
public class UCS {

    private int nodesExpanded;

    public UCS() {
        this.nodesExpanded = 0;
    }

    /**
     * Solves the puzzle from {@code initial} using Uniform Cost Search.
     *
     * @param initial the starting board configuration
     * @return a {@link SearchResult} containing the solution path and
     *         statistics, or a failed result if no solution exists
     */
    public SearchResult solve(Board initial) {
        if (!initial.isSolvable()) {
            return SearchResult.failure("Board is not solvable.");
        }

        nodesExpanded = 0;

        // frontier: min-heap ordered by g (path cost)
        PriorityQueue<Node> frontier = new PriorityQueue<>();
        // explored: board state -> best g found so far
        Map<Board, Integer> explored = new HashMap<>();

        Node root = new Node(initial, 0);
        frontier.add(root);

        while (!frontier.isEmpty()) {
            Node current = frontier.poll();
            Board currentBoard = current.getBoard();

            if (currentBoard.isGoal()) {
                return SearchResult.success(current.getPath(), current.getG(), nodesExpanded);
            }

            // Skip if we have already reached this state with a lower cost
            if (explored.containsKey(currentBoard)
                    && explored.get(currentBoard) <= current.getG()) {
                continue;
            }
            explored.put(currentBoard, current.getG());
            nodesExpanded++;

            for (Board.Move move : currentBoard.getNeighbors()) {
                Board nextBoard = move.getResult();
                int nextG = current.getG() + 1; // each move costs 1

                if (!explored.containsKey(nextBoard)
                        || explored.get(nextBoard) > nextG) {
                    Node child = new Node(nextBoard, current, move.getAction(), nextG, 0);
                    frontier.add(child);
                }
            }
        }

        return SearchResult.failure("No solution found.");
    }

    /** Returns the number of nodes expanded during the last call to {@link #solve}. */
    public int getNodesExpanded() {
        return nodesExpanded;
    }

    // -------------------------------------------------------------------------

    /**
     * Encapsulates the outcome of a search.
     */
    public static class SearchResult {
        private final boolean success;
        private final List<String> actions;
        private final int cost;
        private final int nodesExpanded;
        private final String message;

        private SearchResult(boolean success, List<String> actions,
                             int cost, int nodesExpanded, String message) {
            this.success = success;
            this.actions = actions;
            this.cost = cost;
            this.nodesExpanded = nodesExpanded;
            this.message = message;
        }

        static SearchResult success(List<String> actions, int cost, int nodesExpanded) {
            return new SearchResult(true, actions, cost, nodesExpanded, "Solution found.");
        }

        static SearchResult failure(String message) {
            return new SearchResult(false, List.of(), -1, 0, message);
        }

        /** Returns {@code true} if a solution was found. */
        public boolean isSuccess() { return success; }

        /** Returns the ordered list of actions from start to goal. */
        public List<String> getActions() { return actions; }

        /** Returns the total path cost (equals the number of moves). */
        public int getCost() { return cost; }

        /** Returns the number of nodes expanded during the search. */
        public int getNodesExpanded() { return nodesExpanded; }

        /** Returns a human-readable status message. */
        public String getMessage() { return message; }

        @Override
        public String toString() {
            if (!success) return "FAILURE: " + message;
            return String.format("SUCCESS | Cost: %d | Nodes expanded: %d | Actions: %s",
                    cost, nodesExpanded, actions);
        }
    }
}
