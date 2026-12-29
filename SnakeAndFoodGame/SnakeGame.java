package SnakeAndFoodGame;

import java.util.AbstractMap.SimpleEntry;

public class SnakeGame {
    private GameBoard gameBoard;
    private Snake snake;
    private Food food;
    private int playerScore;
    private MovementStrategy movementStrategy;

    // Game Initialization and Movement Logic
    public SnakeGame(GameBoard gameBoard,Snake snake,Food food,MovementStrategy movementStrategy){
        this.gameBoard = gameBoard;
        this.snake = snake;
        this.food = food;
        this.movementStrategy = movementStrategy;
        this.playerScore = 0;
    }

    // It returns the new score or -1 if the Game is over
    public int move(String direction){
        // Get the currentHead
        SimpleEntry <Integer,Integer> currentHead = this.snake.getSnakeBody().peekFirst();

        // Get the next Position using strategy
        SimpleEntry <Integer,Integer> newHead = this.movementStrategy.getNextPosition(currentHead,direction);
        int newHeadRow = newHead.getKey();
        int newHeadColumn = newHead.getValue();

        // Checking the boundaryConditions 
        boolean crossesBoundary = (newHeadRow < 0 || newHeadRow >= this.gameBoard.getHeight() || newHeadColumn < 0 
        || newHeadColumn >= this.gameBoard.getWidth());

        // Get the currentTail
        SimpleEntry <Integer,Integer> currentTail = this.snake.getSnakeBody().peekLast();

        // Check if snake bites itself or not, It excludes the current tail as that will be empty after this move
        boolean bitesItself = this.snake.getSnakePositionMap().containsKey(newHead) 
        && !(newHead.getKey() == currentTail.getKey() && newHead.getValue() == currentTail.getValue());

        if(crossesBoundary || bitesItself){
            return -1;
        }

        boolean ateFood = ((this.food.getFoodIndex() < this.food.getFoodLength()) && 
                           (this.food.foodPositions[this.food.getFoodIndex()][0] == newHeadRow) &&
                           (this.food.foodPositions[this.food.getFoodIndex()][1] == newHeadColumn));

        if(ateFood){
            this.food.increaseIndex();
        } else{
            this.snake.getSnakeBody().pollLast(); // Remove from snake body (Deque)
            this.snake.getSnakePositionMap().remove(currentTail); // Remove from the map as well
        }

        this.snake.getSnakeBody().addFirst(newHead);
        this.snake.getSnakeBody().addFirst(newHead);

        int score = this.snake.getSnakeBody().size() - 1;
        return score;
    }


}
