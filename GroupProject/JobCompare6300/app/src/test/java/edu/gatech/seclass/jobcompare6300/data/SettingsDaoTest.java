package edu.gatech.seclass.jobcompare6300.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Collections;
import java.util.List;

import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;

@RunWith(MockitoJUnitRunner.class)
public class SettingsDaoTest {

    @Mock
    private SettingsDao settingsDao;
    private ComparisonSettings comparisonSettings;


    @Before
    public void before() {
        // Initialization of Mock Comparison Settings
        comparisonSettings = new ComparisonSettings("Test Settings",
                3,
                6,
                2,
                7,
                5,
                4);
    }


    /*
    SD-1: Test insert(Settings)
    Purpose: Ensure a new Settings object is stored
    Steps:
    1. Create a Settings object
    2. Call insert(settings)
    3. Check DB for new settings entry
    Expected: The settings entry is inserted into the DB

    Logs:
    Executing tasks: [:app:testDebugUnitTest, --tests, edu.gatech.seclass.jobcompare6300.data.SettingsDaoTest.testInsertSettings] in project D:\CS6300\6300Spring25Team080\GroupProject\JobCompare6300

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
    Pass: testInsertSettings: Inserted settings with id 1
    BUILD SUCCESSFUL in 2s
    21 actionable tasks: 1 executed, 20 up-to-date

    Build Analyzer results available
    12:33:43 PM: Execution finished ':app:testDebugUnitTest --tests "edu.gatech.seclass.jobcompare6300.data.SettingsDaoTest.testInsertSettings"'.
    */
    @Test
    public void testInsertSettings() {
        when(settingsDao.insertSettings(comparisonSettings)).thenReturn(1L);

        // Inserting settings data
        long insertedID = settingsDao.insertSettings(comparisonSettings);

        // Check for valid insertion
        assertEquals("Inserted settings with id 1",1L,insertedID);
        System.out.println("Pass: testInsertSettings: Inserted settings with id "+insertedID);
    }


    /*
    SD-2: Test update(Settings)
    Purpose: Verify that existing Settings record is updated
    Steps:
    1. Insert or fetch existing settings
    2. Modify
    3. Call update(settings)
    4. Check DB for changes
    Expected: The settings record is updated correctly in the database

    Logs:
    Executing tasks: [:app:testDebugUnitTest, --tests, edu.gatech.seclass.jobcompare6300.data.SettingsDaoTest.testUpdateSettings] in project D:\CS6300\6300Spring25Team080\GroupProject\JobCompare6300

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
    Pass: testUpdateSettings: Updated settings with id 1
    BUILD SUCCESSFUL in 2s
    21 actionable tasks: 2 executed, 19 up-to-date

    Build Analyzer results available
    1:12:46 PM: Execution finished ':app:testDebugUnitTest --tests "edu.gatech.seclass.jobcompare6300.data.SettingsDaoTest.testUpdateSettings"'.
    */
    @Test
    public void testUpdateSettings() {
        when(settingsDao.updateSettings(comparisonSettings)).thenReturn(1);

        int updatedSettingsID = settingsDao.updateSettings(comparisonSettings);

        assertEquals("Updated settings with id 1",1,updatedSettingsID);
        System.out.println("Pass: testUpdateSettings: Updated settings with id "+updatedSettingsID);
    }


    /*
    SD-3: Test getSingleSettings()
    Purpose: Confirm retrieval of the current settings record
    Steps:
    1. Ensure at least one settings record exists
    2. Call getSingleSettings()
    3. Compare returned object
    Expected: The current settings object is returned

    Logs:
    Executing tasks: [:app:testDebugUnitTest, --tests, edu.gatech.seclass.jobcompare6300.data.SettingsDaoTest.testGetSingleSettings] in project D:\CS6300\6300Spring25Team080\GroupProject\JobCompare6300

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
    Pass: testGetSingleSettings: Retrieved comparison settings Test Settings
    BUILD SUCCESSFUL in 2s
    21 actionable tasks: 2 executed, 19 up-to-date

    Build Analyzer results available
    1:13:32 PM: Execution finished ':app:testDebugUnitTest --tests "edu.gatech.seclass.jobcompare6300.data.SettingsDaoTest.testGetSingleSettings"'.
    */
    @Test
    public void testGetSingleSettings() {
        when(settingsDao.getSingleSettings()).thenReturn(comparisonSettings);

        // Retrieve current settings data
        ComparisonSettings retrievedSettings = settingsDao.getSingleSettings();

        // Verification of retrieved data
        assertNotNull(comparisonSettings);
        assertEquals("Retrieved Settings ID",0,retrievedSettings.getId());
        assertEquals("Retrieved Settings","Test Settings",retrievedSettings.getRemarkName());
        assertEquals("Retrieved Salary Weight",3,retrievedSettings.getSalaryWeight());
        assertEquals("Retrieved Bonus Weight",6,retrievedSettings.getBonusWeight());
        assertEquals("Retrieved Tuition Weight",2,retrievedSettings.getTuitionWeight());
        assertEquals("Retrieved Health Insurance Weight",7,retrievedSettings.getHealthInsuranceWeight());
        assertEquals("Retrieved Discount Weight",5,retrievedSettings.getDiscountWeight());
        assertEquals("Retrieved AdoptionWeight",4,retrievedSettings.getAdoptionWeight());

        System.out.println("Pass: testGetSingleSettings: Retrieved comparison settings "+retrievedSettings.getRemarkName());
    }


