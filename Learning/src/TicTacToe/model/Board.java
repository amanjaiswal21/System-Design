package TicTacToe.model;

public class Board {
    private final Integer size;
    private final PlayingPiece[][] board;

    public Board(int size){
        this.size=size;
        board=new PlayingPiece[size][size];
    }

    public boolean addPiece(int row, int col, PlayingPiece playingPiece){
        if(board[row][col]!=null) return false;
        board[row][col]=playingPiece;
        return true;
    }

    public boolean vacantCell(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(board[i][j]==null) return true;
            }
        }
        return false;
    }

    public Integer getSize(){
        return size;
    }

    public PlayingPiece[][] getBoard(){
        return board;
    }

}
