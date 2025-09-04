package Strategy.Winning;

import Model.Board;
import Model.Move;
import Model.Symbol;

import java.util.HashMap;
import java.util.Map;

public class diagonalWinningStrategy implements winningStrategy{
    private Map<Symbol, Integer> leftMap=new HashMap<>();
    private Map<Symbol, Integer> rightMap=new HashMap<>();
    @Override
    public boolean checkWinner(Move move, Board board) {
        int row=move.getCell().getRow();
        int col=move.getCell().getColumn();
        Symbol symbol=move.getPlayer().getSymbol();
        if(row==col)
        {
            leftMap.put(symbol, leftMap.getOrDefault((symbol),0)+1);
            if(leftMap.get(symbol)== board.getSize())
            {
                return true;
            }
        }
        if(row+col== board.getSize()-1)
        {
            rightMap.put(symbol, rightMap.getOrDefault((symbol),0)+1);
            if(rightMap.get(symbol)== board.getSize())
            {
                return true;
            }
        }
        return false;
    }
}
