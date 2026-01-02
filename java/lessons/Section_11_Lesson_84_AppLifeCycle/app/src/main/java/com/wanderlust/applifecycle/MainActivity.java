package com.wanderlust.applifecycle;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private final String TAG = "Activity Main";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Initialize UI elements and variables here
        Log.i(TAG, "onCreate");
    }

    @Override
    protected void onStart() {
        super.onStart();
        // Start animations or UI-related tasks
        Log.i(TAG, "onStart --> Activity visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Start sensors, location updates, etc...
        Log.i(TAG, "onResume --> Activity running in foreground");
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Release resources, pause ongoing operations, etc..
        Log.i(TAG, "onPause --> Activity partially obscured");
    }

    @Override
    protected void onStop() {
        super.onStop();
        // Release resources, save data, etc...
        Log.i(TAG, "onStop --> Activity not visible");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        // Perform any necessary restart tasks
        Log.i(TAG, "onRestart --> Activity restarted");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Clean up resources, finalize tasks, etc...
        Log.i(TAG, "onDestroy --> Activity destroyed");
    }
}