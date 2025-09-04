package Model;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Board {
    private int size;
    private List<List<Cell>> board;
    public Board(int size) {
        this.size = size;
        this.board = new ArrayList<>();//[]
        for (int i = 0; i < size; i++) {
            this.board.add(new ArrayList<>());//[[],[],[]]
            for(int j = 0; j < size; j++) {
                this.board.get(i).add(new Cell(i,j));//[[cell,cell,cell],[cell,cell,cell],[cell,cell,cell]]
            }
        }
    }
    public void printBoard() {
        for(List<Cell> row : board) {
            for(Cell cell : row) {
                cell.display();
            }
            System.out.println();
        }
    }
}
