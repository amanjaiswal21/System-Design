package TicTacToe;

import TicTacToe.model.Board;
import TicTacToe.model.Player;
import TicTacToe.model.PlayingPiece;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class TicTacToe {
    Deque<Player>players;
    Board board;
    Player winnerPlayer;

    public void initialize(){
        players=new LinkedList<>();
        Player p1=new Player("Aman", PlayingPiece.X);
        Player p2=new Player("Khushbu",PlayingPiece.O);
        players.add(p1);
        players.add(p2);

        board=new Board(3);
    }

    public Player startGame(){

        boolean winner=false;
        while(!winner){
            printBoard(board);
            Player p1=players.getFirst();
            players.poll();
            System.out.println(p1.getPlayerName()+ " "+"Enter the valid row column");
            Scanner scanner=new Scanner(System.in);
            int a=scanner.nextInt();
            int b=scanner.nextInt();
            boolean isEmpty=board.vacantCell();
            if(!isEmpty){
                System.out.println("Game is tie");
                return winnerPlayer;
            }
            boolean check= validRowCol(a,b);
            if(check==false){
                players.addFirst(p1);
                continue;
            }
            board.addPiece(a,b,p1.getPlayingPiece());
            players.addLast(p1);
            winner=checkWinner(a,b,p1.getPlayingPiece());
            if(winner)
                winnerPlayer=p1;
        }
       return winnerPlayer;
    }
    private boolean validRowCol(int a,int b){
        if(a<0 || a>= board.getSize() || b<0 || b>= board.getSize() || board.getBoard()[a][b]!=null)
            return false;

        return true;
    }
    private boolean checkWinner(int row,int col,PlayingPiece playingPiece){
        boolean rowMatch = true;
        boolean columnMatch = true;
        boolean diagonalMatch = true;
        boolean antiDiagonalMatch = true;

        // Check Row
        for (int i = 0; i < board.getSize(); i++) {
            if (board.getBoard()[row][i] == null || board.getBoard()[row][i] != playingPiece) {
                rowMatch = false;
                break;
            }
        }

        // Check Column
        for (int i = 0; i < board.getSize(); i++) {
            if (board.getBoard()[i][col] == null || board.getBoard()[i][col] != playingPiece) {
                columnMatch = false;
                break;
            }
        }

        // Check Diagonally
        for (int i = 0, j = 0; i < board.getSize(); i++, j++) {
            if (board.getBoard()[i][j] == null || board.getBoard()[i][j] != playingPiece) {
                diagonalMatch = false;
                break;
            }
        }

        // Check Anti-Diagonally
        for (int i = 0, j = board.getSize() - 1; i < board.getSize(); i++, j--) {
            if (board.getBoard()[i][j] == null || board.getBoard()[i][j] != playingPiece) {
                antiDiagonalMatch = false;
                break;
            }
        }

        return rowMatch || columnMatch || diagonalMatch || antiDiagonalMatch;

    }
    private void printBoard(Board board){
        Integer n=board.getSize();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                PlayingPiece playingPiece=board.getBoard()[i][j];
                if(playingPiece==null)
                    System.out.print("|" +" ");
                else
                System.out.print("|" +playingPiece);
            }
            System.out.println("|");
        }
    }
}
