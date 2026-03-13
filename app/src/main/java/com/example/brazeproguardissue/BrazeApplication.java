package com.example.brazeproguardissue;

import android.app.Application;

import com.braze.BrazeActivityLifecycleCallbackListener;

public class BrazeApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(new BrazeActivityLifecycleCallbackListener());
    }
}
