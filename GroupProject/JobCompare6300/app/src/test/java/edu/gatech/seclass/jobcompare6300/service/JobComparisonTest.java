package edu.gatech.seclass.jobcompare6300.service;

import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import edu.gatech.seclass.jobcompare6300.service.JobComparison;
import edu.gatech.seclass.jobcompare6300.service.JobComparison.JobComparisonResult;

import org.junit.Test;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class JobComparisonTest {
    /**
     * JC-1: generateComparison()
     * Validate the generated comparison details between two or more jobs.
     * With default weights of 1 for all factors, the score is computed as:
     *  score = (AYS + AYB + TR + HI + EPSD + (CAA/5)) / 6
     *
     * **/

    /**
     * Positive test: compare two valid jobs, then verify the generated comparison results with expected scores.
     */

    @Test
    public void testGenerateComparisonPositive(){

        ComparisonSettings settings = new ComparisonSettings();
        JobComparison jobComparison = new JobComparison(settings);

        // Create Job1: Low score
        Job job1 = new Job();
        job1.setYearlySalary(30000f);
        job1.setYearlyBonus(0);
        job1.setTuitionReimbursement(0);
        job1.setHealthInsurance(1000);
        job1.setEmployeeDiscount(0);
        job1.setChildAdoptionAssistance(0);
        job1.setCostOfLiving(100f);

        // Create Job2 (medium score)
        Job job2 = new Job();
        job2.setYearlySalary(100000f);
        job2.setYearlyBonus(10000f);
        job2.setTuitionReimbursement(1000f);
        job2.setHealthInsurance(2000f);
        job2.setEmployeeDiscount(2000f);
        job2.setChildAdoptionAssistance(0f);
        job2.setCostOfLiving(100f);  // Adjusted values equal raw values

        // Create Job3 (high score)
        Job job3 = new Job();
        job3.setYearlySalary(300000f);
        job3.setYearlyBonus(300000f);
        job3.setTuitionReimbursement(3000f);
        job3.setHealthInsurance(3000f);
        job3.setEmployeeDiscount(3000f);
        job3.setChildAdoptionAssistance(3000f);
        job3.setCostOfLiving(100f);

        // Expected scores based on the equation: score = (AYS + AYB + TR + HI + EPSD + (CAA/5)) / 6
        // weight =1 for all the settings
        float expectedJob1Score = 31000f / 6f;
        float expectedJob2Score = 115000f / 6f;
        float expectedJob3Score = 609600f / 6f;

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
     * Negative test: When one of the jobs is null, the comparison should result in a NullPointerException.
     *
     */
    @Test(expected = NullPointerException.class)
    public void testGenerateComparisonNegative(){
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
