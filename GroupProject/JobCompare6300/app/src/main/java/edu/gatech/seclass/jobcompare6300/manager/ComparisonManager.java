package edu.gatech.seclass.jobcompare6300.manager;

import android.content.Context;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

import edu.gatech.seclass.jobcompare6300.data.AppDatabase;
import edu.gatech.seclass.jobcompare6300.data.SettingsDao;
import edu.gatech.seclass.jobcompare6300.data.JobDao;
import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import edu.gatech.seclass.jobcompare6300.service.JobComparison;
import edu.gatech.seclass.jobcompare6300.service.JobRanker;

public class ComparisonManager {
    private static ComparisonManager instance;
    private final ExecutorService executor;
    private final JobDao jobDao;
    private final SettingsDao settingsDao;


    protected ComparisonManager(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        this.executor = db.getDatabaseExecutor();
        this.jobDao = db.jobDao();
        this.settingsDao = db.settingsDao();
    }

    public static synchronized ComparisonManager getInstance(Context context) {
        if (instance == null) {
            instance = new ComparisonManager(context);
        }
        return instance;
    }

    public static void setInstanceForTesting(ComparisonManager testInstance) {
        instance = testInstance;
    }

    public void isCompareAvailable(DataCallback<Boolean> callback) {
        executor.execute(() -> {
            boolean result = jobDao.getAllJobs().size() >= 2;
            callback.onDataLoaded(result);
        });
    }

    public void getRankedJobs(DataCallback<Map<Float, List<Job>>> callback) {
        executor.execute(() -> {
            List<Job> jobs = jobDao.getAllJobs();
            if (jobs.isEmpty()) {
                callback.onDataLoaded(new LinkedHashMap<>());
                return;
            }

            ComparisonSettings settings = settingsDao.getDefaultSettings();
            if (settings == null) {
                throw new IllegalStateException("Default Settings not found in database!");
            }

            JobRanker jobRanker = new JobRanker(settings);
//            List<Job> rankedJobs = jobRanker.rankJobsByScore(jobs);
            Map<Float, List<Job>> rankedJobsMap = jobRanker.rankJobsByScoreMap(jobs);

            for (Map.Entry<Float, List<Job>> entry : rankedJobsMap.entrySet()) {
                float score = entry.getKey();
                for (Job job : entry.getValue()) {
                    job.setCalculatedScore(score);
                }
            }

            callback.onDataLoaded(rankedJobsMap);
        });
    }

    public void compareJobWithCurrent(long jobId, DataCallback<JobComparison.JobComparisonResult> callback) {
        executor.execute(() -> {
            Job job = jobDao.getJobById(jobId);
            Job currentJob = jobDao.getCurrentJob();

            if (job == null || currentJob == null) {
                callback.onDataLoaded(null);
                return;
            }

            ComparisonSettings settings = settingsDao.getDefaultSettings();
            if (settings == null) {
                throw new IllegalStateException("Default Settings not found in database!");
            }

            JobComparison jobComparison = new JobComparison(settings);

            JobComparison.JobComparisonResult result = jobComparison.compareTwoJobs(currentJob, job);
            callback.onDataLoaded(result);
        });
    }

    public void compareTwoJobs(long jobId1, long jobId2, DataCallback<JobComparison.JobComparisonResult> callback) {
        executor.execute(() -> {
            Job job1 = jobDao.getJobById(jobId1);
            Job job2 = jobDao.getJobById(jobId2);

            if (job1 == null || job2 == null) {
                callback.onDataLoaded(null);
                return;
            }

            ComparisonSettings settings = settingsDao.getDefaultSettings();
            if (settings == null) {
                throw new IllegalStateException("Default Settings not found in database!");
            }

            JobComparison jobComparison = new JobComparison(settings);

            JobComparison.JobComparisonResult result = jobComparison.compareTwoJobs(job1, job2);
            callback.onDataLoaded(result);
        });
    }


    public interface DataCallback<T> {
        void onDataLoaded(T data);
    }
}
