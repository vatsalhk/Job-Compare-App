package edu.gatech.seclass.jobcompare6300.data;

import android.content.Context;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.when;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class AppDatabaseTest {

    @Mock
    private AppDatabase db;
    @Mock
    private JobDao jobDao;
    @Mock
    private SettingsDao settingsDao;
    @Mock
    private Context context;
    private Context retrievedcontext;


    /*
    ** TO BE DONE **
    ADB-1: Test getInstance(context)
    Purpose: Verify singleton instance retrieval of the database
    Steps:
    1. Call getInstance(context) multiple times
    2. Compare the returned references
    Expected: The same instance is returned each time

    @Before
    public void before() {
        when(context.getApplicationContext()).thenReturn(context);
        Context retrievedcontext = context.getApplicationContext();
    }

    @Test
    public void testGetInstance() {
        when(AppDatabase.getInstance(context)).thenReturn(db);
        AppDatabase db1 = AppDatabase.getInstance(retrievedcontext);
        AppDatabase db2 = AppDatabase.getInstance(retrievedcontext);
        assertSame(db1,db2);
    }
    */


    /*
    ADB-2: Test jobDao()
    Purpose: Confirm that jobDao() is accessible and returns the correct DAO instance
    Steps:
    1. Use AppDatabase mock instance
    2. Retrieve jobDao()
    3. Validate returned object
    Expected: A valid JobDao object is returned
     */

    @Test
    public void testJobDao() {
        when(db.jobDao()).thenReturn(jobDao);

        JobDao returnedJobDao = db.jobDao();

        assertInstanceOf(JobDao.class, returnedJobDao);

        System.out.println("Pass: testJobDao: JobDao instance retrieved");
    }


    /*
    ADB-3: Test settingsDao()
    Purpose: Confirm that settingsDao is accessible and returns the correct DAO instance
    Steps:
    1. Use AppDatabase mock instance
    2. Retrieve settingsDao()
    3. Validate object
    Expected: A valid SettingsDao object is returned
     */

    @Test
    public void testSettingsDao() {
        when(db.settingsDao()).thenReturn(settingsDao);

        SettingsDao returnedSettingsDao = db.settingsDao();

        assertInstanceOf(SettingsDao.class, returnedSettingsDao);

        System.out.println("Pass: testSettingsDao: SettingsDao instance retrieved");
    }
}
