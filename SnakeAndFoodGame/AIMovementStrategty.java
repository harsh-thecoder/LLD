package SnakeAndFoodGame;

import java.util.AbstractMap.SimpleEntry;

public class AIMovementStrategty implements MovementStrategy{
    @Override 
    public SimpleEntry <Integer,Integer> getNextPosition(SimpleEntry <Integer,Integer> currentHead,String direction){
        /*
            AI Implementation can be here
            It can be simple path finding algorithm which can get the food keeping obstacles into the mind
            It can be simple algorithm which just avoid obstacles
        */

         return currentHead;   
    }
}
