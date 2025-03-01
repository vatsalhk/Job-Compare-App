package edu.gatech.seclass.jobcompare6300;

import static org.junit.Assert.assertEquals;

import android.content.Context;
import android.util.Log;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

import edu.gatech.seclass.jobcompare6300.data.AppDatabase;
import edu.gatech.seclass.jobcompare6300.data.JobDao;
import edu.gatech.seclass.jobcompare6300.model.Job;

/**
 * Instrumentation test to verify persistent database update.
 */
@RunWith(AndroidJUnit4.class)
public class PersistentDatabaseTest {

    private static final String TAG = "PersistentDatabaseTest";
    private AppDatabase db;
    private JobDao jobDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        // Create a persistent database (stored on disk)
        db = Room.databaseBuilder(context, AppDatabase.class, "test_job_compare_db")
                .allowMainThreadQueries() // For testing only; not for production
                .build();
        jobDao = db.jobDao();
    }

    @After
    public void closeDb() {
        Log.d(TAG, "Database file path: " + ApplicationProvider.getApplicationContext().getDatabasePath("test_job_compare_db").getAbsolutePath());
        db.close();
    }

    @Test
    public void testPersistentDatabaseUpdate() {
        // Create a test Job record.
        Job job = new Job();
        job.setTitle("Persistent Test Job");
        job.setCompany("Test Company");
        job.setCity("Atlanta");
        job.setState("GA");
        job.setCostOfLiving(100f);
        job.setYearlySalary(120000f);
        job.setYearlyBonus(10000f);
        job.setTuitionReimbursement(5000f);
        job.setHealthInsurance(900f);
        job.setEmployeeDiscount(1500f);
        job.setChildAdoptionAssistance(20000f);
        job.setCurrentJob(true);

        // Insert the Job record.
        long id = jobDao.insertJob(job);
        Log.d(TAG, "Inserted Job with id: " + id);

        // Query all Job records.
        List<Job> jobs = jobDao.getAllJobs();
        Log.d(TAG, "Total jobs in DB: " + jobs.size());

        // Log details for each Job.
        for (Job j : jobs) {
            Log.d(TAG, "Job Title: " + j.getTitle() + ", Company: " + j.getCompany());
        }

        // Assertion for test automation
        assertEquals(1, jobs.size());
        assertEquals("Persistent Test Job", jobs.get(0).getTitle());
    }
}
