package edu.gatech.seclass.jobcompare6300.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import edu.gatech.seclass.jobcompare6300.model.Job;

@RunWith(AndroidJUnit4.class)
public class AppDatabasePersistentTest {
    private AppDatabase db;
    private JobDao jobDao;
    private SettingsDao settingsDao;
    private Context context;
    private static final String TEST_DB_NAME = "test_persistent_db"; // Database name for persistence testing

    /**
     * Creates a persistent database before each test.
     */
    @Before
    public void createPersistentDb() {
        context = ApplicationProvider.getApplicationContext();

        db = Room.databaseBuilder(context, AppDatabase.class, TEST_DB_NAME)
                .allowMainThreadQueries() // Only for testing, to avoid asynchronous execution issues
                .build();

        AppDatabase.setInstanceForTesting(db);

        jobDao = db.jobDao();
        settingsDao = db.settingsDao();

        // Insert default settings and basic jobs
        AppDatabase.insertDefaultSettings(settingsDao);
        AppDatabase.insertBasicJobs(jobDao);
    }

    /**
     * Closes the database after each test.
     */
    @After
    public void closeDb() {
        db.close();
    }

    /**
     * Tests whether the default `ComparisonSettings` is inserted on first database creation.
     */
    @Test
    public void testDefaultSettingsPersisted() {
        ComparisonSettings settings = settingsDao.getDefaultSettings();
        assertNotNull("Database should contain default ComparisonSettings", settings);
        assertEquals("Default Settings", settings.getRemarkName());
    }

    /**
     * Tests whether at least two default Job records are inserted when the database is first created.
     */
    @Test
    public void testBasicJobsPersisted() {
        List<Job> jobs = jobDao.getAllJobs();
        assertTrue("Database should contain at least 2 default jobs", jobs.size() >= 2);
    }

    /**
     * Inserts a new Job, closes and reopens the database, then checks if the data persists.
     */
    @Test
    public void testInsertJobAndRestartDatabase() {
        Job newJob = new Job();
        newJob.setTitle("Software Engineer");
        newJob.setCompany("Microsoft");
        newJob.setCity("Redmond");
        newJob.setState("WA");
        newJob.setCostOfLiving(120);
        newJob.setYearlySalary(130000);
        newJob.setYearlyBonus(20000);
        newJob.setTuitionReimbursement(5000);
        newJob.setHealthInsurance(12000);
        newJob.setEmployeeDiscount(1500);
        newJob.setChildAdoptionAssistance(3000);

        jobDao.insertJob(newJob);

        // Close the database
        db.close();

        // Reopen the database
        db = Room.databaseBuilder(context, AppDatabase.class, TEST_DB_NAME)
                .allowMainThreadQueries()
                .build();
        jobDao = db.jobDao();

        List<Job> jobs = jobDao.getAllJobs();
        assertTrue("After restarting the database, the new job should persist", jobs.size() >= 3);
    }

    /**
     * Deletes a Job, closes and reopens the database, then verifies that the deletion persists.
     */
    @Test
    public void testDeleteJobAndRestartDatabase() {
        List<Job> jobsBefore = jobDao.getAllJobs();
        assertTrue("Database should contain at least 2 jobs", jobsBefore.size() >= 2);

        // Delete the first job
        jobDao.deleteJob(jobsBefore.get(0));

        // Close the database
        db.close();

        // Reopen the database
        db = Room.databaseBuilder(context, AppDatabase.class, TEST_DB_NAME)
                .allowMainThreadQueries()
                .build();
        jobDao = db.jobDao();

        List<Job> jobsAfter = jobDao.getAllJobs();
        assertEquals("After restarting the database, the deleted job should no longer exist", jobsBefore.size() - 1, jobsAfter.size());
    }

    /**
     * Updates a Job's salary, closes and reopens the database, then verifies the update persists.
     */
    @Test
    public void testUpdateJobAndPersistChanges() {
        List<Job> jobs = jobDao.getAllJobs();
        assertTrue("Database should contain at least 2 jobs", jobs.size() >= 2);

        // Update the first job
        Job jobToUpdate = jobs.get(0);
        jobToUpdate.setYearlySalary(140000);
        jobDao.updateJob(jobToUpdate);

        // Close the database
        db.close();

        // Reopen the database
        db = Room.databaseBuilder(context, AppDatabase.class, TEST_DB_NAME)
                .allowMainThreadQueries()
                .build();
        jobDao = db.jobDao();

        Job updatedJob = jobDao.getJobById(jobToUpdate.getId());
        assertNotNull("Updated job should still exist", updatedJob);
        assertEquals("Updated salary should persist", 140000.0f, updatedJob.getYearlySalary(), 0.001f);
    }
}

