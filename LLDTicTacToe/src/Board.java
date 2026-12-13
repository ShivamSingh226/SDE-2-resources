public class Board {
    int size;
    Cell[][] cells;
    public Board(int size) {
        this.size=size;
        this.cells=new Cell[size][size];
        initialize();
    }
    public void initialize() {
        for(int row=0;row<this.size;row++){
            for(int col=0;col<this.size;col++){
                Cell cellobj=new Cell(row,col);
                cells[row][col]=cellobj;
            }
        }
    }

}
