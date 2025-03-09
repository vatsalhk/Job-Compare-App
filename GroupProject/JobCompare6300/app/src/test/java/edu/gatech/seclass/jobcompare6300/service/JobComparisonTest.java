package edu.gatech.seclass.jobcompare6300.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.*;

import java.lang.reflect.Field;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;


import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.service.JobComparison.JobComparisonResult;

// ref: https://www.baeldung.com/java-mockito-private-fields

@RunWith(MockitoJUnitRunner.class)
public class JobComparisonTest {

    @Mock
    private JobRanker mockedJobRanker;
    private ComparisonSettings settings;
    private JobComparison jobComparison;

    @Before
    public void setUp() throws Exception {
        settings = new ComparisonSettings();
        jobComparison = new JobComparison(settings);

        // inject mockedJobRanker into jobComparison
        // ref https://docs.oracle.com/javase/tutorial/reflect/member/field.html

        Field field = JobComparison.class.getDeclaredField("jobRanker");
        field.setAccessible(true);  // Allow access to the private field.
        field.set(jobComparison, mockedJobRanker);


    }

    @After
    public void tearDown() {
        jobComparison = null;
        settings = null;
    }

    @Test
    public void testCompareTwoJobs() {

        Job job1 = mock(Job.class);
        Job job2 = mock(Job.class);

        when(mockedJobRanker.calculateScore(job1)).thenReturn(100f);
        when(mockedJobRanker.calculateScore(job2)).thenReturn(300f);

        JobComparisonResult result = jobComparison.compareTwoJobs(job1, job2);

        // Assert:
        assertNotNull("JobComparisonResult should not be null", result);
        System.out.println("Result is not null: " + result);

        assertEquals("Job1 in result should be job1", job1, result.job1());
        System.out.println("Job1 is as expected: " + result.job1());

        assertEquals("Job2 in result should be job2", job2, result.job2());
        System.out.println("Job2 is as expected: " + result.job2());

        assertEquals("Job1 score should be", 100f, result.job1Score(), 0.001f);
        System.out.println(" Job1 score is 100 (expected), got " + result.job1Score());

        assertEquals("Job2 score should be ", 300f, result.job2Score(), 0.001f);
        System.out.println(" Job2 score is 300 (expected), got " + result.job2Score());


    }

    /**
     * Negative test JC-1B, second Job is null
     */
    @Test
    public void testCompareTwoJobs_SecondJobNull() {
        // Create one valid Job mock.
        Job job1 = mock(Job.class);
       // jobComparison.compareTwoJobs(job1, null);
        try{
            when(jobComparison.compareTwoJobs(job1, null)).thenThrow(new NullPointerException());
            jobComparison.compareTwoJobs(job1, null);
        } catch (NullPointerException e){
            assertEquals(NullPointerException.class, e.getClass());
            System.out.println("Pass: testCompareTwoJobs_SecondJobNull: Threw " + e.getClass() + " when comparing with null object");
        }


    }


}




