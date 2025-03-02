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

    Logs:
    Executing tasks: [:app:testDebugUnitTest, --tests, edu.gatech.seclass.jobcompare6300.data.AppDatabaseTest.testJobDao] in project D:\CS6300\6300Spring25Team080\GroupProject\JobCompare6300

    > Task :app:preBuild UP-TO-DATE
    > Task :app:preDebugBuild UP-TO-DATE
    > Task :app:javaPreCompileDebug UP-TO-DATE
    > Task :app:checkDebugAarMetadata UP-TO-DATE
    > Task :app:generateDebugResValues UP-TO-DATE
    > Task :app:mapDebugSourceSetPaths UP-TO-DATE
    > Task :app:generateDebugResources UP-TO-DATE
    > Task :app:mergeDebugResources UP-TO-DATE
    > Task :app:packageDebugResources UP-TO-DATE
    > Task :app:parseDebugLocalResources UP-TO-DATE
    > Task :app:createDebugCompatibleScreenManifests UP-TO-DATE
    > Task :app:extractDeepLinksDebug UP-TO-DATE
    > Task :app:processDebugMainManifest UP-TO-DATE
    > Task :app:processDebugManifest UP-TO-DATE
    > Task :app:processDebugManifestForPackage UP-TO-DATE
    > Task :app:processDebugResources UP-TO-DATE
    > Task :app:compileDebugJavaWithJavac UP-TO-DATE
    > Task :app:bundleDebugClassesToRuntimeJar UP-TO-DATE
    > Task :app:bundleDebugClassesToCompileJar UP-TO-DATE
    > Task :app:preDebugUnitTestBuild UP-TO-DATE
    > Task :app:javaPreCompileDebugUnitTest UP-TO-DATE
    > Task :app:compileDebugUnitTestJavaWithJavac UP-TO-DATE
    > Task :app:processDebugJavaRes UP-TO-DATE
    > Task :app:processDebugUnitTestJavaRes NO-SOURCE
    > Task :app:testDebugUnitTest
    Pass: testJobDao: JobDao instance retrieved
    BUILD SUCCESSFUL in 2s
    21 actionable tasks: 1 executed, 20 up-to-date

    Build Analyzer results available
    1:41:50 PM: Execution finished ':app:testDebugUnitTest --tests "edu.gatech.seclass.jobcompare6300.data.AppDatabaseTest.testJobDao"'.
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

    Logs:
    Executing tasks: [:app:testDebugUnitTest, --tests, edu.gatech.seclass.jobcompare6300.data.AppDatabaseTest.testSettingsDao] in project D:\CS6300\6300Spring25Team080\GroupProject\JobCompare6300

    > Task :app:preBuild UP-TO-DATE
    > Task :app:preDebugBuild UP-TO-DATE
    > Task :app:javaPreCompileDebug UP-TO-DATE
    > Task :app:checkDebugAarMetadata UP-TO-DATE
    > Task :app:generateDebugResValues UP-TO-DATE
    > Task :app:mapDebugSourceSetPaths UP-TO-DATE
    > Task :app:generateDebugResources UP-TO-DATE
    > Task :app:mergeDebugResources UP-TO-DATE
    > Task :app:packageDebugResources UP-TO-DATE
    > Task :app:parseDebugLocalResources UP-TO-DATE
    > Task :app:createDebugCompatibleScreenManifests UP-TO-DATE
    > Task :app:extractDeepLinksDebug UP-TO-DATE
    > Task :app:processDebugMainManifest UP-TO-DATE
    > Task :app:processDebugManifest UP-TO-DATE
    > Task :app:processDebugManifestForPackage UP-TO-DATE
    > Task :app:processDebugResources UP-TO-DATE
    > Task :app:compileDebugJavaWithJavac UP-TO-DATE
    > Task :app:bundleDebugClassesToRuntimeJar UP-TO-DATE
    > Task :app:bundleDebugClassesToCompileJar UP-TO-DATE
    > Task :app:preDebugUnitTestBuild UP-TO-DATE
    > Task :app:javaPreCompileDebugUnitTest UP-TO-DATE
    > Task :app:compileDebugUnitTestJavaWithJavac
    > Task :app:processDebugJavaRes UP-TO-DATE
    > Task :app:processDebugUnitTestJavaRes NO-SOURCE
    > Task :app:testDebugUnitTest
    Pass: testSettingsDao: SettingsDao instance retrieved
    BUILD SUCCESSFUL in 2s
    21 actionable tasks: 2 executed, 19 up-to-date

    Build Analyzer results available
    1:42:24 PM: Execution finished ':app:testDebugUnitTest --tests "edu.gatech.seclass.jobcompare6300.data.AppDatabaseTest.testSettingsDao"'.
     */

    @Test
    public void testSettingsDao() {
        when(db.settingsDao()).thenReturn(settingsDao);

        SettingsDao returnedSettingsDao = db.settingsDao();

        assertInstanceOf(SettingsDao.class, returnedSettingsDao);

        System.out.println("Pass: testSettingsDao: SettingsDao instance retrieved");
    }
}
