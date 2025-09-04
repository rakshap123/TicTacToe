package Model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Cell {
    private int row, column;
    private Player player;
    private CellState state;
    public Cell(int row, int column) {
        this.row = row;
        this.column = column;
        this.state=CellState.EMPTY;
    }
    public void display() {
        if(player==null) {
            System.out.print("| - |");
        }
        else {
            System.out.print("| "+player.getSymbol().getSym()+" |");
        }
    }
}
