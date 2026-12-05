package TicTacToe;

public class Main {
    public static void main(String[] args) {
        PlayerStrategy playerXStrategy = new HumanPlayerStrategy("Player X");
        PlayerStrategy playerOStrategy = new HumanPlayerStrategy("Player O");
        TicTacToeGame ticTacToeGame = new TicTacToeGame(playerXStrategy, playerOStrategy, 3, 3);
        ticTacToeGame.play();
    }
}
