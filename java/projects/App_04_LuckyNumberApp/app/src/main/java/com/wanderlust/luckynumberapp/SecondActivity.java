package com.wanderlust.luckynumberapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    Button shareLuckyNumberBtn;
    TextView luckyNumberMessageTxt, luckyNumberTxt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        Intent intent = getIntent();
        int luckyNumber = intent.getIntExtra("luckyNumber", 0);
        String userName = intent.getStringExtra("userName");

        // Getting xml references
        shareLuckyNumberBtn = findViewById(R.id.btn_share_lucky_number);
        luckyNumberMessageTxt = findViewById(R.id.txt_lucky_number_message);
        luckyNumberTxt = findViewById(R.id.txt_lucky_number);

        luckyNumberMessageTxt.setText(userName + " Lucky Number:");
        luckyNumberTxt.setText(String.valueOf(luckyNumber));

        // Setting buttons onclick methods
        setShareLuckyNumberBtnOnClick(userName, luckyNumber);
    }

    private void setShareLuckyNumberBtnOnClick(String userName, int luckyNumber) {
        shareLuckyNumberBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("text/plain");

                intent.putExtra(Intent.EXTRA_SUBJECT,  userName + " got lucky today!");
                intent.putExtra(Intent.EXTRA_TEXT, userName + " lucky number is " + luckyNumber);

                startActivity(Intent.createChooser(intent, "Choose a Platform"));
            }
        });
    }
}