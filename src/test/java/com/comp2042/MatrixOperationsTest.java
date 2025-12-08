package com.comp2042;

import com.comp2042.model.MatrixOperations;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

//Unit tests for MatrixOperations utility class.
class MatrixOperationsTest {

    @Test
    void testIntersect_NoCollision() {
        int[][] board = new int[10][10];
        int[][] brick = {
                {0, 1},
                {0, 1}
        };

        boolean result = MatrixOperations.intersect(board, brick, 0, 0);

        Assertions.assertFalse(result, "Should return false when there is no collision");
    }

    @Test
    void testIntersect_CollisionWithWall() {
        int[][] board = new int[10][10];
        int[][] brick = {
                {1, 1},
                {1, 1}
        };


        boolean result = MatrixOperations.intersect(board, brick, -1, 0);
        Assertions.assertTrue(result, "Should return true when colliding with wall/out of bounds");
    }

    @Test
    void testIntersect_CollisionWithExistingBlock() {
        int[][] board = new int[10][10];
        board[5][5] = 1; // Simulate an existing block on the board

        int[][] brick = {
                {0, 0, 0},
                {0, 1, 0}, // The center contains a block part
                {0, 0, 0}
        };

        boolean result = MatrixOperations.intersect(board, brick, 4, 4);

        Assertions.assertTrue(result, "Should detect collision with existing blocks");
    }
}