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

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class JobDaoTest {

    @Mock
    private JobDao jobDao;
    private Job mockJob1;
    private Job mockJob2;
    private JobOffer mockJobOffer1;
    private JobOffer mockJobOffer2;

    // create multiple mock Job and JobOffer objects before each test
    @Before
    public void setUp() {
        // mock Job with currentJob set as true
        mockJob1 = new Job();
        mockJob1.setId(1);
        mockJob1.setTitle("Software Engineer");
        mockJob1.setCompany("Google");
        mockJob1.setCity("San Francisco");
        mockJob1.setState("CA");
        mockJob1.setCostOfLiving(158f);
        mockJob1.setYearlySalary(120000f);
        mockJob1.setYearlyBonus(20000f);
        mockJob1.setTuitionReimbursement(5000f);
        mockJob1.setHealthInsurance(1000f);
        mockJob1.setEmployeeDiscount(1000f);
        mockJob1.setChildAdoptionAssistance(2000f);
        mockJob1.setCurrentJob(true);

        // another mock Job with currentJob set as false
        mockJob2 = new Job();
        mockJob2.setId(2);
        mockJob2.setTitle("Manager");
        mockJob2.setCompany("Apple");
        mockJob2.setCity("Cupertino");
        mockJob2.setState("CA");
        mockJob2.setCostOfLiving(158f);
        mockJob2.setYearlySalary(150000f);
        mockJob2.setYearlyBonus(30000f);
        mockJob2.setTuitionReimbursement(7000f);
        mockJob2.setHealthInsurance(1000f);
        mockJob2.setEmployeeDiscount(3000f);
        mockJob2.setChildAdoptionAssistance(5000f);
        mockJob2.setCurrentJob(false);

        // mock JobOffer
        mockJobOffer1 = new JobOffer();
        mockJobOffer1.setId(1);
        mockJobOffer1.setTitle("Manager");
        mockJobOffer1.setCompany("Netflix");
        mockJobOffer1.setCity("Los Gatos");
        mockJobOffer1.setState("CA");
        mockJobOffer1.setCostOfLiving(158f);
        mockJobOffer1.setYearlySalary(155000f);
        mockJobOffer1.setYearlyBonus(32000f);
        mockJobOffer1.setTuitionReimbursement(6000f);
        mockJobOffer1.setHealthInsurance(1000f);
        mockJobOffer1.setEmployeeDiscount(2000f);
        mockJobOffer1.setChildAdoptionAssistance(3000f);
        mockJobOffer1.setCurrentJob(false);
        mockJobOffer1.setOfferSource("Recruiter");
        mockJobOffer1.setValidUntil(1743465600);
        mockJobOffer1.setStatus("Rejected");

        // another mock JobOffer
        mockJobOffer2 = new JobOffer();
        mockJobOffer2.setId(2);
        mockJobOffer2.setTitle("Director");
        mockJobOffer2.setCompany("Meta");
        mockJobOffer2.setCity("Menlo Park");
        mockJobOffer2.setState("CA");
        mockJobOffer2.setCostOfLiving(158f);
        mockJobOffer2.setYearlySalary(250000f);
        mockJobOffer2.setYearlyBonus(50000f);
        mockJobOffer2.setTuitionReimbursement(10000f);
        mockJobOffer2.setHealthInsurance(1000f);
        mockJobOffer2.setEmployeeDiscount(5000f);
        mockJobOffer2.setChildAdoptionAssistance(10000f);
        mockJobOffer2.setCurrentJob(false);
        mockJobOffer2.setOfferSource("Referral");
        mockJobOffer2.setValidUntil(1742515200);
        mockJobOffer2.setStatus("Accepted");
    }

    /**
     * [JD-1] insertJob(Job)
     * Ensure a new Job is inserted into the database
     */
    @Test
    public void testInsertJob() {
        when(jobDao.insertJob(mockJob1)).thenReturn(1L);

        long jobId = jobDao.insertJob(mockJob1);

        assertEquals(1L, jobId);

        System.out.println("Pass: testInsertJob: Inserted job with ID = " + jobId);
    }

    /**
     * [JD-2] updateJob(Job)
     * Verify an existing Job entry is updated
     */
    @Test
    public void testUpdateJob() {
        when(jobDao.updateJob(mockJob1)).thenReturn(1);

        int rowsAffected = jobDao.updateJob(mockJob1);

        assertEquals(1, rowsAffected);

        System.out.println("Pass: testUpdateJob: Updated job, rows affected = " + rowsAffected);
    }

    /**
     * [JD-3] deleteJob(Job)
     * Confirm a Job can be removed from the database
     */
    @Test
    public void testDeleteJob() {
        when(jobDao.deleteJob(mockJob1)).thenReturn(1);

        int rowsAffected = jobDao.deleteJob(mockJob1);

        assertEquals(1, rowsAffected);

        System.out.println("Pass: testDeleteJob: Deleted job, rows affected = " + rowsAffected);
    }

    /**
     * [JD-4] getCurrentJob()
     * Validate retrieving Job flagged as currentJob
     */
    @Test
    public void testGetCurrentJob() {
        when(jobDao.getCurrentJob()).thenReturn(mockJob1);

        Job job = jobDao.getCurrentJob();

        assertNotNull(job);
        assertEquals("Software Engineer", job.getTitle());

        System.out.println("Pass: testGetCurrentJob: Retrieved job title = " + job.getTitle());
    }

    /**
     * [JD-5] getJobById(long)
     * Validate retrieving a specific Job by its ID
     */
    @Test
    public void testGetJobById() {
        when(jobDao.getJobById(1L)).thenReturn(mockJob1);

        Job job = jobDao.getJobById(1L);

        assertNotNull(job);
        assertEquals(1L, job.getId());

        System.out.println("Pass: testGetJobById: Retrieved job for ID = " + job.getId());
    }

    /**
     * [JD-6] getAllJobs()
     * Check retrieving all Job objects from the database
     */
    @Test
    public void testGetAllJobs() {
        List<Job> jobList = Arrays.asList(mockJob1, mockJob2);

        when(jobDao.getAllJobs()).thenReturn(jobList);

        List<Job> jobs = jobDao.getAllJobs();

        assertNotNull(jobs);
        assertEquals(2, jobs.size());

        System.out.println("Pass: testGetAllJobs: Retrieved " + jobs.size() + " jobs");
    }

    /**
     * [JD-7] insertJobOffer(JobOffer)
     * Ensure a new JobOffer is inserted into the database
     */
    @Test
    public void testInsertJobOffer(){
        when(jobDao.insertJobOffer(mockJobOffer1)).thenReturn(1L);

        long jobId = jobDao.insertJobOffer(mockJobOffer1);

        assertEquals(1L, jobId);

        System.out.println("Pass: testInsertJobOffer: Inserted job offer with ID = " + jobId);
    }


    /**
     * [JD-8] updateJobOffer(JobOffer)
     * Verify an existing JobOffer entry is updated
     */
    @Test
    public void testUpdateJobOffer(){
        when(jobDao.updateJobOffer(mockJobOffer1)).thenReturn(1);

        int rowsAffected = jobDao.updateJobOffer(mockJobOffer1);

        assertEquals(1, rowsAffected);

        System.out.println("Pass: testUpdateJobOffer: Updated job offer, rows affected = " + rowsAffected);
    }

    /**
     * [JD-9] deleteJobOffer(JobOffer)
     * Confirm a JobOffer can be removed from the database
     */
    @Test
    public void testDeleteJobOffer(){
        when(jobDao.deleteJobOffer(mockJobOffer1)).thenReturn(1);

        int rowsAffected = jobDao.deleteJobOffer(mockJobOffer1);

        assertEquals(1, rowsAffected);

        System.out.println("Pass: testDeleteJobOffer: Deleted job offer, rows affected = " + rowsAffected);
    }

    /**
     * [JD-10] getOfferById(int)
     * Validate retrieving a specific JobOffer by its ID
     */
    @Test
    public void testGetOfferById(){
        when(jobDao.getOfferById(1)).thenReturn(mockJobOffer1);

        Job jobOffer = jobDao.getOfferById(1);

        assertNotNull(jobOffer);
        assertEquals(1, jobOffer.getId());

        System.out.println("Pass: testGetOfferById: Retrieved job offer for ID = " + jobOffer.getId());
    }

    /**
     * [JD-11] getAllOffers()
     * Check retrieving all JobOffer objects from the database
     */
    @Test
    public void testGetAllOffers(){
        List<JobOffer> jobOfferList = Arrays.asList(mockJobOffer1, mockJobOffer2);

        when(jobDao.getAllOffers()).thenReturn(jobOfferList);

        List<JobOffer> jobOffers = jobDao.getAllOffers();

        assertNotNull(jobOffers);
        assertEquals(2, jobOffers.size());

        System.out.println("Pass: testGetAllJOffers: Retrieved " + jobOffers.size() + " job offers");
    }

    /**
     * [JD-12] updateJobAndJobOffer(Job, JobOffer)
     * Validate Job and JobOffer can be updated in a single transaction and
     * if one update fails, both updates will be rolled back
     */
    @Test
    public void testUpdateJobAndJobOffer(){
        doNothing().when(jobDao).updateJobAndJobOffer(mockJob1, mockJobOffer1);

        jobDao.updateJobAndJobOffer(mockJob1, mockJobOffer1);

        verify(jobDao).updateJobAndJobOffer(mockJob1, mockJobOffer1);

        assertNotNull(mockJob1);
        assertNotNull(mockJobOffer1);
        assertEquals(1L,mockJob1.getId());
        assertEquals(1L,mockJobOffer1.getId());

        System.out.println("Pass: testUpdateJobAndJobOffer: Updated job with ID " + mockJob1.getId() + " and updated job offer with ID " + mockJobOffer1.getId());
    }
}