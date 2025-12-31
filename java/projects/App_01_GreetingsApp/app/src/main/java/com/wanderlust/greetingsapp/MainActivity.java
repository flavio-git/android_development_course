package com.wanderlust.greetingsapp;

import android.os.Bundle;
import android.text.Layout;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText userName = findViewById(R.id.userName);
        Button generateMessageBtn = findViewById(R.id.generateMessageBtn);
        ConstraintLayout layout = findViewById(R.id.main);

        generateMessageBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = userName.getText().toString();
                if (name.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please type your name!", Toast.LENGTH_LONG).show();
                } else {
                    Snackbar.make(layout, "Welcome " + name + " to our App", Snackbar.LENGTH_LONG).show();
                }
            }
        });

    }
}