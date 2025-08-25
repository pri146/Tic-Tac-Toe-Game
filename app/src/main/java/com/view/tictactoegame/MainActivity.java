package com.view.tictactoegame;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private Button[] buttons = new Button[9];
    private boolean playerXTurn = true;
    private int roundCount = 0;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        status = findViewById(R.id.status);

        for (int i = 0; i < 9; i++) {
            String buttonID = "btn" + i;
            int resID = getResources().getIdentifier(buttonID, "id", getPackageName());
            buttons[i] = findViewById(resID);
            final int index = i;
            buttons[i].setOnClickListener(v -> onButtonClick(index));
        }

        Button resetBtn = findViewById(R.id.resetBtn);
        resetBtn.setOnClickListener(v -> resetGame());
    }

    private void onButtonClick(int index) {
        if (!buttons[index].getText().toString().equals("")) {
            return; // already clicked
        }

        if (playerXTurn) {
            buttons[index].setText("X");
            status.setText("Player O's Turn");
        } else {
            buttons[index].setText("O");
            status.setText("Player X's Turn");
        }

        roundCount++;

        if (checkForWin()) {
            if (playerXTurn) {
                playerWins("Player X Wins!");
            } else {
                playerWins("Player O Wins!");
            }
        } else if (roundCount == 9) {
            playerWins("It's a Draw!");
        } else {
            playerXTurn = !playerXTurn;
        }
    }

    private boolean checkForWin() {
        String[][] field = new String[3][3];
        for (int i = 0; i < 9; i++) {
            field[i / 3][i % 3] = buttons[i].getText().toString();
        }

        // Check rows & columns
        for (int i = 0; i < 3; i++) {
            if (field[i][0].equals(field[i][1]) && field[i][0].equals(field[i][2]) && !field[i][0].equals("")) {
                return true;
            }
            if (field[0][i].equals(field[1][i]) && field[0][i].equals(field[2][i]) && !field[0][i].equals("")) {
                return true;
            }
        }

        // Check diagonals
        if (field[0][0].equals(field[1][1]) && field[0][0].equals(field[2][2]) && !field[0][0].equals("")) {
            return true;
        }
        if (field[0][2].equals(field[1][1]) && field[0][2].equals(field[2][0]) && !field[0][2].equals("")) {
            return true;
        }

        return false;
    }

    private void playerWins(String message) {
        status.setText(message);
        disableButtons();
    }

    private void disableButtons() {
        for (Button button : buttons) {
            button.setEnabled(false);
        }
    }

    private void resetGame() {
        for (int i = 0; i < 9; i++) {
            buttons[i].setText("");
            buttons[i].setEnabled(true);
        }
        roundCount = 0;
        playerXTurn = true;
        status.setText("Player X's Turn");
    }
}
