package edu.gatech.seclass.jobcompare6300.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.*;


import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import edu.gatech.seclass.jobcompare6300.service.JobComparison;
import edu.gatech.seclass.jobcompare6300.service.JobComparison.JobComparisonResult;


import org.junit.Test;


public class JobComparisonTest {
    /**
     * JC-1A: generateComparisonPositive()
     * **/

    @Test
    public void testCompareTwoJobs(){

        ComparisonSettings settings = new ComparisonSettings();
        JobComparison jobComparison = new JobComparison(settings);

        //create the mocked JobRanker:
        JobRanker mockedJobRanker = mock(JobRanker.class);





        // Compare Job1 and Job2:
        JobComparisonResult result12 = jobComparison.compareTwoJobs(job1, job2);
        assertNotNull("Comparison result (job1 vs job2) should not be null", result12);
        assertEquals("Job1 in result should be job1", job1, result12.job1());
        assertEquals("Job2 in result should be job2", job2, result12.job2());
        assertEquals("Job1 score should be as expected", expectedJob1Score, result12.job1Score(), 0.1f);
        assertEquals("Job2 score should be as expected", expectedJob2Score, result12.job2Score(), 0.1f);

        // Compare Job1 and Job3:
        JobComparisonResult result13 = jobComparison.compareTwoJobs(job1, job3);
        assertNotNull("Comparison result (job1 vs job3) should not be null", result13);
        assertEquals("Job1 in result should be job1", job1, result13.job1());
        assertEquals("Job2 in result should be job3", job3, result13.job2());
        assertEquals("Job1 score should be as expected", expectedJob1Score, result13.job1Score(), 0.1f);
        assertEquals("Job3 score should be as expected", expectedJob3Score, result13.job2Score(), 0.1f);

        // Compare Job2 and Job3:
        JobComparisonResult result23 = jobComparison.compareTwoJobs(job2, job3);
        assertNotNull("Comparison result (job2 vs job3) should not be null", result23);
        assertEquals("Job1 in result should be job2", job2, result23.job1());
        assertEquals("Job2 in result should be job3", job3, result23.job2());
        assertEquals("Job2 score should be as expected", expectedJob2Score, result23.job1Score(), 0.1f);
        assertEquals("Job3 score should be as expected", expectedJob3Score, result23.job2Score(), 0.1f);


    }

    /**
     * Negative test JC-1B
     *
     */
    @Test(expected = NullPointerException.class)
    public void generateComparisonNegative(){
        ComparisonSettings settings = new ComparisonSettings();
        JobComparison jobComparison = new JobComparison(settings);

        Job validJob = new Job();
        validJob.setYearlySalary(30000f);
        validJob.setYearlyBonus(0);
        validJob.setTuitionReimbursement(0);
        validJob.setHealthInsurance(1000);
        validJob.setEmployeeDiscount(0);
        validJob.setChildAdoptionAssistance(0);
        validJob.setCostOfLiving(100f);

        jobComparison.compareTwoJobs(validJob, null);



    }


}
