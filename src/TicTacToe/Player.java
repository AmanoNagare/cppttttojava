package TicTacToe;

public abstract class Player {
	private String name;
	private final Board B;
	
	public Player(Board board, String str) {
		B = board;
		name = str;
	}
	String getName() {
		return name;
	}
	public Board getBoard() {
		return B;
	}
	
	void boardCheck(Board board) {
		B.safeCheckOtherBoard(board);
	}
	abstract void think(Board board);
}
