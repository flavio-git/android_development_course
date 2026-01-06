package com.wanderlust.customadapter;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.wanderlust.customadapter.model.Game;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    List<Game> gameList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Datasource
        Game g1 = new Game("Scarlet Nexus", "Bandai Namco", R.drawable.scarlet_nexus);
        Game g2 = new Game("God Eater 3", "Bandai Namco", R.drawable.god_eater);
        Game g3 = new Game("Tales of Arise", "Bandai Namco", R.drawable.tales_of_arise);

        gameList = new ArrayList<>();
        gameList.add(g1);
        gameList.add(g2);
        gameList.add(g3);

        // ListView
        ListView listView = findViewById(R.id.list_view);

        // Adapter
        GameAdapter gameAdapter = new GameAdapter(this, gameList);

        // Link ListView with Adapter
        listView.setAdapter(gameAdapter);

    }
}