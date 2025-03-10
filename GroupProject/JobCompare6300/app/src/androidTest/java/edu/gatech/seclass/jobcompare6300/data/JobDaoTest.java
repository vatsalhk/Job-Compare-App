package edu.gatech.seclass.jobcompare6300.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.model.JobOffer;

@RunWith(AndroidJUnit4.class)
public class JobDaoTest {
    private AppDatabase db;
    private JobDao jobDao;
    private Context context;

    private Job defaultJob = new Job();
    private JobOffer defaultOffer = new JobOffer();

    @Before
    public void setupDb() {
        context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class)
                .allowMainThreadQueries() // Only for testing
                .build();
        jobDao = db.jobDao();

        defaultJob.setTitle("Software Engineer");
        defaultJob.setCompany("Google");
        defaultJob.setCity("Mountain View");
        defaultJob.setState("CA");
        defaultJob.setYearlySalary(120000);
        defaultJob.setYearlyBonus(20000);

        defaultOffer.setOfferSource("Indeed");
        defaultOffer.setStatus("Pending");
        LocalDate localDate = LocalDate.parse("2025-12-31");
        long epochMillis = localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
        defaultOffer.setValidUntil(epochMillis);
    }

    @After
    public void closeDb() {
        db.close();
    }

    /**
     * Test inserting and retrieving a job.
     */
    @Test
    public void testInsertAndRetrieveJob() {
        long jobId = jobDao.insertJob(defaultJob);
        Job retrievedJob = jobDao.getJobById(jobId);

        assertNotNull("Inserted job should be retrievable", retrievedJob);
        assertEquals("Job title should match", "Software Engineer", retrievedJob.getTitle());
        assertEquals("Company should match", "Google", retrievedJob.getCompany());
    }

    /**
     * Test updating a job.
     */
    @Test
    public void testUpdateJob() {
        long jobId = jobDao.insertJob(defaultJob);
        Job jobToUpdate = jobDao.getJobById(jobId);
        assertNotNull(jobToUpdate);

        jobToUpdate.setYearlySalary(130000);
        int rowsUpdated = jobDao.updateJob(jobToUpdate);
        Job updatedJob = jobDao.getJobById(jobId);

        assertEquals("Only one row should be updated", 1, rowsUpdated);
        assertEquals("Updated salary should persist", 130000.0f, updatedJob.getYearlySalary(), 0.001f);
    }

    /**
     * Test deleting a job.
     */
    @Test
    public void testDeleteJob() {
        long jobId = jobDao.insertJob(defaultJob);
        Job insertedJob = jobDao.getJobById(jobId);
        assertNotNull(insertedJob);

        int rowsDeleted = jobDao.deleteJob(insertedJob);
        Job deletedJob = jobDao.getJobById(jobId);

        assertEquals("Only one row should be deleted", 1, rowsDeleted);
        assertNull("Deleted job should no longer exist", deletedJob);
    }

    /**
     * Test inserting and retrieving a job offer.
     */
    @Test
    public void testInsertAndRetrieveJobOffer() {
        long offerId = jobDao.insertJobOffer(defaultOffer);
        JobOffer retrievedOffer = jobDao.getOfferById((int) offerId);

        assertNotNull("Inserted job offer should be retrievable", retrievedOffer);
        assertEquals("Job offer title should match", "Indeed", retrievedOffer.getOfferSource());
    }

    /**
     * Test transaction: Update job and job offer together.
     */
    @Test
    public void testUpdateJobAndJobOfferTransaction() {
        long jobId = jobDao.insertJob(defaultJob);
        Job jobToUpdate = jobDao.getJobById(jobId);
        assertNotNull(jobToUpdate);

        long offerId = jobDao.insertJobOffer(defaultOffer);
        JobOffer offerToUpdate = jobDao.getOfferById((int) offerId);
        assertNotNull(offerToUpdate);

        // Modify job and job offer
        jobToUpdate.setYearlySalary(135000);
        offerToUpdate.setStatus("Accepted");

        // Perform transaction
        jobDao.updateJobAndJobOffer(jobToUpdate, offerToUpdate);

        // Retrieve updated records
        Job updatedJob = jobDao.getJobById(jobId);
        JobOffer updatedOffer = jobDao.getOfferById((int) offerId);

        assertEquals("Job salary should be updated", 135000.0f, updatedJob.getYearlySalary(), 0.001f);
        assertEquals("Offer status should be updated", "Accepted", updatedOffer.getStatus());
    }

    /**
     * Test retrieving all jobs.
     */
    @Test
    public void testGetAllJobs() {
        List<Job> jobsBefore = jobDao.getAllJobs();
        int initialSize = jobsBefore.size();

        jobDao.insertJob(defaultJob);

        Job job2 = new Job();
        job2.setTitle("Backend Developer");
        jobDao.insertJob(job2);

        List<Job> jobsAfter = jobDao.getAllJobs();
        assertEquals("Total job count should increase by 2", initialSize + 2, jobsAfter.size());
    }

    /**
     * Test retrieving all job offers.
     */
    @Test
    public void testGetAllJobOffers() {
        List<JobOffer> offersBefore = jobDao.getAllOffers();
        int initialSize = offersBefore.size();

        jobDao.insertJobOffer(defaultOffer);

        JobOffer offer2 = new JobOffer();
        offer2.setOfferSource("LinkedIn");
        jobDao.insertJobOffer(offer2);

        List<JobOffer> offersAfter = jobDao.getAllOffers();
        assertEquals("Total job offer count should increase by 2", initialSize + 2, offersAfter.size());
    }
}

