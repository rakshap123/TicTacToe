package Strategy.Bot;

import Model.Board;
import Model.Move;

public interface botPlayingStrategy {
    public Move makeMove(Board board);

}
