package edu.gatech.seclass.jobcompare6300;

import static org.junit.Assert.assertEquals;

import android.content.Context;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

import edu.gatech.seclass.jobcompare6300.data.AppDatabase;
import edu.gatech.seclass.jobcompare6300.data.JobDao;
import edu.gatech.seclass.jobcompare6300.model.Job;

@RunWith(AndroidJUnit4.class)
public class AppDatabaseTest {

    private AppDatabase db;
    private JobDao jobDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        // Create an in-memory version of the database for testing.
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class)
                .allowMainThreadQueries() // 仅测试时允许在主线程查询，实际生产环境不要这样设置
                .build();
        jobDao = db.jobDao();
    }

    @After
    public void closeDb() {
        db.close();
    }

    @Test
    public void testInsertAndReadJob() {
        // Create a test job record.
        Job job = new Job();
        job.setTitle("Test Job");
        job.setCompany("Test Company");
        job.setCity("Atlanta");
        job.setState("GA");
        job.setCostOfLiving(100f);
        job.setYearlySalary(100000f);
        job.setYearlyBonus(10000f);
        job.setTuitionReimbursement(5000f);
        // 设置健康保险时会调用 calculateHealthInsurance 进行范围校验
        job.setHealthInsurance(800f);
        job.setEmployeeDiscount(1500f);
        job.setChildAdoptionAssistance(20000f);
        job.setCurrentJob(true);

        // Insert job record.
        long id = jobDao.insertJob(job);

        // Retrieve all jobs.
        List<Job> jobs = jobDao.getAllJobs();
        assertEquals(1, jobs.size());
        assertEquals("Test Job", jobs.get(0).getTitle());
    }
}
