package SnakeAndFoodGame;

import java.util.Scanner;

/*
   1. At first the starting entities should be there -> GameBoard, Snake, Food, SnakeGame
   2. Now, decide the designs and go with their Respective Implementations 
   3. First Implement StrategyDesignPattern -> MovementStrategy, Human, AI
   4. FactoryDesignPattern -> FoodItem, Bonus, Normal, FoodFactory
   5. SingletonDesignPattern -> GameBoard
   6. Then go on Implementing SnakeGame using all these logics
   7. Then finally Use snakeGame in the main function to demonstrate the Project
*/
public class SnakeGameMain {
    public static void main(String[] args) {
      int width = 20;
      int height = 15;
      int totalScore = 0;

      int[][] foodPositions = {
         {5,5},
         {10,8},
         {3,12},
         {8,17},
         {12,3}
      };

      SnakeGame snakeGame = new SnakeGame(new GameBoard(width,height), new Snake(), new Food(foodPositions), 
      new HumanMovementStrategy());
      System.out.println("=====SNAKE GAME=======");
      System.out.println("Don't hit the walls or bite yourself");
      System.out.println("Eat the Bonus and food and score well");
      System.out.println("=======================");

      Scanner scanner = new Scanner(System.in);
      boolean gameRunning = true;

      while(gameRunning){
         System.out.println("Enter your Move (W/A/S/D) or Q to quit");
         String input = scanner.nextLine().toUpperCase();

         if(input.equals("Q")){
            System.out.println("User has ended the Game with score : " + totalScore);
            gameRunning = false;
            break;
         }

         String direction = convertToOurInputFormat(input);

         if(direction.isEmpty()){
            System.out.println("!!! Please enter choices among (W/A/S/D) or Q to quit");
            continue;
         }

         int currentScore = snakeGame.move(direction);
         if(currentScore == -1){
            System.out.println("Game Over!! You have hit the wall or ate yourself");
            gameRunning = false;
            continue;
         }

         totalScore += currentScore;
      }
   }

      private static String convertToOurInputFormat(String input){
          switch (input) {
            case "W": return "U"; // Up
            case "S": return "D"; // Down
            case "A": return "L"; // Left
            case "D": return "R"; // Right
            default : return ""; // Invalid input
          }   
      }
}
