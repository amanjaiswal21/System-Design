package TicTacToe;

import TicTacToe.model.Player;

public class PlayGame {
    public static void main(String[] args) {
        TicTacToe ticTacToe=new TicTacToe();
        System.out.println("Let's start the game");
        ticTacToe.initialize();
        Player p1= ticTacToe.startGame();
        System.out.println(p1.getPlayerName()+ " "+ "is the winner");
    }
}