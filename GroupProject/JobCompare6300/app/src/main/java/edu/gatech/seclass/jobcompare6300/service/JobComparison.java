package edu.gatech.seclass.jobcompare6300.service;

import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;

public class JobComparison {
    private final JobRanker jobRanker;

    public JobComparison(ComparisonSettings settings) {
        this.jobRanker = new JobRanker(settings);
    }

    public JobComparisonResult compareTwoJobs(Job job1, Job job2) {
        double score1 = jobRanker.calculateScore(job1);
        double score2 = jobRanker.calculateScore(job2);
        return score1 > score2 ? new JobComparisonResult(job1, score1, job2, score2) :
                new JobComparisonResult(job2, score2, job1, score1);
    }

    /**
     * Job comparison result encapsulation class
     */
    public record JobComparisonResult(Job job1, double job1Score, Job job2, double job2Score) {
    }
}


