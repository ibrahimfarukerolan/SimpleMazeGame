package com.example.simplemazegame;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity {

    TextView roomText;
    Button leftButton, rightButton, upButton, downButton;

    int row;
    int col;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        roomText = findViewById(R.id.roomText);
        leftButton = findViewById(R.id.leftButton);
        rightButton = findViewById(R.id.rightButton);
        upButton = findViewById(R.id.upButton);
        downButton = findViewById(R.id.downButton);

        int[] start = MazeData.findStart();
        row = start[0];
        col = start[1];

        leftButton.setOnClickListener(v -> move(MazeData.LEFT));
        rightButton.setOnClickListener(v -> move(MazeData.RIGHT));
        upButton.setOnClickListener(v -> move(MazeData.UP));
        downButton.setOnClickListener(v -> move(MazeData.DOWN));

        updateScreen();
    }

    private void updateScreen() {
        int value = MazeData.MAZE[row][col];

        roomText.setText("Row: " + row +
                "\nColumn: " + col +
                "\nValue: " + value);

        updateButton(leftButton, canMove(MazeData.LEFT, row, col - 1));
        updateButton(rightButton, canMove(MazeData.RIGHT, row, col + 1));
        updateButton(upButton, canMove(MazeData.UP, row - 1, col));
        updateButton(downButton, canMove(MazeData.DOWN, row + 1, col));
    }

    private void updateButton(Button button, boolean available) {
        button.setEnabled(available);

        if (available) {
            button.setBackgroundColor(Color.GREEN);
        } else {
            button.setBackgroundColor(Color.GRAY);
        }
    }

    private boolean canMove(int direction, int newRow, int newCol) {
        int value = MazeData.MAZE[row][col];

        boolean hasDoor = (value & direction) != 0;

        boolean insideMaze =
                newRow >= 0 &&
                        newRow < MazeData.MAZE.length &&
                        newCol >= 0 &&
                        newCol < MazeData.MAZE[0].length;

        return hasDoor && insideMaze;
    }

    private void move(int direction) {
        int newRow = row;
        int newCol = col;

        if (direction == MazeData.LEFT) newCol--;
        if (direction == MazeData.RIGHT) newCol++;
        if (direction == MazeData.UP) newRow--;
        if (direction == MazeData.DOWN) newRow++;

        if (!canMove(direction, newRow, newCol)) {
            return;
        }

        row = newRow;
        col = newCol;

        if (MazeData.MAZE[row][col] == 0) {

            Intent intent =
                    new Intent(GameActivity.this,
                            ResultActivity.class);

            startActivity(intent);
            finish();
            return;
        }

        updateScreen();
    }
}