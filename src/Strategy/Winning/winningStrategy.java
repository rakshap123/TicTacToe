package Strategy.Winning;

import Model.Board;
import Model.Move;

public interface winningStrategy {
    public boolean checkWinner(Move move, Board board);

}
