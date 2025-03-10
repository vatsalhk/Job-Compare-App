package edu.gatech.seclass.jobcompare6300.manager;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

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
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import edu.gatech.seclass.jobcompare6300.data.AppDatabase;
import edu.gatech.seclass.jobcompare6300.data.JobDao;
import edu.gatech.seclass.jobcompare6300.model.Job;

@RunWith(AndroidJUnit4.class)
public class JobManagerTest {
    private AppDatabase db;
    private JobDao jobDao;
    private JobManager jobManager;

    private Job defaultJob = new Job();

    @Before
    public void setupDb() {
        Context context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class)
                .allowMainThreadQueries() // Only for testing, to avoid async issues
                .build();

//        JobManager.setInstanceForTesting(new JobManager(context));

        jobManager = JobManager.getInstance(context);
        jobDao = db.jobDao();

        defaultJob.setTitle("Software Engineer");
        defaultJob.setCompany("Google");
        defaultJob.setCity("Mountain View");
        defaultJob.setState("CA");
        defaultJob.setYearlySalary(120000);
        defaultJob.setYearlyBonus(20000);
    }

    @After
    public void closeDb() {
        db.close();
    }

    /**
     * Test inserting and retrieving a job.
     */
    @Test
    public void testInsertJob() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        jobManager.insertJob(defaultJob, id -> {
            assertTrue("Inserted job ID should be greater than 0", id > 0);
            Log.d("JobManagerTest", "Inserted job ID 0: " + id);
            defaultJob.setId(id);
            latch.countDown();
        });

        assertTrue("Insert job timed out", latch.await(2, TimeUnit.SECONDS));

        Log.d("JobManagerTest", "Inserted job ID 1: " + defaultJob.getId());

        CountDownLatch latch2 = new CountDownLatch(1);
        jobManager.getJobById(defaultJob.getId(), retrievedJob -> {
            Log.d("JobManagerTest", "Inserted job ID 2: " + defaultJob.getId());
            Log.d("JobManagerTest", "Retrieved job ID: " + retrievedJob.getId());
            assertNotNull("Inserted job should be retrievable", retrievedJob);
            assertEquals("Job title should match", "Software Engineer", retrievedJob.getTitle());
            latch2.countDown();
        });

        assertTrue("Retrieve job timed out", latch2.await(2, TimeUnit.SECONDS));
    }


    /**
     * Test updating a job.
     */
    @Test
    public void testUpdateJob() throws InterruptedException {

    }

    /**
     * Test deleting a job.
     */
    @Test
    public void testDeleteJob() throws InterruptedException {

        CountDownLatch latch = new CountDownLatch(1);

        jobManager.insertJob(defaultJob, id -> {
            assertTrue("Inserted job ID should be greater than 0", id > 0);
            Log.d("JobManagerTest", "Inserted job ID 0: " + id);
            defaultJob.setId(id);
            latch.countDown();
        });

        assertTrue("Insert job timed out", latch.await(2, TimeUnit.SECONDS));

        CountDownLatch latch2 = new CountDownLatch(1);
        jobManager.deleteJob(defaultJob, rowsAffected -> {
            assertEquals("Deleted job should affect 1 row", 1, (int) rowsAffected);
            latch2.countDown();
        });

        assertTrue("Test timed out", latch2.await(2, TimeUnit.SECONDS));

        System.out.println("Job ID: " + defaultJob.getId());

        CountDownLatch latch3 = new CountDownLatch(1);
        jobManager.getJobById(defaultJob.getId(), retrievedJob -> {
            assertNull("Deleted job should no longer exist", retrievedJob);
            latch3.countDown();
        });

        assertTrue("Retrieve job timed out", latch3.await(2, TimeUnit.SECONDS));
    }

    /**
     * Test retrieving the current job.
     */
    @Test
    public void testGetCurrentJob() throws InterruptedException {

    }

    /**
     * Test retrieving a job by its ID.
     */
    @Test
    public void testGetJobById() throws InterruptedException {

    }

    /**
     * Test retrieving all jobs.
     */
    @Test
    public void testGetAllJobs() throws InterruptedException {

    }
}

