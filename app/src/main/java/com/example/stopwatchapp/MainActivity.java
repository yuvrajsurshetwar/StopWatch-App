package com.example.stopwatchapp;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView timeView;
    Button startBtn, stopBtn, resetBtn;

    Handler handler = new Handler();
    long startTime = 0L;
    long timeBuff = 0L;
    long updateTime = 0L;
    int seconds, minutes, milliseconds;

    boolean isRunning = false;

    Runnable runnable = new Runnable() {
        @Override
        public void run() {
            long millisecondTime = System.currentTimeMillis() - startTime;
            updateTime = timeBuff + millisecondTime;

            seconds = (int) (updateTime / 1000);
            minutes = seconds / 60;
            seconds = seconds % 60;
            milliseconds = (int) (updateTime % 1000);

            timeView.setText(String.format("%02d:%02d:%03d", minutes, seconds, milliseconds));

            handler.postDelayed(this, 0);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        timeView = findViewById(R.id.timeView);
        startBtn = findViewById(R.id.startBtn);
        stopBtn = findViewById(R.id.stopBtn);
        resetBtn = findViewById(R.id.resetBtn);

        startBtn.setOnClickListener(v -> {
            if (!isRunning) {
                startTime = System.currentTimeMillis();
                handler.postDelayed(runnable, 0);
                isRunning = true;
            }
        });

        stopBtn.setOnClickListener(v -> {
            if (isRunning) {
                timeBuff += System.currentTimeMillis() - startTime;
                handler.removeCallbacks(runnable);
                isRunning = false;
            }
        });

        resetBtn.setOnClickListener(v -> {
            startTime = 0L;
            timeBuff = 0L;
            updateTime = 0L;
            isRunning = false;
            handler.removeCallbacks(runnable);
            timeView.setText("00:00:00");
        });
    }
}
