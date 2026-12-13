import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ThreadLocalRandom;

public class Game {
    Board board;
    Deque<Player> players;
    GameResult result;
    public Game(){
        initializeGame();
    }
    public void initializeGame(){
        board=new Board(3);
        players=new ArrayDeque<>();
        players.add(new Player("Alpha",new PlayerMark(MarkType.X)));
        players.add(new Player("Beta",new PlayerMark(MarkType.O)));
        result=null;
        printBoard();
        startGame();
    }
    public void startGame(){
        int movesMade=0;
        int maxMoves= board.size* board.size;
        while(result==null){
            Player playerTurn=players.pollFirst();
            int row= ThreadLocalRandom.current().nextInt(0,3);
            int col=ThreadLocalRandom.current().nextInt(0,3);
            PlayerMark currMark=playerTurn.mark;
            System.out.println("The current player is "+playerTurn.name + " and his mark is: "+ playerTurn.mark.markType.toString());
            if(!board.cells[row][col].isEmpty()){
                players.addFirst(playerTurn);
                continue;
            }
            board.cells[row][col].setPlayerMark(currMark);
            movesMade++;
            System.out.println(" Player name: "+playerTurn.name + " his mark: "+playerTurn.mark.markType.toString() +" has played on row "+row+ " and col: "+col);
            printBoard();
            players.addLast(playerTurn);
            if(checkWinner(currMark,row,col)){
                result=GameResult.WIN;
                System.out.println("Player "+ playerTurn.name+ " Has WON "+result.toString());

            }
            if(movesMade==maxMoves){
                result=GameResult.DRAW;
                System.out.println(" Match has been drawn");

            }

        }
        return;
    }
    private Player giveTurn(Deque<Player> players){
        Player currentPlayer=players.pollFirst();
        players.addLast(currentPlayer);
        return currentPlayer;
    }
    public boolean checkWinner(PlayerMark playerMark,int row,int col){
        boolean rowMatch=true;
        boolean colMatch=true;
        boolean diagMatch=(row==col);
        boolean antiDiagMatch=(row+col== board.size-1);
        for(int i=0;i< board.size;i++){
            if(board.cells[row][i].isEmpty() || board.cells[row][i].getPlayerMark().markType!=playerMark.markType){
                rowMatch=false;
            }
            if(board.cells[i][col].isEmpty() || board.cells[i][col].getPlayerMark().markType!=playerMark.markType){
                colMatch=false;
            }
            if(diagMatch && (board.cells[i][i].isEmpty() || board.cells[i][i].getPlayerMark().markType!=playerMark.markType)){
                diagMatch=false;
            }
            if(antiDiagMatch &&(board.cells[i][board.size-1-i].isEmpty() || board.cells[i][board.size-1-i].getPlayerMark().markType!=playerMark.markType)){
                antiDiagMatch=false;
            }

        }
        return rowMatch || colMatch || diagMatch || antiDiagMatch;


    }
    public void printBoard() {
        for (int i = 0; i < board.size; i++) {
            for (int j = 0; j < board.size; j++) {
                String symbol = board.cells[i][j].isEmpty()
                        ? "-"
                        : board.cells[i][j].getPlayerMark().markType.toString();
                System.out.print(" " + symbol + " ");
                if (j < board.size - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i < board.size- 1) {
                System.out.println("---+".repeat(board.size - 1) + "---");
            }
        }
        System.out.println();
    }
}
