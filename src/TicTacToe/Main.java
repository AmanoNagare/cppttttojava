package TicTacToe;

import java.util.Scanner;

public class Main {
	private static final Scanner SCANNER = new Scanner(System.in);
	public static void main(String[] args) {
		playGame(new Board(3), 1, 0);
	}
	
	public static void playGame(Board B, int b, int w) {
		Player player0;
		Player player1;
		if(b > 0) {
			player0 = new ComputerPlayer(B, b);
		} else {
			player0 = new HumanPlayer(SCANNER, B);
		}
		if(w > 0) {
			player1 = new ComputerPlayer(B, w);
		} else {
			player1 = new HumanPlayer(SCANNER, B);
		}
		Game game = new Game(B, player0, player1);
		Board board = new Board(B.getLen());
		game.play(board);
	}

}
