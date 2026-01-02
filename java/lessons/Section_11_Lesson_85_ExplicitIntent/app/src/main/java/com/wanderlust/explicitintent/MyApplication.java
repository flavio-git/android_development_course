package com.wanderlust.explicitintent;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class MyApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {
                Log.d("GlobalLog", activity.getLocalClassName() + " | " + activity.hashCode() + " --> Created");
            }

            @Override
            public void onActivityDestroyed(@NonNull Activity activity) {
                Log.d("GlobalLog", activity.getLocalClassName() + " | " + activity.hashCode() + " --> Destroyed");
            }

            @Override
            public void onActivityPaused(@NonNull Activity activity) {
                Log.d("GlobalLog", activity.getLocalClassName() + " | " + activity.hashCode() + " --> Paused");
            }

            @Override
            public void onActivityResumed(@NonNull Activity activity) {
                Log.d("GlobalLog", activity.getLocalClassName() + " | " + activity.hashCode() + " --> Resumed");
            }

            @Override
            public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {
                Log.d("GlobalLog", activity.getLocalClassName() + " | " + activity.hashCode() + " --> Instance State Saved");
            }

            @Override
            public void onActivityStarted(@NonNull Activity activity) {
                Log.d("GlobalLog", activity.getLocalClassName() + " | " + activity.hashCode() + " --> Started");
            }

            @Override
            public void onActivityStopped(@NonNull Activity activity) {
                Log.d("GlobalLog", activity.getLocalClassName() + " | " + activity.hashCode() + " --> Stopped");
            }
        });
    }
}
