package com.example.simplemazegame;

public class MazeData {

    public static final int LEFT = 1;
    public static final int RIGHT = 2;
    public static final int UP = 4;
    public static final int DOWN = 8;
    public static final int START = 16;

    public static final int[][] MAZE = {
            {10, 8, 10, 9},
            {30, 3, 0, 12},
            {12, 10, 9, 13},
            {6, 5, 6, 5}
    };

    public static int[] findStart() {
        for (int row = 0; row < MAZE.length; row++) {
            for (int col = 0; col < MAZE[row].length; col++) {

                if ((MAZE[row][col] & START) != 0) {
                    return new int[]{row, col};
                }
            }
        }

        return new int[]{0, 0};
    }
}