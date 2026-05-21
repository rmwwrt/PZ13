package com.example.racegame;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PvPActivity extends AppCompatActivity {

    private ImageView player1Car;
    private ImageView player2Car;
    private Button btnPlayer1;
    private Button btnPlayer2;
    private TextView tvResult;

    private int player1Position = 0;
    private int player2Position = 0;
    private int finishPosition;
    private boolean isGameRunning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pvp);

        player1Car = findViewById(R.id.player1_car);
        player2Car = findViewById(R.id.player2_car);
        btnPlayer1 = findViewById(R.id.btn_player1);
        btnPlayer2 = findViewById(R.id.btn_player2);
        tvResult = findViewById(R.id.tv_result);

        tvResult.setVisibility(View.INVISIBLE);

        finishPosition = getResources().getDisplayMetrics().widthPixels - 600;

        btnPlayer1.setOnClickListener(v -> {
            if (isGameRunning) {
                movePlayer1();
            }
        });

        btnPlayer2.setOnClickListener(v -> {
            if (isGameRunning) {
                movePlayer2();
            }
        });

        startGame();
    }

    private void startGame() {
        player1Position = 0;
        player2Position = 0;
        player1Car.setTranslationX(0);
        player2Car.setTranslationX(0);
        tvResult.setVisibility(View.INVISIBLE);
        btnPlayer1.setVisibility(View.VISIBLE);
        btnPlayer2.setVisibility(View.VISIBLE);
        btnPlayer1.setEnabled(true);
        btnPlayer2.setEnabled(true);
        btnPlayer1.setText("ТАП1");
        btnPlayer2.setText("ТАП2");
        isGameRunning = true;
    }

    private void movePlayer1() {
        player1Position += 45;
        player1Car.setTranslationX(player1Position);
        checkWin();
    }

    private void movePlayer2() {
        player2Position += 45;
        player2Car.setTranslationX(player2Position);
        checkWin();
    }

    private void checkWin() {
        if (player1Position >= finishPosition) {
            endGame("Игрок 1 победил!");
        } else if (player2Position >= finishPosition) {
            endGame("Игрок 2 победил!");
        }
    }

    private void endGame(String message) {
        isGameRunning = false;

        tvResult.setText(message);
        tvResult.setVisibility(View.VISIBLE);
        btnPlayer1.setVisibility(View.GONE);
        btnPlayer2.setVisibility(View.GONE);

        new Handler().postDelayed(this::finish, 2800);
    }
}