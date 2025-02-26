package edu.gatech.seclass.jobcompare6300.data;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import android.content.Context;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.gatech.seclass.jobcompare6300.data.JobDao;
import edu.gatech.seclass.jobcompare6300.data.SettingsDao;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.model.JobOffer;

@Database(entities = {Job.class, JobOffer.class, ComparisonSettings.class}, version = 3, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase instance;
    private static final int THREAD_COUNT = 4;
    private static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(THREAD_COUNT);

    public abstract JobDao jobDao();

    public abstract SettingsDao settingsDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "job_compare_db")
                    .addCallback(new Callback() {
                        @Override
                        public void onCreate(@NonNull SupportSQLiteDatabase db) {
                            super.onCreate(db);
                            databaseWriteExecutor.execute(() -> {
                                insertDefaultSettings(getInstance(context).settingsDao());
                            });
                        }
                    })
                    .fallbackToDestructiveMigration() // TODO: Remove this line before production, it will delete all data
                    .build();
        }
        return instance;
    }

    public ExecutorService getDatabaseExecutor() {
        return databaseWriteExecutor;
    }

    private static void insertDefaultSettings(SettingsDao settingsDao) {
        if (settingsDao.getDefaultSettings() == null) {
            ComparisonSettings defaultSettings = new ComparisonSettings();
            defaultSettings.setRemarkName("Default Settings");
            defaultSettings.setSalaryWeight(5);
            defaultSettings.setBonusWeight(3);
            defaultSettings.setTuitionWeight(2);
            defaultSettings.setHealthInsuranceWeight(4);
            defaultSettings.setDiscountWeight(1);
            defaultSettings.setAdoptionWeight(2);
            settingsDao.insertSettings(defaultSettings);
        }
    }
}
