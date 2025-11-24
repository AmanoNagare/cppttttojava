package TicTacToe;

public class Game {
	private final Player player0;
	private final Player player1;
	private final Board B;
	private Player playerT;
	
	public Game(Board board, Player p0, Player p1) {
		player0 = p0;
		player1 = p1;
		B = board;
		
		B.safeCheckOtherBoard(player0.getBoard());
		B.safeCheckOtherBoard(player1.getBoard());
		
		playerT = player0;
	}
	public void play(Board board) {
		B.safeCheckOtherBoard(board);
		while(board.getSpace() != 0) {
			playerT.think(board);
			board.print();
			if(board.isWin()) {
				System.out.print(playerT.getName());
				System.out.println("の勝ち");
				return;
			}
			playerT = playerT == player0 ? player1 : player0;
		}
		System.out.println("引き分け");
	}
}
