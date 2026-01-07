package com.wanderlust.volumecalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CalculatorActivity extends AppCompatActivity {

    TextView txtShapeName, result;
    EditText length, area, height, radius;
    Button calculateBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        Intent intent = getIntent();
        String shapeName = intent.getStringExtra("shapeName");

        txtShapeName = findViewById(R.id.txt_shape_name);
        result = findViewById(R.id.txt_result);
        length = findViewById(R.id.ed_length);
        area = findViewById(R.id.ed_area);
        height = findViewById(R.id.ed_height);
        radius = findViewById(R.id.ed_radius);
        calculateBtn = findViewById(R.id.btn_calculate);

        if (shapeName.equals("Cube")) {
            txtShapeName.setText("Calculating Cube Volume");
            length.setVisibility(EditText.VISIBLE);
            calculateBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    double lengthValue = Double.parseDouble(String.valueOf(length.getText()));
                    double calculateResult = volumeCube(lengthValue);
                    String textResult = "V = " + lengthValue + "³ = " + calculateResult;
                    result.setText(textResult);
                }
            });
        } else if (shapeName.equals("Prism")) {
            txtShapeName.setText("Calculating Prism Volume");
            area.setVisibility(EditText.VISIBLE);
            height.setVisibility(EditText.VISIBLE);
            calculateBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    double areaValue = Double.parseDouble(String.valueOf(area.getText()));
                    double heightValue = Double.parseDouble(String.valueOf(height.getText()));
                    double calculateResult = volumePrism(areaValue, heightValue);
                    String textResult = "V = B x h = " + areaValue + " x " + heightValue + " = " + calculateResult;
                    result.setText(textResult);
                }
            });
        } else if (shapeName.equals("Cylinder")) {
            txtShapeName.setText("Calculating Cylinder Volume");
            radius.setVisibility(EditText.VISIBLE);
            height.setVisibility(EditText.VISIBLE);
            calculateBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    double radiusValue = Double.parseDouble(String.valueOf(radius.getText()));
                    double heightValue = Double.parseDouble(String.valueOf(height.getText()));
                    double calculateResult = volumeCylinder(radiusValue, heightValue);
                    String textResult = "V = pi x r² x h = " + calculateResult;
                    result.setText(textResult);
                }
            });
        } else if (shapeName.equals("Sphere")) {
            txtShapeName.setText("Calculating Sphere Volume");
            radius.setVisibility(EditText.VISIBLE);
            calculateBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    double radiusValue = Double.parseDouble(String.valueOf(radius.getText()));
                    double calculateResult = volumeSphere(radiusValue);
                    String textResult = "V = 4/3 x pi x r³ = " + calculateResult;
                    result.setText(textResult);
                }
            });
        }

    }

    public static double volumeCube(double length) {
        return Math.pow(length, 3);
    }

    public static double volumePrism(double area, double height) {
        return area * height;
    }

    public static double volumeCylinder(double radius, double height) {
        return Math.PI * Math.pow(radius, 2) * height;
    }

    public static double volumeSphere(double radius) {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }
}