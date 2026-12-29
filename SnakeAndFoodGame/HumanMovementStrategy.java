package SnakeAndFoodGame;

import java.util.AbstractMap.SimpleEntry;

public class HumanMovementStrategy implements MovementStrategy{
    @Override 
    public SimpleEntry <Integer,Integer> getNextPosition(SimpleEntry <Integer,Integer> currentHead,String direction){
        int row = currentHead.getKey();
        int column = currentHead.getValue();

        switch (direction.toLowerCase()) {
            case "up": return new SimpleEntry<>(row-1,column);
            case "down": return new SimpleEntry<>(row+1,column);
            case "left": return new SimpleEntry<>(row,column-1);
            case "right": return new SimpleEntry<>(row,column+1);    
            default: return currentHead;
        }

    }
}
