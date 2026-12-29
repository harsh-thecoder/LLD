package SnakeAndFoodGame;

public class GameBoard {
    private static GameBoard instanceGameBoard;
    private int width;
    private int height;

    /*
        This should not be static if Singleton Implementation is there
    */
    public GameBoard(int width,int height){
        this.height = height;
        this.width = width;
    }

    public static GameBoard getInstance(int width,int height){
        if(instanceGameBoard == null){
            synchronized (GameBoard.class) {
                if(instanceGameBoard == null){
                    instanceGameBoard = new GameBoard(width, height);
                }
            }
        }

        return instanceGameBoard;
    }

    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }
}
