package com.comp2042.logic.bricks;

//Applied Factory Pattern to decouple brick creation from logic.
public class BrickFactory {

    public enum BrickType {
        I, J, L, O, S, T, Z
    }

    public static Brick createBrick(BrickType type) {
        return switch (type) {
            case I -> new IBrick();
            case J -> new JBrick();
            case L -> new LBrick();
            case O -> new OBrick();
            case S -> new SBrick();
            case T -> new TBrick();
            case Z -> new ZBrick();
        };
    }
}