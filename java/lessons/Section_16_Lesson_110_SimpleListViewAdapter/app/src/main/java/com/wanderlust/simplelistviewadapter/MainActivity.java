package com.wanderlust.simplelistviewadapter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1 - AdapterView: ListView
        ListView listView = findViewById(R.id.list_view);

        // 2 - Data Source: String Array
        String[] games = {"Scarlet Nexus", "God Eater 3", "Code Vein", "Tales of Arise"};

        // Adapter: Acts as a bridge between the 'Data Source' and the 'AdapterView'
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                games
        );

        // Link ListView with the Adapter
        listView.setAdapter(adapter);
    }
}