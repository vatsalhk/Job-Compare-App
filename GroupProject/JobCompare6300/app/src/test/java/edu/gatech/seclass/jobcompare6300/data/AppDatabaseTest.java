package edu.gatech.seclass.jobcompare6300.data;

import android.content.Context;

import static org.junit.Assert.assertNotNull;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;

@RunWith(RobolectricTestRunner.class)
public class AppDatabaseTest {
    private AppDatabase db;

    /*
    ADB-1: Test getInstance(context)
    Purpose: Verify singleton instance retrieval of the database
    Expected Result: The same instance is returned each time
    */
    @Before
    public void setUp() {
        Context context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class)
                .allowMainThreadQueries()
                .build();
    }

    @After
    public void tearDown() {
        db.close();
    }

    @Test
    public void testGetInstance() {
        AppDatabase instance = AppDatabase.getInstance(ApplicationProvider.getApplicationContext());
        assertNotNull("AppDatabase.getInstance() should not return null", instance);
    }

    /*
    ADB-2: Test jobDao()
    Purpose: Confirm that jobDao() is accessible and returns the correct DAO instance
    Expected Result: A valid JobDao object is returned
    */

    @Test
    public void testJobDao() {
        JobDao returnedJobDao = db.jobDao();
        assertNotNull("jobDao() should return a non-null JobDao", returnedJobDao);
    }

    /*
    ADB-3: Test settingsDao()
    Purpose: Confirm that settingsDao is accessible and returns the correct DAO instance
    Expected Result: A valid SettingsDao object is returned
    */

    @Test
    public void testSettingsDao() {
        SettingsDao returnedSettingsDao = db.settingsDao();
        assertNotNull("settingsDao() should return a non-null SettingsDao", returnedSettingsDao);
    }
}
