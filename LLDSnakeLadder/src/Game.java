import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class Game {
    Board board;
    Deque<Player> players;
    Dice dice;
    Player winner;
    public Game() {
        initializeGame();

    }
    public void initializeGame() {
        board=new Board(10,5,4);
        players=new ArrayDeque<>();
        dice=new Dice();
        winner=null;
        addPlayers();
        startGame();
    }
    public void addPlayers(){
        Player player1=new Player("Alpha",0);
        Player player2=new Player("Beta",0);
        players.add(player1);
        players.add(player2);
    }
    public void startGame(){
        while(winner==null){
            Player playerTurn=findPlayerTurn();
            System.out.println(playerTurn.id + " its current position is "+playerTurn.currPos);
            int diceResult=dice.getNumFromThrow();
            int oldPos=playerTurn.currPos;
            int newPos=playerTurn.currPos+diceResult;
            playerTurn.currPos= jumpCheck(newPos);
            if(playerTurn.currPos>board.cells.length*board.cells.length){
                playerTurn.currPos=oldPos;
                System.out.println(playerTurn.id + " its current position is "+playerTurn.currPos);
                continue;
            }
            System.out.println(playerTurn.id + " its current position is "+playerTurn.currPos);
            if(playerTurn.currPos==board.cells.length * board.cells.length){
                winner=playerTurn;
            }


        }
        System.out.println(winner.id + " won!");
    }
    public Player findPlayerTurn(){
        Player temp= players.pollFirst();
        players.addLast(temp);
        return temp;

    }
    public int jumpCheck(int pos){
        if(pos>board.cells.length*board.cells.length-1){
            return pos;
        }
        Cell cell= board.getCell(pos);
        if(cell.jump!=null && cell.jump.start == pos){
            String result=(cell.jump.end>pos)?"Ladder":"Snake";
            System.out.println("The player got on :" +result);
            pos=cell.jump.end;

        }
        return pos;
    }

}
