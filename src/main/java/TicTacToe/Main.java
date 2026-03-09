package TicTacToe;

public class Main {

    public static void main(String args[]) {
        TicTacToe game = new TicTacToe(3);
        game.intializeGame();
        System.out.println("game winner is: " + game.StartGame());
    }
}
