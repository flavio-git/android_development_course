package com.wanderlust.unitconverterapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button converterBtn;
    TextView convertedNumberTxt;
    EditText inputUserEdt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        converterBtn = findViewById(R.id.converterBtn);
        convertedNumberTxt = findViewById(R.id.convertedNumberTxt);
        inputUserEdt = findViewById(R.id.inputUserEdt);

        converterBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    float pounds = kilosToPoundsConverter(Float.parseFloat(inputUserEdt.getText().toString()));
                    convertedNumberTxt.setText(String.valueOf(pounds));
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Something went wrong", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    float kilosToPoundsConverter(float kilos) {
        return kilos * 2.205f;
    }
}