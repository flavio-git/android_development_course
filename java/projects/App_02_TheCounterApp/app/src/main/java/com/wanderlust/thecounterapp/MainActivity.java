package com.wanderlust.thecounterapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    int counter = 0;
    Button increaseNumberBtn, decreaseNumberBtn, resetNumberBtn;
    TextView counterEtx;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        increaseNumberBtn = findViewById(R.id.increaseNumberBtn);
        decreaseNumberBtn = findViewById(R.id.decreaseNumberBtn);
        resetNumberBtn = findViewById(R.id.resetNumberBtn);
        counterEtx = findViewById(R.id.counterEtx);

        setIncreaseNumberBtnOnClickListener();
        setDecreaseNumberBtnOnClickListener();
        setResetNumberBtnOnClickListener();
    }

    void setIncreaseNumberBtnOnClickListener() {
        increaseNumberBtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        counterEtx.setText(String.valueOf(++counter));
                    }
                }
        );
    }

    void setDecreaseNumberBtnOnClickListener() {
        decreaseNumberBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                counterEtx.setText(String.valueOf(--counter));
            }
        });
    }

    void setResetNumberBtnOnClickListener() {
        resetNumberBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                counter = 0;
                counterEtx.setText(String.valueOf(counter));
            }
        });
    }

}