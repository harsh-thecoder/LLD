package SnakeAndFoodGame;

public class Food {
    public int[][] foodPositions;
    private int currentFoodIndex;

    public Food(int[][] foodPositions){
        this.foodPositions = foodPositions;
        this.currentFoodIndex = 0;
    }

    public int getFoodIndex(){
        return currentFoodIndex;
    }

    public int getFoodLength(){
        return foodPositions.length;
    }

    public void increaseIndex(){
        currentFoodIndex++;
}

    // Methods for Food Management
}
