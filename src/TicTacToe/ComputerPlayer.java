package TicTacToe;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ComputerPlayer extends Player {
	int level;
	Random rng;
	
	public ComputerPlayer(Board board, int level) {
		super(board, "Computer");
		this.level = level;
		this.rng = new Random();
	}
	
	public int search(Board board) {
		super.boardCheck(board);
		if(board.isWin()) {
			return 1;
		}
		if(board.getSpace() == 0) {
			return 0;
		}
		List<Integer> v = new ArrayList<Integer>();
		board.getSpace(v);
		final int randomIndex = rng.nextInt(v.size());
		int i = v.get(randomIndex);
		board.mark(i);
		return -search(board);
	}
	@Override
	void think(Board board) {
		super.boardCheck(board);
		
		List<Integer> v = new ArrayList<Integer>();
		board.getSpace(v);
		int best = -level - 1;
		int max = best;
		for(int id:v) {
			int score = 0;
			for(int i=0;i<level;i++) {
				Board bd = new Board(super.getBoard().getLen());
				bd.mark(id);
				score += search(bd);
			}
			if (max < score) {
				max = score;
				best = id;
			}
		}
		board.mark(best);
	}

}
