package puzzle;

import java.util.List;

/**
 * A node in a search tree for the 8-puzzle problem.
 *
 * <p>Each node stores:
 * <ul>
 *   <li>the board state,</li>
 *   <li>a reference to its parent node (null for the root),</li>
 *   <li>the action that produced this node from its parent,</li>
 *   <li>{@code g} – the path cost from the start node to this node,</li>
 *   <li>{@code h} – the heuristic estimate from this node to the goal.</li>
 * </ul>
 */
public class Node implements Comparable<Node> {

    private final Board board;
    private final Node parent;
    private final String action;
    private final int g; // path cost from start
    private final int h; // heuristic estimate to goal

    /**
     * Creates a root node (no parent, no action, zero path cost).
     *
     * @param board   the initial board state
     * @param h       heuristic value for this board
     */
    public Node(Board board, int h) {
        this(board, null, null, 0, h);
    }

    /**
     * Creates a child node.
     *
     * @param board   the board state
     * @param parent  the parent node
     * @param action  the action taken to reach this state
     * @param g       path cost from start to this node
     * @param h       heuristic estimate from this node to goal
     */
    public Node(Board board, Node parent, String action, int g, int h) {
        this.board = board;
        this.parent = parent;
        this.action = action;
        this.g = g;
        this.h = h;
    }

    /** Returns the board state at this node. */
    public Board getBoard() { return board; }

    /** Returns the parent node, or {@code null} for the root. */
    public Node getParent() { return parent; }

    /** Returns the action that produced this node. */
    public String getAction() { return action; }

    /** Returns the path cost {@code g} from the start node to this node. */
    public int getG() { return g; }

    /** Returns the heuristic estimate {@code h} from this node to the goal. */
    public int getH() { return h; }

    /**
     * Returns the evaluation function value {@code f = g + h}.
     * <ul>
     *   <li>For UCS, {@code h} is always 0, so {@code f = g}.</li>
     *   <li>For A*, {@code h} is the Manhattan-distance heuristic.</li>
     * </ul>
     */
    public int getF() { return g + h; }

    /**
     * Reconstructs the list of actions from the root to this node.
     *
     * @return list of action strings in order from start to this node
     */
    public List<String> getPath() {
        if (parent == null) {
            return new java.util.ArrayList<>();
        }
        List<String> path = parent.getPath();
        path.add(action);
        return path;
    }

    /**
     * Returns the depth of this node (number of moves from the root).
     * Equivalent to {@code g} when every move costs 1.
     */
    public int depth() { return g; }

    /** Nodes with smaller {@code f} value are ordered first. */
    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.getF(), other.getF());
    }
}
