package com.example.racegame;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnPvP = findViewById(R.id.btnPvP);
        Button btnVsBot = findViewById(R.id.btnVsBot);

        btnPvP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Переход к PvP гонке
                Intent intent = new Intent(MainActivity.this, PvPActivity.class);
                startActivity(intent);
            }
        });

        btnVsBot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Переход к игре с ботом
                Intent intent = new Intent(MainActivity.this, VsBotActivity.class);
                startActivity(intent);
            }
        });
    }
}