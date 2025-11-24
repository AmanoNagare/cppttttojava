package TicTacToe;

public enum Mark {
	NONE,
	BLACK,
	WHITE,
	SPACE;
	
	public Mark invert() {
		switch (this) {
			case BLACK: return WHITE;
			case WHITE: return BLACK;
			default: return NONE;
		}
	}
}
