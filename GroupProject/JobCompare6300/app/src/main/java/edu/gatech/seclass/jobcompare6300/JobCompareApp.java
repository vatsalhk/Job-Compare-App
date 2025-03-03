package edu.gatech.seclass.jobcompare6300;

import android.app.Application;
import android.content.Context;

import edu.gatech.seclass.jobcompare6300.data.AppDatabase;
import edu.gatech.seclass.jobcompare6300.manager.ComparisonManager;

public class JobCompareApp extends Application {
    private static JobCompareApp instance;
    private AppDatabase database;
    private ComparisonManager comparisonManager;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;

        database = AppDatabase.getInstance(this);

        comparisonManager = ComparisonManager.getInstance(this);

        preLoadDatabase();
    }

    /**
     * preload database, so that the first time the app is launched, it will not be slow
     */
    private void preLoadDatabase() {
        new Thread(() -> {
            database.jobDao().getAllJobs();
            database.settingsDao().getDefaultSettings();
        }).start();
    }

    /**
     * fetch Application Context
     */
    public static Context getAppContext() {
        return instance.getApplicationContext();
    }

    /**
     * fetch ComparisonManager
     */
    public static ComparisonManager getComparisonManager() {
        return instance.comparisonManager;
    }

    /**
     * fetch AppDatabase
     */
    public static AppDatabase getDatabase() {
        return instance.database;
    }
}
