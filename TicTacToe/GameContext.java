package TicTacToe;

public class GameContext {
    GameState currentState;

    public GameContext(){
        currentState = new XTurnState();
    }
    
    public void setState(GameState currentState){
        this.currentState = currentState;
    }

    public void next(){
        currentState.next(this);
    }

    public boolean isGameOver(){
        return currentState.isGameOver();
    }

}
