package com.wanderlust.frenchteacherapp;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    Button blackBtn, greenBtn, purpleBtn, redBtn, yellowBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        blackBtn = findViewById(R.id.btn_black);
        greenBtn = findViewById(R.id.btn_green);
        purpleBtn = findViewById(R.id.btn_purple);
        redBtn = findViewById(R.id.btn_red);
        yellowBtn = findViewById(R.id.btn_yellow);

        blackBtn.setOnClickListener(this);
        greenBtn.setOnClickListener(this);
        purpleBtn.setOnClickListener(this);
        redBtn.setOnClickListener(this);
        yellowBtn.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        int clickedBtnId = v.getId();

        if (clickedBtnId == R.id.btn_black) {
            playSound(R.raw.black);
        } else if (clickedBtnId == R.id.btn_green) {
            playSound(R.raw.green);
        } else if (clickedBtnId == R.id.btn_purple) {
            playSound(R.raw.purple);
        } else if (clickedBtnId == R.id.btn_red) {
            playSound(R.raw.red);
        } else if (clickedBtnId == R.id.btn_yellow) {
            playSound(R.raw.yellow);
        }
    }

    private void playSound(int id) {
        MediaPlayer mp = MediaPlayer.create(getApplicationContext(), id);
        mp.start();
    }
}