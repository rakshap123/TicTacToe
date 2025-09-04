package Strategy.Bot;

import Model.Board;
import Model.Cell;
import Model.CellState;
import Model.Move;

import java.util.List;

public class easyBotPlayingStrategy implements botPlayingStrategy{

    @Override
    public Move makeMove(Board board) {
        for(List<Cell> cells: board.getBoard()){
            for(Cell cell: cells){
                if(cell.getState().equals(CellState.EMPTY))
                {
                    return new Move(cell, null);
                }
            }
        }
        return null;
    }
}
