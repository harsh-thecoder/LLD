package TicTacToe;

public class TicTacToeGame implements BoardGames{
    private Board board;
    private Player playerX;
    private Player playerO;
    private Player currentPlayer;
    private GameContext gameContext;

    public TicTacToeGame(PlayerStrategy playerXStrategy,PlayerStrategy playerOStrategy,int rows,int cols){
        board = new Board(rows, cols);
        playerX = new Player(playerXStrategy,Symbol.X);
        playerO = new Player(playerXStrategy,Symbol.O);
        currentPlayer = playerX;
        gameContext = new GameContext();
    }

    @Override 
    public void play(){
        do{
            board.printBoard();

            Position move = currentPlayer.makeMove(board);
            board.makeMove(move, currentPlayer.symbol);

            board.checkGameState(gameContext);
            switchPlayer();
        } while(!gameContext.isGameOver());

        announceResult();
    }

    public void switchPlayer(){
        currentPlayer = (currentPlayer == playerX) ? playerO : playerX;
    }

    public void announceResult(){
        GameState state = gameContext.currentState;

        if(state instanceof XWonState){
            System.out.println("Player X Wins");
        } else if(state instanceof OWonState){
            System.out.println("Player O Wins");
        } else{
            System.out.println("Game is Draw");
        }
    }
}
