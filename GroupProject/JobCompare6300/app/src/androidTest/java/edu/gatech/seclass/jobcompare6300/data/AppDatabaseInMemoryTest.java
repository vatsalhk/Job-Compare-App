package edu.gatech.seclass.jobcompare6300.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import static edu.gatech.seclass.jobcompare6300.data.AppDatabase.insertBasicJobs;
import static edu.gatech.seclass.jobcompare6300.data.AppDatabase.insertDefaultSettings;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import edu.gatech.seclass.jobcompare6300.model.Job;

@RunWith(AndroidJUnit4.class)
public class AppDatabaseInMemoryTest {

    private AppDatabase testDb;
    private JobDao jobDao;
    private SettingsDao settingsDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        // Create an in-memory version of the database for testing.
        testDb = Room.inMemoryDatabaseBuilder(context, AppDatabase.class)
                .allowMainThreadQueries()
                .build();

        AppDatabase.setInstanceForTesting(testDb);
        jobDao = testDb.jobDao();
        settingsDao = testDb.settingsDao();

        insertDefaultSettings(settingsDao);
        insertBasicJobs(jobDao);

    }

    @After
    public void closeDb() {
        testDb.close();
    }

    @Test
    public void testDefaultSettingsInserted() throws Exception {
        ComparisonSettings defaultSettings = settingsDao.getDefaultSettings();
        assertNotNull("Default settings should be inserted", defaultSettings);
        assertEquals("Default Settings", defaultSettings.getRemarkName());
        assertEquals(1, defaultSettings.getSalaryWeight());
        assertEquals(1, defaultSettings.getBonusWeight());
        assertEquals(1, defaultSettings.getTuitionWeight());
        assertEquals(1, defaultSettings.getHealthInsuranceWeight());
        assertEquals(1, defaultSettings.getDiscountWeight());
        assertEquals(1, defaultSettings.getAdoptionWeight());
    }

    @Test
    public void testBasicJobsInserted() throws Exception {
        List<Job> jobs = jobDao.getAllJobs();
        // There should be at least 2 basic jobs inserted
        assertTrue("At least two basic jobs should be inserted", jobs.size() >= 2);
    }
}
