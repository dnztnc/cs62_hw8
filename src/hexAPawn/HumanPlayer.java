package hexAPawn;

import java.util.Scanner;

// Any useful imports to read input from user
// @author Deniz Tanaci


public class HumanPlayer implements Player {

	// Any instance variables
	char color;


	public HumanPlayer(char color) {
		this.color = color;
	}

	public Player play(GameTree node, Player opponent) {

        // Print current board
		System.out.println(node);


        // if the state is a winning state for the opponent or there aren't any moves:
		if (node.board.win(HexBoard.opponent(color)) || node.numChildren() == 0) {
			return opponent;//    return the opponent
		} else {    
        	//    Print all available moves in the form of "1: Move from [1,1] to [2,1]." etc.
			for (int i = 0; i < node.numChildren(); i++) {
				System.out.println((i + 1) + ": " + node.getChild(i).move);
			}
       		 //    Ask the user for which move they have chosen
			int chosenIndex = -1;
			Scanner scanner = new Scanner(System.in);

			while (chosenIndex < 1 || chosenIndex > node.numChildren()) {
				System.out.print("Enter the number of your preferred move: ");

				if (scanner.hasNextInt()) {
					chosenIndex = scanner.nextInt();

					if (chosenIndex < 1 || chosenIndex > node.numChildren()) {
						System.out.println("Invalid input. Please enter a number between 1 and " + node.numChildren() + ".");
					}
				} else {
					scanner.next();
					System.out.println("Invalid input. Please enter a number between 1 and " + node.numChildren() + ".");
				}
			}			
			//    Find the GameTree child that corresponds to the chosen move (be careful if you have printed the moves starting at 1) 
			//    return opponent.play on the chosen child with "this" player as the opponent
			return opponent.play(node.getChild(chosenIndex-1), this);
		} 

	}

	public String toString() {
		return color == HexBoard.BLACK ? "black" : "white";
	}

	public static void main(String s[]) {
		HumanPlayer h1 = new HumanPlayer(HexBoard.WHITE);
		HumanPlayer h2 = new HumanPlayer(HexBoard.BLACK);
		System.out.println(
			h1.play(new GameTree(new HexBoard(), HexBoard.WHITE), h2)+" wins");
	}
}
