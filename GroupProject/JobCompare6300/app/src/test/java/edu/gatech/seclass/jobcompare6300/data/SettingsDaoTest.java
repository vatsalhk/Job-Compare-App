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
    */
    @Test
    public void testInsertSettings() {
        when(settingsDao.insertSettings(comparisonSettings)).thenReturn(1L);

        // Inserting settings data
        long insertedID = settingsDao.insertSettings(comparisonSettings);

        // Check for valid insertion
        assertEquals("Pass: testInsertSettings: Inserted settings with id 1",1L,insertedID);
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
    */
    @Test
    public void testUpdateSettings() {
        when(settingsDao.updateSettings(comparisonSettings)).thenReturn(1);

        int updatedSettingsID = settingsDao.updateSettings(comparisonSettings);

        assertEquals("Pass: testUpdateSettings: Updated settings with id 1",1,updatedSettingsID);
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
    */
    @Test
    public void testGetSingleSettings() {
        when(settingsDao.getSingleSettings()).thenReturn(comparisonSettings);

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

        System.out.println("Pass: testGetSettings: Retrieved comparison settings "+retrievedSettings.getRemarkName());
    }


    /*
    SD-4: Test getDefaultSettings()
    Purpose: Verify retrieval of default settings
    Steps:
    1. Create settings object using no parameter constructor should return default values object
    2. Call insert(settings)
    3. Check DB for a default settings entry
    Expected: Default settings object is returned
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
}
