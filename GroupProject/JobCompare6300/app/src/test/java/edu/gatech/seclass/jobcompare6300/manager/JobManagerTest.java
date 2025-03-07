package edu.gatech.seclass.jobcompare6300.manager;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import org.robolectric.RobolectricTestRunner;
import org.junit.runner.RunWith;

import android.content.Context;
import androidx.test.core.app.ApplicationProvider;

import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.lang.reflect.Field;

import edu.gatech.seclass.jobcompare6300.data.JobDao;
import edu.gatech.seclass.jobcompare6300.manager.JobManager;
import edu.gatech.seclass.jobcompare6300.model.Job;

@RunWith(RobolectricTestRunner.class)
public class JobManagerTest {
    @Mock
    private JobDao mockJobDao;
    @Mock
    private ExecutorService mockExecutor;
    private JobManager jobManager;

    private static class TestCallback<T> implements JobManager.DataCallback<T>{
        T data;
        @Override
        public void onDataLoaded(T data) {
            this.data = data;
        }
    }

    @Before
    public void setUp() throws Exception{
        MockitoAnnotations.initMocks(this);
        // content valid
        Context context = ApplicationProvider.getApplicationContext();
        jobManager = new JobManager(context);

        // reflection to override internal field
        Field daoField = JobManager.class.getDeclaredField("jobDao");
        daoField.setAccessible(true);
        daoField.set(jobManager, mockJobDao);

        Field executorField = JobManager.class.getDeclaredField("executor");
        executorField.setAccessible(true);
        executorField.set(jobManager, mockExecutor);

        // test instance as singleton instance
        JobManager.setInstanceForTesting(jobManager);
    }

   /**
    * JM-1 insert Job
    * */
    @Test
    public void testInsertJob() {
        Job job = new Job();
        TestCallback<Long> callback = new TestCallback<>();

        when(mockJobDao.insertJob(job)).thenReturn(111L);

        jobManager.insertJob(job, callback);

        ArgumentCaptor<Runnable> runnableCaptor = ArgumentCaptor.forClass(Runnable.class);
        verify(mockExecutor).execute(runnableCaptor.capture());
        runnableCaptor.getValue().run();

        // Assert that the callback received the expected ID.
        assertEquals(Long.valueOf(111L), callback.data);
        verify(mockJobDao).insertJob(job);
    }


    /**
     * JM-2 update Job
     * */

    @Test
    public void testUpdateJob() {
        Job job = new Job();
        TestCallback<Integer> callback = new TestCallback<>();

        //  updateJob to return 1 row affected.
        when(mockJobDao.updateJob(job)).thenReturn(1);

        jobManager.updateJob(job, callback);

        ArgumentCaptor<Runnable> runnableCaptor = ArgumentCaptor.forClass(Runnable.class);
        verify(mockExecutor).execute(runnableCaptor.capture());
        runnableCaptor.getValue().run();

        assertEquals(Integer.valueOf(1), callback.data);
    }


    /**
     * JM-3 delete Job
     * */

    @Test
    public void testDeleteJob() {
        Job job = new Job();
        TestCallback<Integer> callback = new TestCallback<>();

        // deleteJob to return 1 row affected.
        when(mockJobDao.deleteJob(job)).thenReturn(1);

        jobManager.deleteJob(job, callback);

        ArgumentCaptor<Runnable> runnableCaptor = ArgumentCaptor.forClass(Runnable.class);
        verify(mockExecutor).execute(runnableCaptor.capture());
        runnableCaptor.getValue().run();

        assertEquals(Integer.valueOf(1), callback.data);
    }

    /**
     * JM-4 delete Job
     * */


    @Test
    public void testGetAllJobs() {
        List<Job> jobList = Arrays.asList(new Job(), new Job());
        TestCallback<List<Job>> callback = new TestCallback<>();

        // getAllJobs to return our list of jobs.
        when(mockJobDao.getAllJobs()).thenReturn(jobList);

        jobManager.getAllJobs(callback);

        ArgumentCaptor<Runnable> runnableCaptor = ArgumentCaptor.forClass(Runnable.class);
        verify(mockExecutor).execute(runnableCaptor.capture());
        runnableCaptor.getValue().run();

        assertNotNull(callback.data);
        assertEquals(2, callback.data.size());
    }


    /**
     * JM-5 get current Job
     * */

    public void testGetCurrentJob(){
        Job job = new Job();
        job.setId(111);
        TestCallback<Job> callback = new TestCallback<>();

        // getCurrentJob to return our job
        when(mockJobDao.getCurrentJob()).thenReturn(job);

        jobManager.getCurrentJob(callback);

        ArgumentCaptor<Runnable> runnableCaptor = ArgumentCaptor.forClass(Runnable.class);
        verify(mockExecutor).execute(runnableCaptor.capture());
        runnableCaptor.getValue().run();

        assertNotNull(callback.data);
        assertEquals(11, callback.data.getId());

    }



    /**
     * JM-6 get JobID
     * */


    @Test
    public void testGetJobById() {
        Job job = new Job();
        job.setId(1);
        TestCallback<Job> callback = new TestCallback<>();

        //  getJobById to return  job.
        when(mockJobDao.getJobById(1)).thenReturn(job);

        jobManager.getJobById(1, callback);

        ArgumentCaptor<Runnable> runnableCaptor = ArgumentCaptor.forClass(Runnable.class);
        verify(mockExecutor).execute(runnableCaptor.capture());
        runnableCaptor.getValue().run();

        assertNotNull(callback.data);
        assertEquals(1, callback.data.getId());
    }










}

