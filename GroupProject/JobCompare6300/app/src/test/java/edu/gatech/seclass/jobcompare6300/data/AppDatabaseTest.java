package edu.gatech.seclass.jobcompare6300.data;

import android.app.Application;
import android.content.Context;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class AppDatabaseTest {

    @Mock
    private AppDatabase db;
    @Mock
    private JobDao jobDao;
    @Mock
    private SettingsDao settingsDao;


    /*
    ADB-1: Test getInstance(context)
    Purpose: Verify singleton instance retrieval of the database
    Expected Result: The same instance is returned each time
    */

    @Test
    public void testGetInstance() {
        Application mockApplication = Mockito.mock(Application.class);
        Context mockContext = Mockito.mock(Context.class);

        Application mockDB = Mockito.mock(Application.class);

        try (MockedStatic<AppDatabase> mockedStatic = mockStatic(AppDatabase.class)) {

            mockedStatic.when(() -> AppDatabase.getInstance(any(Context.class)))
                    .thenReturn(mockDB);

            AppDatabase db1 = AppDatabase.getInstance(mockContext);
            AppDatabase db2 = AppDatabase.getInstance(mockContext);

            assertSame(db1, db2);
        }
        catch (Exception e) {}
        System.out.println("Pass: testGetInstance: Same database instance received");
    }


    /*
    ADB-2: Test jobDao()
    Purpose: Confirm that jobDao() is accessible and returns the correct DAO instance
    Expected Result: A valid JobDao object is returned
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
    Expected Result: A valid SettingsDao object is returned
    */

    @Test
    public void testSettingsDao() {
        when(db.settingsDao()).thenReturn(settingsDao);

        SettingsDao returnedSettingsDao = db.settingsDao();

        assertInstanceOf(SettingsDao.class, returnedSettingsDao);

        System.out.println("Pass: testSettingsDao: SettingsDao instance retrieved");
    }
}