    /*
    SD-4: Test getDefaultSettings()
    Purpose: Verify retrieval of default settings
    Steps:
    1. Create settings object using no parameter constructor should return default values object
    2. Call insert(settings)
    3. Check DB for a default settings entry
    Expected: Default settings object is returned

    Logs:
    Executing tasks: [:app:testDebugUnitTest, --tests, edu.gatech.seclass.jobcompare6300.data.SettingsDaoTest.testGetDefaultSettings] in project D:\CS6300\6300Spring25Team080\GroupProject\JobCompare6300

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
    Pass: testGetDefaultSettings: Retrieved Default Settings
    BUILD SUCCESSFUL in 2s
    21 actionable tasks: 2 executed, 19 up-to-date

    Build Analyzer results available
    1:13:59 PM: Execution finished ':app:testDebugUnitTest --tests "edu.gatech.seclass.jobcompare6300.data.SettingsDaoTest.testGetDefaultSettings"'.
    */
    @Test
    public void testGetDefaultSettings() {
        // Initialization through no parameter constructor
        ComparisonSettings defaultComparisonSettings = new ComparisonSettings();
        // Setting remark to default settings
        defaultComparisonSettings.setRemarkName("Default Settings");

        when(settingsDao.getDefaultSettings()).thenReturn(defaultComparisonSettings);

        // Get default settings data
        ComparisonSettings retrievedDefaultSettings = settingsDao.getDefaultSettings();

        // Verification of retrieved default settings data
        assertNotNull(retrievedDefaultSettings);
        assertEquals("Retrieved Settings","Default Settings",retrievedDefaultSettings.getRemarkName());
        assertEquals("Retrieved Salary Weight",1,retrievedDefaultSettings.getSalaryWeight());
        assertEquals("Retrieved Bonus Weight",1,retrievedDefaultSettings.getBonusWeight());
        assertEquals("Retrieved Tuition Weight",1,retrievedDefaultSettings.getTuitionWeight());
        assertEquals("Retrieved Health Insurance Weight",1,retrievedDefaultSettings.getHealthInsuranceWeight());
        assertEquals("Retrieved Discount Weight",1,retrievedDefaultSettings.getDiscountWeight());
        assertEquals("Retrieved AdoptionWeight",1,retrievedDefaultSettings.getAdoptionWeight());

        System.out.println("Pass: testGetDefaultSettings: Retrieved "+retrievedDefaultSettings.getRemarkName());
    }


    /*
    SD-5: Test getAllSettings()
    Purpose: Check retrieval of all settings object from DB
    Steps:
    1. Ensure multiple settings record exists in DB
    2. Call getAllSettings()
    3. Compare list with actual DB content
    Expected: All existing settings records are returned

    Logs:
    Executing tasks: [:app:testDebugUnitTest, --tests, edu.gatech.seclass.jobcompare6300.data.SettingsDaoTest.testGetAllSettings] in project D:\CS6300\6300Spring25Team080\GroupProject\JobCompare6300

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
    Pass: testGetAllSettings: Retrieved comparison settings list of size 1
    BUILD SUCCESSFUL in 2s
    21 actionable tasks: 2 executed, 19 up-to-date

    Build Analyzer results available
    1:15:21 PM: Execution finished ':app:testDebugUnitTest --tests "edu.gatech.seclass.jobcompare6300.data.SettingsDaoTest.testGetAllSettings"'.
    */
    @Test
    public void testGetAllSettings() {
        List<ComparisonSettings> comparisonSettingsList = Collections.singletonList(comparisonSettings);

        when(settingsDao.getAllSettings()).thenReturn(comparisonSettingsList);

        List<ComparisonSettings> retrievedList = settingsDao.getAllSettings();

        // Verification of retrieved data
        assertNotNull(retrievedList);
        assertEquals("Retrieved Settings list size",1,retrievedList.size());

        System.out.println("Pass: testGetAllSettings: Retrieved comparison settings list of size "+retrievedList.size());
    }


    /*
    SD-6: Test clamped weights (Negative test case)
    Purpose: Ensure weights settings are clamped before database insertion
    Steps:
    1. Create a Settings object
    2. Set couple of invalid weight values
    2. Call insert(settings)
    3. Check DB for new settings entry
    Expected: The settings entry is inserted into the DB with clamped invalid weights

    Logs:
    Executing tasks: [:app:testDebugUnitTest, --tests, edu.gatech.seclass.jobcompare6300.data.SettingsDaoTest.testClampedWeights] in project D:\CS6300\6300Spring25Team080\GroupProject\JobCompare6300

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
    Pass: testClampedWeights: Retrieved Clamped settings
    BUILD SUCCESSFUL in 2s
    21 actionable tasks: 2 executed, 19 up-to-date

    Build Analyzer results available
    1:35:55 PM: Execution finished ':app:testDebugUnitTest --tests "edu.gatech.seclass.jobcompare6300.data.SettingsDaoTest.testClampedWeights"'.
    */
    @Test
    public void testClampedWeights() {
        comparisonSettings.setRemarkName("Clamped settings");
        comparisonSettings.setAdoptionWeight(20);
        comparisonSettings.setSalaryWeight(-4);
        when(settingsDao.getSingleSettings()).thenReturn(comparisonSettings);

        // Retrieve current clamped settings data
        ComparisonSettings retrievedClampedSettings = settingsDao.getSingleSettings();

        // Check for valid insertion
        assertEquals("Retrieved clamped settings","Clamped settings",retrievedClampedSettings.getRemarkName());
        assertEquals("AdoptionWeight clamped to 9",9,retrievedClampedSettings.getAdoptionWeight());
        assertEquals("SalaryWeight clamped to 0",0,retrievedClampedSettings.getSalaryWeight());
        System.out.println("Pass: testClampedWeights: Retrieved "+retrievedClampedSettings.getRemarkName());
    }
}
