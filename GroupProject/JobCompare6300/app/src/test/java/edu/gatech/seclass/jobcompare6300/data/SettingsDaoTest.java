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


    @Test
    public void testInsertSettings() {
        when(settingsDao.insertSettings(comparisonSettings)).thenReturn(1L);

        // Inserting settings data
        long insertedID = settingsDao.insertSettings(comparisonSettings);

        // Check for valid insertion
        assertEquals("Pass: testInsertSettings: Inserted settings with id 1",1L,insertedID);
        System.out.println("Pass: testInsertSettings: Inserted settings with id "+insertedID);
    }

    @Test
    public void testUpdateSettings() {
        when(settingsDao.updateSettings(comparisonSettings)).thenReturn(1);

        int updatedSettingsID = settingsDao.updateSettings(comparisonSettings);

        assertEquals("Pass: testUpdateSettings: Updated settings with id 1",1,updatedSettingsID);
        System.out.println("Pass: testUpdateSettings: Updated settings with id "+updatedSettingsID);
    }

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
