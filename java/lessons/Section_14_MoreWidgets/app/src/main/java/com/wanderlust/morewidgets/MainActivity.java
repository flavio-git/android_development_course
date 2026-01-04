package com.wanderlust.morewidgets;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    String[] courses = {"Programming with Java", "Git and Github", "Frontend with React"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // CheckBox
        CheckBox checkBox = findViewById(R.id.my_checkbox);

        checkBox.setOnCheckedChangeListener((view, isChecked) -> {
            if (isChecked) {
                Toast.makeText(this, "CheckBox is checked", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "CheckBox is unchecked", Toast.LENGTH_LONG).show();
            }
        });

        // RadioGroup and RadioButtons
        RadioGroup radioGroup = findViewById(R.id.radio_group);

        for (String course : courses) {
            RadioButton rb = new RadioButton(this);
            rb.setText(course);
            radioGroup.addView(rb);
        }

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton radioButton = findViewById(checkedId);

            Toast.makeText(this, "You selected " + radioButton.getText(), Toast.LENGTH_LONG).show();
        });

        // Spinner -- populando arquivo strings.xml
        Spinner spinner = findViewById(R.id.spinner);

        // Spinner -- utilizando adapters
        Spinner spinner2 = findViewById(R.id.spinner2);

        ArrayAdapter<String> myAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, courses);

        spinner2.setAdapter(myAdapter);

        // TimePicker
        TimePicker timePicker = findViewById(R.id.time_picker);
        timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() {
            @Override
            public void onTimeChanged(TimePicker view, int hourOfDay, int minute) {
                String time = "Time = " + hourOfDay + ":" + minute;
                Toast.makeText(MainActivity.this, time, Toast.LENGTH_LONG).show();
            }
        });

        // DatePicker
        DatePicker datePicker = findViewById(R.id.date_picker);
        datePicker.setOnDateChangedListener(new DatePicker.OnDateChangedListener() {
            @Override
            public void onDateChanged(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                String date = "Date = " + monthOfYear + "/" + dayOfMonth + "/" + year;
                Toast.makeText(MainActivity.this, date, 2000).show();
            }
        });

    }
}