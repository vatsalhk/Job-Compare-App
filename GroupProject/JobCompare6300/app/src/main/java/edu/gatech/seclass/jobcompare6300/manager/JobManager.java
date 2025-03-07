package edu.gatech.seclass.jobcompare6300.manager;

import android.content.Context;
import android.util.Log;

import java.util.List;
import java.util.concurrent.ExecutorService;

import edu.gatech.seclass.jobcompare6300.data.AppDatabase;
import edu.gatech.seclass.jobcompare6300.data.JobDao;
import edu.gatech.seclass.jobcompare6300.model.Job;

public class JobManager {
    private static JobManager instance;
    private final JobDao jobDao;
    private final ExecutorService executor;

    protected JobManager(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        this.jobDao = db.jobDao();
        this.executor = db.getDatabaseExecutor();
    }

    public static synchronized JobManager getInstance(Context context) {
        if (instance == null) {
            instance = new JobManager(context.getApplicationContext());
        }
        return instance;
    }

    public static void setInstanceForTesting(JobManager testInstance) {
        instance = testInstance;
    }

    public void insertJob(Job job) {
        executor.execute(() -> jobDao.insertJob(job));
    }

    public void insertJob(Job job, DataCallback<Long> callback) {
        executor.execute(() -> {
            try {
                long id = jobDao.insertJob(job);
                callback.onDataLoaded(id);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void updateJob(Job job) {
//        Log.d("JobManager", "Updating job: " + job + " with id: " + job.getId());
        executor.execute(() -> jobDao.updateJob(job));
    }

    public void updateJob(Job job, DataCallback<Integer> callback) {
        executor.execute(() -> {
            try {
                int rowsAffected = jobDao.updateJob(job);
                callback.onDataLoaded(rowsAffected);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void deleteJob(Job job, DataCallback<Integer> callback) {
        executor.execute(() -> {
            try {
                int rowsAffected = jobDao.deleteJob(job);
                callback.onDataLoaded(rowsAffected);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void getCurrentJob(DataCallback<Job> callback) {
        executor.execute(() -> {
            try {
                Job job = jobDao.getCurrentJob();
                callback.onDataLoaded(job);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void getJobById(long jobId, DataCallback<Job> callback) {
        executor.execute(() -> {
            try {
                Job job = jobDao.getJobById(jobId);
                callback.onDataLoaded(job);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void getAllJobs(DataCallback<List<Job>> callback) {
        executor.execute(() -> {
            try {
                List<Job> jobs = jobDao.getAllJobs();
                callback.onDataLoaded(jobs);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public interface DataCallback<T> {
        void onDataLoaded(T data) throws InterruptedException;
    }
}
