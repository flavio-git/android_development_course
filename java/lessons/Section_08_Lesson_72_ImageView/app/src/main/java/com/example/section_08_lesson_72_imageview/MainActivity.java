package com.example.section_08_lesson_72_imageview;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button javaBtn = findViewById(R.id.javaBtn);
        Button kotlinBtn = findViewById(R.id.kotlinBtn);
        ImageView languageImg = findViewById(R.id.languageImg);

        javaBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                languageImg.setImageResource(R.drawable.java);
            }
        });

        kotlinBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                languageImg.setImageResource(R.drawable.kotlin);
            }
        });
    }

}