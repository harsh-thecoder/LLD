package Chess;

public abstract class Piece {
    private boolean isWhitePiece;
    private boolean killed = false;
    private MovementStrategy movementStrategy;

    public Piece(boolean isWhitePiece,MovementStrategy movementStrategy){
        this.isWhitePiece = isWhitePiece;
        this.movementStrategy = movementStrategy;
    }

    // these getters can be avoided in interviews
    public boolean isWhite(){
        return isWhitePiece;
    }

    // these getters can be avoided in interviews
    public boolean isKilled(){
        return killed;
    }

    public void setKilled(boolean killed){
        this.killed = killed;
    }

    public boolean canMove(Board board,Cell startCell,Cell endCell){
        return movementStrategy.canMove(board, startCell, endCell));
    }
}
