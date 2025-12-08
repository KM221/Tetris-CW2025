package com.comp2042.logic.bricks;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ThreadLocalRandom;

public class RandomBrickGenerator implements BrickGenerator {

    //Removed 'brickList' which pre-instantiated all bricks.
    private final Deque<Brick> nextBricks = new ArrayDeque<>();

    public RandomBrickGenerator() {
        // Generate initial bricks using the new helper method
        generateNewBrick();
        generateNewBrick();
    }

    private void generateNewBrick() {
        //Use Factory to create a random brick on demand
        BrickFactory.BrickType[] types = BrickFactory.BrickType.values();
        BrickFactory.BrickType randomType = types[ThreadLocalRandom.current().nextInt(types.length)];

        nextBricks.add(BrickFactory.createBrick(randomType));
    }

    @Override
    public Brick getBrick() {
        if (nextBricks.size() <= 1) {
            generateNewBrick();
        }
        return nextBricks.poll();
    }

    @Override
    public Brick getNextBrick() {
        return nextBricks.peek();
    }
}
