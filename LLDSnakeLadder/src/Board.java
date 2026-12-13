import java.util.concurrent.ThreadLocalRandom;

public class Board {
    Cell[][] cells;
    Board(int boardSize,int numOfSnakes,int numOfLadder) {
        cells =new Cell[boardSize][boardSize];
        for(int i=0;i<boardSize;i++){
            for(int j=0;j<boardSize;j++){
                cells[i][j]=new Cell();
            }
        }
        addSnakesAndLadders(numOfSnakes,numOfLadder);
    }
    public void addSnakesAndLadders(int numOfSnakes,int numOfLadder) {
        while(numOfLadder>0){
            int ladderHead=ThreadLocalRandom.current().nextInt(1,cells.length* cells.length-1);
            int ladderTail=ThreadLocalRandom.current().nextInt(1,cells.length*cells.length-1);
            if(ladderTail<=ladderHead){
                continue;
            }
            Jump jumpObj=new Jump(ladderHead,ladderTail);
            Cell cell=getCell(ladderHead);
            cell.jump=jumpObj;
            numOfLadder--;
        }
        while(numOfSnakes>0){
            int snakeHead= ThreadLocalRandom.current().nextInt(1, cells.length*cells.length-1);
            int snakeTail=ThreadLocalRandom.current().nextInt(1, cells.length*cells.length-1);
            if(snakeTail>=snakeHead){
                continue;
            }
            Jump jumpObj=new Jump(snakeHead,snakeTail);
            Cell cell=getCell(snakeHead);
            cell.jump=jumpObj;
            numOfSnakes--;
        }
    }
    public Cell getCell(int cellNumber){
        int row=cellNumber/cells.length;
        int col=cellNumber%cells.length;
        return cells[row][col];
    }
}
