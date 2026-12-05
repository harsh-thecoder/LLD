package TicTacToe;

public class Player {

    PlayerStrategy playerStrategy;
    Symbol symbol;

    public Player(PlayerStrategy playerStrategy,Symbol symbol){
        this.playerStrategy = playerStrategy;
        this.symbol = symbol;
    }

    public Position makeMove(Board board){
       return playerStrategy.makeMove(board);
    }
}
