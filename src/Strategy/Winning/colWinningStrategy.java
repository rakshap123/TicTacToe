package Strategy.Winning;

import Model.Board;
import Model.Move;
import Model.Symbol;
import java.util.HashMap;
import java.util.Map;

public class colWinningStrategy implements winningStrategy{
    private Map<Integer, HashMap<Symbol, Integer>> countMap=new HashMap<>();
    @Override
    public boolean checkWinner(Move move, Board board) {
        int col=move.getCell().getColumn();
        Symbol symbol=move.getPlayer().getSymbol();
        if(!countMap.containsKey(col))
        {
            countMap.put(col, new HashMap<>());
        }
        Map<Symbol, Integer> colMap=countMap.get(col);
        colMap.put(symbol, colMap.getOrDefault(symbol,0) + 1);
        if(colMap.get(symbol)==board.getSize())
            return true;
        else
            return false;
    }
}
