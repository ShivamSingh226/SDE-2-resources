public class Cell {
    int row,col;
    PlayerMark playerMark;
    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }



    public int getCol() {
        return col;
    }



    public PlayerMark getPlayerMark() {
        return playerMark;
    }
    public boolean isEmpty(){
        return this.playerMark==null;
    }
    public void setPlayerMark(PlayerMark playerMark) {
        this.playerMark = playerMark;
    }
}
