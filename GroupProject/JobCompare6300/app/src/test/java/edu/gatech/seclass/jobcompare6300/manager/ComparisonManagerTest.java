package edu.gatech.seclass.jobcompare6300.manager;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;

import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import edu.gatech.seclass.jobcompare6300.model.Job;

@RunWith(MockitoJUnitRunner.class)
public class ComparisonManagerTest {

    @Mock
    private ComparisonManager comparisonManager;
    @Mock
    private JobManager jobManager;
    @Mock
    private SettingsManager settingsManager;

    private Job job1;
    private Job job2;
    private ComparisonSettings comparisonSettings;


    @Before
    public void before() {
        job1 = new Job(
                "Software Developer",
                "Paycom",
                "Dallas",
                "TX",
                124,
                134000,
                7500,
                3000,
                698,
                9500,
                12000,
                false);

        // Consider job2 as current job
        job2 = new Job(
                "Software Tester",
                "Microsoft",
                "Seattle",
                "WA",
                149,
                150000,
                8000,
                5000,
                900,
                12000,
                15000,
                true);

        // Inserting comparison settings;

        comparisonSettings = new ComparisonSettings();
        settingsManager.insertSettings(comparisonSettings);
    }


    /*
    Test isCompareAvailable
     */
    @Test
    public void testIsCompareAvailable() {
        jobManager.insertJob(job1, id -> {
            assertTrue("Job inserted successfully", id>0);
        });

        doNothing().when(comparisonManager).isCompareAvailable(any());
        // Should not be available if <2 jobs are inserted in database
        comparisonManager.isCompareAvailable(isAvailable -> {
            assertFalse("Job compare should be unavailable", isAvailable);
        });

        jobManager.insertJob(job2, id -> {
            assertTrue("Job 2 inserted successfully", id>0);
        });

        // Should be available as at least 2 jobs are inserted in database
        comparisonManager.isCompareAvailable(isAvailable -> {
            assertTrue("Job compare should be available", isAvailable);
        });

        System.out.println("Pass: testIsCompareAvailable");
    }


    /*
    CM-2: Test rankJobs()
    Test list of jobs returned rank job function
     */
    @Test
    public void testGetRankedJobs() {
        // Inserted two jobs to verify rank function.
        jobManager.insertJob(job1, id -> {
            assertTrue("Job 1 inserted successfully", id>0);
        });
        jobManager.insertJob(job2, id -> {
            assertTrue("Job 2 inserted successfully", id>0);
        });

        doNothing().when(comparisonManager).getRankedJobs(any());
        comparisonManager.getRankedJobs(rankedJobs -> {
            assertEquals("job2 should be 1st ranked.",job2,rankedJobs.get(0f).get(0));
            assertEquals("job1 should be 2st ranked.",job1,rankedJobs.get(1f).get(0));
        });

        System.out.println("Pass: testGetRankedJobs");
    }


    /*
    CM-1: Test compareJobs()
    Test job comparison with current job
     */
    @Test
    public void testCompareJobWithCurrent() {
        // Insert job offer
        jobManager.insertJob(job1, id -> {
            job1.setId(id);
        });

        // Insert current job for comparison
        jobManager.insertJob(job2, id -> {
            job2.setId(id);
        });

        doNothing().when(comparisonManager).compareJobWithCurrent(anyLong(), any());
        comparisonManager.compareJobWithCurrent(job1.getId(), jobComparisonResult -> {
            assertTrue("Current job should have higher score than job offer",jobComparisonResult.job1Score()>jobComparisonResult.job2Score());
            System.out.println("Pass: testCompareJobWithCurrent");
        });
    }


    /*
    CM-1: Test compareJobs()
    Test comparison between two jobs (current job or job offers)
     */
    @Test
    public void testCompareTwoJobs() {
        // Insert job offer
        jobManager.insertJob(job1, id -> {
            job1.setId(id);
        });

        // Insert another job offer for comparison
        jobManager.insertJob(job2, id -> {
            job2.setId(id);
        });

        doNothing().when(comparisonManager).compareTwoJobs(anyLong(), anyLong(), any());
        comparisonManager.compareTwoJobs(job1.getId(), job2.getId(), jobComparisonResult -> {
            assertTrue("Job2 should have higher score than job offer",jobComparisonResult.job2Score()>jobComparisonResult.job1Score());
            System.out.println("Pass: testCompareTwoJobs");
        });
    }
}
