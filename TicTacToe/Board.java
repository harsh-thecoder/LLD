package TicTacToe;

public class Board {
    
    // To make it dynamic made it variable instead of hardcoding 3 and 3
    private final int rows;
    private final int columns;
    private Symbol[][] grid;

    public Board(int rows,int columns){
        this.rows = rows;
        this.columns = columns;
        grid = new Symbol[rows][columns];
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                grid[i][j] = Symbol.EMPTY;
            }
        }
    }

    public boolean isValidMove(Position position){
        return (position.row >= 0 && position.row < rows && position.col >= 0 && position.col < columns
            && grid[position.row][position.col] == Symbol.EMPTY);
    }

    public void makeMove(Position position, Symbol symbol){
        grid[position.row][position.col] = symbol;
    }

    public void checkGameState(GameContext context){
        for(int i=0;i<rows;i++){
            if(isWinningLine(grid[i])){
                context.next();
                return;
            }
        }

        for(int i=0;i<columns;i++){
            Symbol[] column = new Symbol[rows];
            for(int j=0;j<rows;j++){
                column[j] = grid[j][i];
            }

            if(isWinningLine(column)){
                context.next();
                return;
            }
        }

        Symbol[] diagnol1 = new Symbol[Math.min(rows,columns)];
        Symbol[] diagnol2 = new Symbol[Math.min(rows,columns)];

        for(int i=0;i<Math.min(rows,columns);i++){
            diagnol1[i] = grid[i][i];
            diagnol2[i] = grid[i][columns-i-1];
        }

        if((isWinningLine(diagnol1)) || (isWinningLine(diagnol2))){
            context.next();
            return;
        }

    }

    // Whether this line contains all the same value or not 
    private boolean isWinningLine(Symbol[] line){
        Symbol firstValueOfLine = line[0];
        if(firstValueOfLine == Symbol.EMPTY){
            return false;
        }

        for(Symbol currentLineValue : line){
            if(currentLineValue != firstValueOfLine){
                return  false;
            }
        }
        return true;
    }

    public void printBoard(){
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                System.out.printf("%s ",grid[i][j]);
            }
            System.out.printf("\n");
        }
    }

}
