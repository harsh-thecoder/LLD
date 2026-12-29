package Chess;

public class Board {
    private static Board instance;
    private Cell[][] board; // A 2D array of type cell with the name board

    private Board(int rows){
        initializeBoard(rows);
    }

    // Method to get the single instance of Board
    public static Board getInstance(int rows){
        if(instance == null){
            instance = new Board(rows);
        }
        return instance;
    }

    private void initializeBoard(int rows){
        board = new Cell[rows][rows];

        // White Piece setup using PieceFactory
        setPieceRow(0,true);
        setPawnRow(1,rows,true);

        // Black Piece setup using PieceFactory
        setPieceRow(rows-1,true);
        setPawnRow(rows-2,rows,true);

        for(int row=2;row<rows-2;row++){
            for(int col=0;col<rows;col++){
                board[row][col] = new Cell(row, col, null);
            }
        }
    }

    private void setPieceRow(int row,boolean isWhite){
        board[row][0] = new Cell(row, 0, PieceFactory.createPiece("rook", isWhite));
        board[row][1] = new Cell(row, 1, PieceFactory.createPiece("knight", isWhite));
        board[row][2] = new Cell(row, 2, PieceFactory.createPiece("bishop", isWhite));
        board[row][3] = new Cell(row, 3, PieceFactory.createPiece("queen", isWhite));
        board[row][4] = new Cell(row, 4, PieceFactory.createPiece("king", isWhite));
        board[row][5] = new Cell(row, 5, PieceFactory.createPiece("bishop", isWhite));
        board[row][6] = new Cell(row, 6, PieceFactory.createPiece("knight", isWhite));
        board[row][7] = new Cell(row, 7, PieceFactory.createPiece("rook", isWhite));
    }

    private void setPawnRow(int row,int rows,boolean isWhite){
        for(int col=0;col<rows;col++){
            board[row][col] = new Cell(row, col, PieceFactory.createPiece("pawn", isWhite));
        }
    }


}
