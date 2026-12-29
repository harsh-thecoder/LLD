package SnakeAndFoodGame;

import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.AbstractMap.SimpleEntry;

public class Snake {
    private Deque <SimpleEntry<Integer,Integer>> snakeBody;
    private Map<SimpleEntry<Integer,Integer>,Boolean> snakePositionMap;

    public Snake() {
        this.snakeBody = new LinkedList<>();
        this.snakePositionMap = new HashMap<>();
        SimpleEntry <Integer,Integer> initialPosition = new SimpleEntry<>(0,0);
        this.snakeBody.offerFirst(initialPosition);
        this.snakePositionMap.put(initialPosition,true);
    }

    public Deque<SimpleEntry<Integer,Integer>> getSnakeBody(){
        return snakeBody;
    }

    public Map<SimpleEntry<Integer,Integer>,Boolean> getSnakePositionMap(){
        return snakePositionMap;
    }    

    // Methods for Movement of Snake
}
