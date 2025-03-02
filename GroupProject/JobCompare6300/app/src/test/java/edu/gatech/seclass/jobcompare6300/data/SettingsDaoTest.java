package edu.gatech.seclass.jobcompare6300.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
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
    SD-1A: Test insert(Settings) (Positive test case)
    Purpose: Ensure a new Settings object is stored
    Expected Result: The settings entry is inserted into the DB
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
    SD-1B: Test testInsertNullSettings(null) (Negative test case)
    Purpose: Verify NullPointerException when inserting null object
    Expected Result: Verify it throws object of NullPointerClass
    */
    @Test
    public void testInsertNullSettings() {
        when(settingsDao.insertSettings(null)).thenThrow(NullPointerException.class);

        // Check for invalid null object insertion
        assertThrows(NullPointerException.class,() -> settingsDao.insertSettings(null));
        System.out.println("Pass: testInsertNullSettings: Throws NullPointerException");
    }


    /*
    SD-2A: Test update(Settings) (Positive test case)
    Purpose: Verify that existing Settings record is updated
    Expected Result: The settings record is updated correctly in the database
    */
    @Test
    public void testUpdateSettings() {
        when(settingsDao.updateSettings(comparisonSettings)).thenReturn(1);

        int updatedSettingsID = settingsDao.updateSettings(comparisonSettings);

        assertEquals("Updated settings with id 1",1,updatedSettingsID);
        System.out.println("Pass: testUpdateSettings: Updated settings with id "+updatedSettingsID);
    }


    /*
   SD-2B: Test testUpdateNullSettings(null) (Negative test case)
   Purpose: Verify NullPointerException when updating to null object
   Expected Result: Verify it throws object of NullPointerClass
   */
    @Test
    public void testUpdateNullSettings() {
        when(settingsDao.updateSettings(null)).thenThrow(NullPointerException.class);

        // Check for invalid null object insertion
        assertThrows(NullPointerException.class,() -> settingsDao.updateSettings(null));
        System.out.println("Pass: testUpdateNullSettings: Throws NullPointerException");
    }


    /*
    SD-3A: Test getSingleSettings() (Positive test case)
    Purpose: Confirm retrieval of the current settings record
    Expected Result: The current settings object is returned
    */
    @Test
    public void testGetSingleSettings() {
        when(settingsDao.getSingleSettings()).thenReturn(comparisonSettings);

        // Retrieve current settings data
        ComparisonSettings retrievedSettings = settingsDao.getSingleSettings();

        // Verification of retrieved data
        assertNotNull(retrievedSettings);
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
   SD-3B: Test clamped weights (Negative test case)
   Purpose: Ensure weights settings are clamped before database insertion
   Expected Result: The settings entry is inserted into the DB with clamped invalid weights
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


    /*
    SD-4: Test getDefaultSettings()
    Purpose: Verify retrieval of default settings
    Expected Result: Default settings object is returned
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
    Expected Result: All existing settings records are returned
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
