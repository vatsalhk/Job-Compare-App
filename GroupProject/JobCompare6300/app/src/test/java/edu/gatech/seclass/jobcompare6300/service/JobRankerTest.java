package edu.gatech.seclass.jobcompare6300.service;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import edu.gatech.seclass.jobcompare6300.model.Job;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

public class JobRankerTest {
    /**
     * JR-1: rankJobByScore()
     * Verify the ranking of jobs by computed score
     * 1. Create a list of jobs with various attributes
     * 2. Call method
     * 3. Check order
     * Expected results: Jobs are sorted by descending or ascending score as intended
     */

    /**
     * Positive test: valid Job list
     */
    @Test
    public void testRankJobByScore(){

        ComparisonSettings settings = new ComparisonSettings(); // use default value 1 for simplicity
        JobRanker ranker = new JobRanker(settings);

        // create three jobs
        // Job1: Low score
        Job job1 = new Job();
        job1.setYearlySalary(30000f);
        job1.setYearlyBonus(0);
        job1.setTuitionReimbursement(0);
        job1.setHealthInsurance(1000);
        job1.setEmployeeDiscount(0);
        job1.setChildAdoptionAssistance(0);
        job1.setCostOfLiving(100f);


        // Job2: medium score
        Job job2 = new Job();
        job2.setYearlySalary(100000f);
        job2.setYearlyBonus(10000);
        job2.setTuitionReimbursement(1000);
        job2.setHealthInsurance(2000);
        job2.setEmployeeDiscount(2000);
        job2.setChildAdoptionAssistance(0);
        job2.setCostOfLiving(100f);

        // Job 3: High score
        Job job3 = new Job();
        job3.setYearlySalary(300000f);
        job3.setYearlyBonus(300000);
        job3.setTuitionReimbursement(3000);
        job3.setHealthInsurance(3000);
        job3.setEmployeeDiscount(3000);
        job3.setChildAdoptionAssistance(3000);
        job3.setCostOfLiving(100f);


        // Create a list of jobs
        List<Job> jobs = new ArrayList<>();
        jobs.add(job2);
        jobs.add(job1);
        jobs.add(job3);

        // Rank the job by score from high to low
        List<Job> sortedJobs = ranker.rankJobsByScore(jobs);

        // Expected results : Job3, Job2, Job1
        assertEquals("The first job should be job3 ", job3, sortedJobs.get(0));
        assertEquals("The second job should be job2 ", job2, sortedJobs.get(1));
        assertEquals("The third job should be job1 ", job1, sortedJobs.get(2));

    }


    /**
     * Negative test: invalid job list or list with null input.
     * Test 1: verify that passing a null list to rankJobsByScore() throws a NullPointerException.
     * Test 2: verify that passing a list containing a null element throws a NullPointerException.
     *
     */
    @Test (expected = NullPointerException.class)
    public void testRankJobByScore_NullList(){
        ComparisonSettings settings = new ComparisonSettings();
        JobRanker ranker = new JobRanker(settings);
        // Pass null instead of a list
        ranker.rankJobsByScore(null);

    }

    @Test (expected = NullPointerException.class)
    public void testRankJobByScore_ListwithNull(){
        ComparisonSettings settings = new ComparisonSettings();
        JobRanker ranker = new JobRanker(settings);

        List<Job> jobs = new ArrayList<>();
        jobs.add(new Job()); // a valid job
        jobs.add(null);       // an invalid entry

        ranker.rankJobsByScore(jobs);

    }

}
