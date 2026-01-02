package com.wanderlust.luckynumberapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button generateNumberBtn;
    EditText userNameEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Getting xml references
        generateNumberBtn = findViewById(R.id.btn_generate_number);
        userNameEdit = findViewById(R.id.edit_user_name);

        // Setting button onclick behavior
        setGenerateNumberBtnOnClick();
    }

    private void setGenerateNumberBtnOnClick() {
        generateNumberBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goToSecondActivity();
            }
        });
    }

    private void goToSecondActivity() {
        String userName = userNameEdit.getText().toString();

        if (userName.isEmpty()) {
            Toast.makeText(MainActivity.this, "Please type your name!", Toast.LENGTH_LONG).show();
        } else {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("luckyNumber", generateRandomNumber());
            intent.putExtra("userName", userName);
            startActivity(intent);
        }
    }

    private int generateRandomNumber() {
        return new Random().nextInt(101);
    }
}