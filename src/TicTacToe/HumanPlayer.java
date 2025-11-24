package TicTacToe;

import java.util.Scanner;

public class HumanPlayer extends Player {
	private final Scanner scanner;
	
	public HumanPlayer(Scanner scanner, Board board) {
		super(board, "you");
		this.scanner = scanner;
	}

	@Override
	void think(Board board) {
		super.boardCheck(board);
		while(true) {
			final int x = scanner.nextInt();
			final int y = scanner.nextInt();
			board.mark(x, y);
			break;
		}
	}

}
