package com.comp2042.model;

public final class ViewData {

    private final int[][] brickData;
    private final int xPosition;
    private final int yPosition;
    // Y-coordinate of the ghost piece
    private final int ghostYPosition;
    private final int[][] nextBrickData;

    //Constructor now includes ghostYPosition parameter
    public ViewData(int[][] brickData, int xPosition, int yPosition, int ghostYPosition, int[][] nextBrickData) {
        this.brickData = brickData;
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.ghostYPosition = ghostYPosition;
        this.nextBrickData = nextBrickData;
    }

    public int[][] getBrickData() {
        return MatrixOperations.copy(brickData);
    }

    public int getxPosition() {
        return xPosition;
    }

    public int getyPosition() {
        return yPosition;
    }

    public int getGhostYPosition() {return ghostYPosition;}

    public int[][] getNextBrickData() {
        return MatrixOperations.copy(nextBrickData);
    }
}
