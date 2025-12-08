package com.comp2042.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public final class Score {

    private final IntegerProperty score = new SimpleIntegerProperty(0);
    //Added: Level property, starting from level 1
    private final IntegerProperty level = new SimpleIntegerProperty(1);
    //Added: Tracks the total number of cleared lines
    private int linesClearedTotal = 0;

    public IntegerProperty scoreProperty() {
        return score;
    }

    //Added: Returns the level property for UI binding
    public IntegerProperty levelProperty() {return level;}

    public void add(int i){
        score.setValue(score.getValue() + i);
    }

    //Added: Increase cleared lines and return whether the player leveled up
    public boolean addLines(int count) {
        linesClearedTotal += count;
        int currentLevel = level.getValue();
        int newLevel = 1 + (linesClearedTotal / 10);
        if (newLevel > currentLevel) {
            level.setValue(newLevel);
            return true;
        }
        return false;
    }

    public void reset() {
        score.setValue(0);
    }
}
