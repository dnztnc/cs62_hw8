package hexAPawn;
import java.util.ArrayList;
/**
 * A GameTree is a tree of HexBoard positions.
 * 
 * The children of a position are all of the positions that could
 * result from possible moves from that position.  Knowing what
 * positions are possible can enable us to choose the best.
 * 
 * @author Deniz Tanaci
 */
public class GameTree {
	// create instance variables corresponding to GameTree parent, a list of GameTree children, and useful instance variable to store data passed by the constructors.
	HexBoard board; 
	char color;
	GameTree parent;
	HexMove move;
	ArrayList<GameTree> children;
	/**
	 * primary constructor (for new GameTree)
	 * 
	 * @param board with which this tree starts
	 * @param color of the player who gets next move
	 */
	public GameTree(HexBoard board, char color) {
		this(board, color, null, null);
	}
	
	/**
	 * alternative constructor (for moves and positions)
	 * 
	 * Generate a GameTree that generates all possible moves originating from this position,
	 * given whose turn it is.
	 * 
	 * @param board	for this position
	 * @param color	of the player who gets next move
	 * @param move HexMove that gets us from our parent to this position
	 * @param parent GameTree for our parent
	 */
	public GameTree(HexBoard board, char color, HexMove m, GameTree parent) {
		// instantiate appropriate instance and local variables
			this.board = board;
			this.color = color;
			this.parent = parent;
			this.move = m;
			children = new ArrayList<GameTree>();
		// If the opponent has not won
		if (!board.win(HexBoard.opponent(color))) {
			// Iterate over the possible moves that can occur given the current board
			for (HexMove move : board.moves(color)) {
				// Create a new board for each of the available moves
				HexBoard newBoard = new HexBoard(board, move);
				// Add to the list of children GameTrees a new GameTree with the newly-created board, the opponent's color, the move that brought you here, and this GameTree as a parent 
				children.add(new GameTree(newBoard, HexBoard.opponent(color), move, this));
			}
		}
	}

	/**
	 * @return number of possible moves from this position
	 */
	public int numChildren() {
		return children.size();	// return the number of children
	}
	/**
	 * @param i index number
	 * @return GameTree for our i'th child
	 */
	public GameTree getChild(int i) {
		return children.get(i);	// implement getChild so that it returns the i-th child from the 0-index list
	}
	
	/**
	 * @return total number of positions in this (sub) GameTree
	 */
	public int size() {
		int total = 1;	// start with the current node
		for (GameTree child : children) {
			total += child.size();	// add the size of each child subtree
		}
		return total;
	}
	
	// identify and implement other needed GameTree methods
	
	/**
	 * string representation of the board (for this position)
	 */
	public String toString() {
		return board.toString();		// implement toString so that it returns the current's board representation
	}
	
	/**
	 * Simple test program for GameTree class.
	 */
	public static void main(String args[]) {
		// 1. Instantiate a new (initial positions) board
		HexBoard b = new HexBoard(3,3);
		
		// 2. generate GameTree of all possible games
		GameTree t = new GameTree(b, HexBoard.WHITE);
		
		// 3. count the number of possible moves/positions
		int nodes = t.size();
		
		// print out the result
		System.out.println("Initial position:");
		System.out.println(t);
		System.out.println("Size of Tree: " + nodes + 
					((nodes == 252) ? " (Correct)" : " (incorrect)"));
	}
}
