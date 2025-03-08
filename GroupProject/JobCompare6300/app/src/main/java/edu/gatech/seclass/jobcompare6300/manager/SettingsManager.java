package edu.gatech.seclass.jobcompare6300.manager;

import android.content.Context;

import java.util.concurrent.ExecutorService;

import edu.gatech.seclass.jobcompare6300.data.AppDatabase;
import edu.gatech.seclass.jobcompare6300.data.SettingsDao;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;

public class SettingsManager {
    private static SettingsManager instance;
    private final SettingsDao settingsDao;
    private final ExecutorService executor;

    public SettingsManager(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        this.settingsDao = db.settingsDao();
        this.executor = db.getDatabaseExecutor();
    }

    public static synchronized SettingsManager getInstance(Context context) {
        if (instance == null) {
            instance = new SettingsManager(context.getApplicationContext());
        }
        return instance;
    }
    // Testing setter to override the singleton instance
    public static void setInstanceForTesting(SettingsManager testInstance) {
        instance = testInstance;
    }

    public void insertSettings(ComparisonSettings settings) {
        executor.execute(() -> settingsDao.insertSettings(settings));
    }

    public void updateSettings(ComparisonSettings settings) {
        executor.execute(() -> settingsDao.updateSettings(settings));
    }

    public void getDefaultSettings(DataCallback<ComparisonSettings> callback) {
        executor.execute(() -> {
            try {
                ComparisonSettings settings = settingsDao.getDefaultSettings();
                callback.onDataLoaded(settings);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void updateDefaultSettings(ComparisonSettings settings) {
        executor.execute(() -> settingsDao.updateSettings(settings));
    }

    public interface DataCallback<T> {
        void onDataLoaded(T data) throws InterruptedException;
    }


}
