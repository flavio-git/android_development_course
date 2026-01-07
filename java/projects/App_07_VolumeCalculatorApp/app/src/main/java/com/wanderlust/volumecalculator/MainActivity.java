package com.wanderlust.volumecalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    GridView gridView;
    ShapeAdapter shapeAdapter;
    List<Shape> shapeList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        shapeList = new ArrayList<>();

        Shape cube = new Shape("Cube", R.drawable.cube);
        Shape sphere = new Shape("Sphere", R.drawable.sphere);
        Shape prism = new Shape("Prism", R.drawable.prism);
        Shape cylinder = new Shape("Cylinder", R.drawable.cylinder);

        shapeList.add(cube);
        shapeList.add(sphere);
        shapeList.add(prism);
        shapeList.add(cylinder);

        gridView = findViewById(R.id.grid);

        shapeAdapter = new ShapeAdapter(this, shapeList);

        gridView.setAdapter(shapeAdapter);

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                TextView textView = view.findViewById(R.id.textView);

                String shapeName = textView.getText().toString();

                Intent intent = new Intent(getApplicationContext(), CalculatorActivity.class);
                intent.putExtra("shapeName", shapeName);

                startActivity(intent);
            }
        });

    }
}