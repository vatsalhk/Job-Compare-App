package edu.gatech.seclass.jobcompare6300.data;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import android.content.Context;
import android.util.Log;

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
        Log.d("AppDatabase", "getInstance: " + context.getApplicationContext().getDatabasePath("job_compare_db").getAbsolutePath());
        if (instance == null) {
            Log.d("AppDatabase", "Creating new database instance");
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "job_compare_db")
                    .addCallback(new Callback() {
                        @Override
                        public void onCreate(@NonNull SupportSQLiteDatabase db) {
                            super.onCreate(db);
                            databaseWriteExecutor.execute(() -> {
                                Log.d("AppDatabase", "Inserting default settings and basic jobs");
                                insertDefaultSettings(getInstance(context).settingsDao());
                                //insertBasicJobs(getInstance(context).jobDao());
                            });
                        }
                    })
                    .fallbackToDestructiveMigration() // TODO: Remove this line before production, it will delete all data
                    .build();
        }

        Log.d("AppDatabase", "Initializing database with default settings and basic jobs if db is empty");
        databaseWriteExecutor.execute(() -> {
            insertDefaultSettings(instance.settingsDao());
            //insertBasicJobs(instance.jobDao());
        });

        return instance;
    }

    public ExecutorService getDatabaseExecutor() {
        return databaseWriteExecutor;
    }

    public static void setInstanceForTesting(AppDatabase testInstance) {
        instance = testInstance;
    }

    @VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
    static void insertDefaultSettings(SettingsDao settingsDao) {
        if (settingsDao.getDefaultSettings() == null) {
            ComparisonSettings defaultSettings = new ComparisonSettings();
            defaultSettings.setRemarkName("Default Settings");
            defaultSettings.setSalaryWeight(1);
            defaultSettings.setBonusWeight(1);
            defaultSettings.setTuitionWeight(1);
            defaultSettings.setHealthInsuranceWeight(1);
            defaultSettings.setDiscountWeight(1);
            defaultSettings.setAdoptionWeight(1);
            settingsDao.insertSettings(defaultSettings);
        }
    }

    @VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
    static void insertBasicJobs(JobDao jobsDao) {
        // if jobs in db is less than 2, insert basic jobs to activate the comparison
        if (jobsDao.getAllJobs().size() < 2) {
            Job job1 = new Job();
            job1.setTitle("Software Engineer");
            job1.setCompany("Google");
            job1.setCity("San Francisco");
            job1.setState("CA");
            job1.setCostOfLiving(158);
            job1.setYearlySalary(120000);
            job1.setYearlyBonus(20000);
            job1.setTuitionReimbursement(5000);
            job1.setHealthInsurance(10000);
            job1.setEmployeeDiscount(1000);
            job1.setChildAdoptionAssistance(2000);

            jobsDao.insertJob(job1);

            if (jobsDao.getAllJobs().size() >= 2) {
                return;
            }

            Job job2 = new Job();
            job2.setTitle("Software Engineer");
            job2.setCompany("Amazon");
            job2.setCity("Seattle");
            job2.setState("WA");
            job2.setCostOfLiving(118);
            job2.setYearlySalary(110000);
            job2.setYearlyBonus(15000);
            job2.setTuitionReimbursement(4000);
            job2.setHealthInsurance(8000);
            job2.setEmployeeDiscount(800);
            job2.setChildAdoptionAssistance(1500);

            jobsDao.insertJob(job2);
        }

    }
}
