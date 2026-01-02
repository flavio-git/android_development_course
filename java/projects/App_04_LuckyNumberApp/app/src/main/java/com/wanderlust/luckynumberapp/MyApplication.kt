package com.wanderlust.luckynumberapp

import android.app.Activity
import android.app.Application
import android.os.Bundle
import android.util.Log

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        registerActivityLifecycleCallbacks(object : ActivityLifecycleCallbacks {
            override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
                Log.d(
                    "GlobalLog",
                    "${activity.localClassName} | ${activity.hashCode()} --> Created"
                )
            }

            override fun onActivityStarted(activity: Activity) {
                Log.d(
                    "GlobalLog",
                    "${activity.localClassName} | ${activity.hashCode()} --> Started"
                )
            }

            override fun onActivityResumed(activity: Activity) {
                Log.d(
                    "GlobalLog",
                    "${activity.localClassName} | ${activity.hashCode()} --> Resumed"
                )
            }

            override fun onActivityPaused(activity: Activity) {
                Log.d("GlobalLog", "${activity.localClassName} | ${activity.hashCode()} --> Paused")
            }

            override fun onActivityStopped(activity: Activity) {
                Log.d(
                    "GlobalLog",
                    "${activity.localClassName} | ${activity.hashCode()} --> Stopped"
                )
            }

            override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {
                Log.d(
                    "GlobalLog",
                    "${activity.localClassName} | ${activity.hashCode()} --> Instance State Saved"
                )
            }

            override fun onActivityDestroyed(activity: Activity) {
                Log.d(
                    "GlobalLog",
                    "${activity.localClassName} | ${activity.hashCode()} --> Destroyed"
                )
            }
        })
    }
}