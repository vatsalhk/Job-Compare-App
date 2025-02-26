package edu.gatech.seclass.jobcompare6300.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import java.util.List;

import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.model.JobOffer;

@Dao
public interface JobDao {

    // ----------------------
    // Job operations
    // ----------------------

    @Insert
    long insertJob(Job job);

    @Update
    int updateJob(Job job);

    @Delete
    int deleteJob(Job job);

    @Query("SELECT * FROM jobs WHERE currentJob = 1")
    Job getCurrentJob();

    @Query("SELECT * FROM jobs WHERE id = :jobId")
    Job getJobById(int jobId);

    @Query("SELECT * FROM jobs")
    List<Job> getAllJobs();

    // ----------------------
    // JobOffer operations
    // ----------------------

    @Insert
    long insertJobOffer(JobOffer offer);

    @Update
    int updateJobOffer(JobOffer offer);

    @Delete
    int deleteJobOffer(JobOffer offer);

    @Query("SELECT * FROM job_offers WHERE id = :offerId")
    JobOffer getOfferById(int offerId);

    @Query("SELECT * FROM job_offers")
    List<JobOffer> getAllOffers();

    // ----------------------
    // Combined operations
    // ----------------------

    /**
     * Updates both a Job record and a JobOffer record in a single transaction.
     * If one update fails, both updates will be rolled back.
     *
     * @param job   the Job object to update
     * @param offer the JobOffer object to update
     */
    @Transaction
    default void updateJobAndJobOffer(Job job, JobOffer offer) {
        updateJob(job);
        updateJobOffer(offer);
    }
}
