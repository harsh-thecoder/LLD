package SnakeAndFoodGame;

public class BonusFoodItem extends FoodItem{
    public BonusFoodItem(int row,int column){
        super(row,column);
        this.points = 3;
    }
}
