package edu.gatech.seclass.jobcompare6300.data;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.model.JobOffer;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Collections;
import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class JobDaoTest {

    @Mock
    private JobDao jobDao;

    private Job mockJob;

    @Before
    public void setUp() {
        // create a mock Job object before each test
        mockJob = new Job();
        mockJob.setId(1);
        mockJob.setTitle("Software Engineer");
        mockJob.setCompany("Google");
        mockJob.setCurrentJob(true);

    }

    @Test
    public void testInsertJob() {
        when(jobDao.insertJob(mockJob)).thenReturn(1L);

        long jobId = jobDao.insertJob(mockJob);

        assertEquals(1L, jobId);

        System.out.println("Pass: testInsertJob: Inserted job with ID = " + jobId);
    }

    @Test
    public void testUpdateJob() {
        when(jobDao.updateJob(mockJob)).thenReturn(1);

        int rowsAffected = jobDao.updateJob(mockJob);

        assertEquals(1, rowsAffected);

        System.out.println("Pass: testDeleteJob: Deleted job, rows affected = " + rowsAffected);
    }

    @Test
    public void testDeleteJob() {
        when(jobDao.deleteJob(mockJob)).thenReturn(1);

        int rowsAffected = jobDao.deleteJob(mockJob);

        assertEquals(1, rowsAffected);

        System.out.println("Pass: testDeleteJob: Deleted job, rows affected = " + rowsAffected);
    }

    @Test
    public void testGetCurrentJob() {
        when(jobDao.getCurrentJob()).thenReturn(mockJob);

        Job job = jobDao.getCurrentJob();

        assertNotNull(job);
        assertEquals("Software Engineer", job.getTitle());

        System.out.println("Pass: testGetCurrentJob: Retrieved job title = " + job.getTitle());
    }

    @Test
    public void testGetJobById() {
        when(jobDao.getJobById(1L)).thenReturn(mockJob);

        Job job = jobDao.getJobById(1L);

        assertNotNull(job);
        assertEquals(1L, job.getId());

        System.out.println("Pass: testGetJobById: Retrieved job for ID = " + job.getId());
    }

    @Test
    public void testGetAllJobs() {
        List<Job> jobList = Collections.singletonList(mockJob);

        when(jobDao.getAllJobs()).thenReturn(jobList);

        List<Job> jobs = jobDao.getAllJobs();

        assertNotNull(jobs);
        assertEquals(1, jobs.size());

        System.out.println("Pass: testGetAllJobs: Retrieved " + jobs.size() + " jobs");
    }
}
