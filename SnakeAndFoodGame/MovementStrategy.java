package SnakeAndFoodGame;

import java.util.AbstractMap.SimpleEntry;

/*
    Instead of SimpleEntry/Pair we can use Java POJO viz. Cell that is a better Practice
    As it is more DSA centic PS so we went with Data Structure Directly
*/
public interface MovementStrategy {
    SimpleEntry <Integer,Integer> getNextPosition(SimpleEntry <Integer,Integer> currentHead,String direction);
}
