package TicTacToe;

import java.util.List;

public class Board {
	private int Len;
	Mark[] squares;
	private Mark turn;
	private int space;
	private int last;
	private int index(int x, int y) {
		return x + y * (Len + 2);
	}
	
	public Board(int len) {
		this.Len = len;
		squares = new Mark[(Len+2)*(Len+2)];
		turn = Mark.BLACK;
		space = Len * Len;
		last = 0;
		for(int y=1;y<=Len;y++) {
			for(int x=1;x<=Len;x++) {
				squares[index(x, y)] = Mark.SPACE;
			}
		}
	}
	public Mark getTurn() {
		return turn;
	}
	public int getSpace() {
		return space;
	}
	public void getSpace(List<Integer> v) {
		for(int i=index(1, 1);i<=index(Len, Len);i++) {
			if(squares[i] == Mark.SPACE) {
				v.add(i);
			}
		}
	}
	public void mark(int i) {
		squares[i] = turn;
		turn = turn.invert();
		space--;
		last = i;
	}
	public boolean mark(int x, int y) {
		int i = index(x, y);
		if(squares[i] == Mark.SPACE) {
			mark(i);
			return true;
		}
		return false;
	}
	public boolean isWin() {
		if(last == 0) {
			return false;
		}
		Mark m = squares[last];
		int[] temp = { 1, Len + 1, Len + 2, Len + 3 };
		for(int d:temp) {
			if(m == squares[last + d]) {
				if(m == squares[last + d * 2]) {
					if(Len == 3) {
						return true;
					}
					if(m == squares[last + d * 3]) {
						return true;
					}
					if(m == squares[last - d]) {
						return true;
					}
				}else if(m == squares[last - d]) {
					if(Len == 3) {
						return true;
					}
					if(m == squares[last - d * 2]) {
						return true;
					}
				}
			}else if(m == squares[last - d]) {
				if(m == squares[last - d * 2]) {
					if(Len == 3) {
						return true;
					}
					if(m == squares[last - d * 3]) {
						return true;
					}
				}
			}
		}
		return false;
	}
	public void print() {
		System.out.print(" ");
		for(int x=1;x<=Len;x++) {
			System.out.print(" ");
			System.out.print(x);
		}
		System.out.println();
		System.out.print("-+");
		System.out.print("-".repeat(Len * 2));
		System.out.println("+");
		for(int y=1;y<=Len;y++) {
			System.out.print(y);
			System.out.print("|");
			for(int x=1;x<=Len;x++) {
				System.out.print(
					switch(squares[index(x, y)]) {
						case Mark.BLACK -> "● ";
						case Mark.WHITE -> "○ ";
						default -> ". ";
					}
				);
			}
			System.out.println("|");
		}
		System.out.print("-+");
		System.out.print("-".repeat(Len * 2));
		System.out.println("+");
	}
	public int getLen() {
		return Len;
	}
	public void safeCheckOtherBoard(Board other) {
		if(other != null) {
			if(Len != other.getLen()) {
				throw new IllegalArgumentException("Len mismatch");
			}
		}
	}
}
