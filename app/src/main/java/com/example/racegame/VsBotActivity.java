package com.example.racegame;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class VsBotActivity extends AppCompatActivity {

    private ImageView playerCar;
    private ImageView botCar;
    private Button btnTap;
    private TextView tvResult;

    private int playerPosition = 0;
    private int botPosition = 0;
    private int finishPosition;
    private boolean isGameRunning = false;

    private Handler handler = new Handler();
    private Runnable botRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vs_bot);

        playerCar = findViewById(R.id.player_car);
        botCar = findViewById(R.id.bot_car);
        btnTap = findViewById(R.id.btn_tap);
        tvResult = findViewById(R.id.tv_result);

        tvResult.setVisibility(View.INVISIBLE);

        finishPosition = getResources().getDisplayMetrics().widthPixels - 600;

        btnTap.setOnClickListener(v -> {
            if (isGameRunning) {
                movePlayer();
            }
        });

        startGame();
    }

    private void startGame() {
        playerPosition = 0;
        botPosition = 0;
        playerCar.setTranslationX(0);
        botCar.setTranslationX(0);
        tvResult.setVisibility(View.INVISIBLE);
        btnTap.setVisibility(View.VISIBLE);
        btnTap.setEnabled(true);
        btnTap.setText("ТАП!");
        isGameRunning = true;

        botRunnable = new Runnable() {
            @Override
            public void run() {
                if (isGameRunning) {
                    moveBot();
                    handler.postDelayed(this, 150);
                }
            }
        };
        handler.postDelayed(botRunnable, 150);
    }

    private void movePlayer() {
        playerPosition += 45;
        playerCar.setTranslationX(playerPosition);
        checkWin();
    }

    private void moveBot() {
        botPosition += 45;
        botCar.setTranslationX(botPosition);
        checkWin();
    }

    private void checkWin() {
        if (playerPosition >= finishPosition) {
            endGame("Ты победил!");
        } else if (botPosition >= finishPosition) {
            endGame("Бот победил!");
        }
    }

    private void endGame(String message) {
        isGameRunning = false;
        handler.removeCallbacks(botRunnable);

        tvResult.setText(message);
        tvResult.setVisibility(View.VISIBLE);
        btnTap.setVisibility(View.GONE);

        new Handler().postDelayed(this::finish, 2800);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(botRunnable);
    }
}