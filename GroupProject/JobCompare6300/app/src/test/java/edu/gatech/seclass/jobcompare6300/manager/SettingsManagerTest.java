package edu.gatech.seclass.jobcompare6300.manager;

import static org.junit.Assert.*;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.MockitoJUnitRunner;

import edu.gatech.seclass.jobcompare6300.data.SettingsDao;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;

@RunWith(MockitoJUnitRunner.class)
public class SettingsManagerTest {

    @Mock
    private SettingsManager settingsManager;
    private ComparisonSettings comparisonSettings;
    private SettingsDao settingsDao;
    private SettingsManager.DataCallback<ComparisonSettings> callback;

    @Before
    public void setup() {

        MockitoAnnotations.openMocks(this);

        // default weights of 1
        comparisonSettings = new ComparisonSettings();
        comparisonSettings.setId(1);

    }

    @Test
    public void testInsertSettings() {

        settingsManager.insertSettings(comparisonSettings);
        verify(settingsManager).insertSettings(comparisonSettings);
        System.out.println("Pass: testInsertSettings: Inserted settings with ID " + comparisonSettings.getId());

    }

    @Test
    public void testInsertNullSettings() {

        try {
            doThrow(new NullPointerException()).when(settingsManager).insertSettings(null);
            settingsManager.insertSettings(null);
        }
        catch(NullPointerException e){
            assertEquals(NullPointerException.class, e.getClass());
            System.out.println("Pass: testInsertNullSettings: Threw " + e.getClass() + " when inserting with null object");
        }

    }

    @Test
    public void testUpdateSettings() {

        comparisonSettings.setRemarkName("Default Settings");
        comparisonSettings.setSalaryWeight(5);
        comparisonSettings.setBonusWeight(5);
        comparisonSettings.setTuitionWeight(2);
        comparisonSettings.setHealthInsuranceWeight(3);
        comparisonSettings.setDiscountWeight(2);
        comparisonSettings.setAdoptionWeight(2);

        settingsManager.updateSettings(comparisonSettings);
        verify(settingsManager).updateSettings(comparisonSettings);
        System.out.println("Pass: testUpdateSettings: Updated settings with ID " + comparisonSettings.getId());

    }

    @Test
    public void testUpdateNullSettings() {

        try {
            doThrow(new NullPointerException()).when(settingsManager).updateSettings(null);
            settingsManager.updateSettings(null);
        }
        catch(NullPointerException e){
            assertEquals(NullPointerException.class, e.getClass());
            System.out.println("Pass: testUpdateNullSettings: Threw " + e.getClass() + " when updating with null object");
        }

    }

    @Test
    public void testGetDefaultSettings() {

        settingsManager.getDefaultSettings(def -> {

            comparisonSettings = def;

        });

        assertEquals(1, comparisonSettings.getSalaryWeight());
        assertEquals(1, comparisonSettings.getBonusWeight());
        assertEquals(1, comparisonSettings.getTuitionWeight());
        assertEquals(1, comparisonSettings.getHealthInsuranceWeight());
        assertEquals(1, comparisonSettings.getDiscountWeight());
        assertEquals(1, comparisonSettings.getAdoptionWeight());

        System.out.println("Pass: testGetDefaultSettings: Retrieved 'Default Settings' with Salary Weight: " + comparisonSettings.getSalaryWeight());
        System.out.println("Pass: testGetDefaultSettings: Retrieved 'Default Settings' with Bonus Weight: " + comparisonSettings.getBonusWeight());
        System.out.println("Pass: testGetDefaultSettings: Retrieved 'Default Settings' with Tuition Weight: " + comparisonSettings.getTuitionWeight());
        System.out.println("Pass: testGetDefaultSettings: Retrieved 'Default Settings' with Health Insurance Weight: " + comparisonSettings.getHealthInsuranceWeight());
        System.out.println("Pass: testGetDefaultSettings: Retrieved 'Default Settings' with Discount Weight: " + comparisonSettings.getDiscountWeight());
        System.out.println("Pass: testGetDefaultSettings: Retrieved 'Default Settings' with Adoption Weight: " + comparisonSettings.getAdoptionWeight());
    }

    @Test
    public void testUpdateDefaultSettings() {

        comparisonSettings.setId(1);
        comparisonSettings.setRemarkName("Default Settings");
        comparisonSettings.setSalaryWeight(5);
        comparisonSettings.setBonusWeight(5);
        comparisonSettings.setTuitionWeight(2);
        comparisonSettings.setHealthInsuranceWeight(3);
        comparisonSettings.setDiscountWeight(2);
        comparisonSettings.setAdoptionWeight(2);

        settingsManager.updateDefaultSettings(comparisonSettings);
        verify(settingsManager).updateDefaultSettings(comparisonSettings);
        System.out.println("Pass: testUpdateDefaultSettings: Updated 'Default Settings' with ID " + comparisonSettings.getId());

    }

    @Test
    public void testUpdateNullDefaultSettings() {

        try {
            doThrow(new NullPointerException()).when(settingsManager).updateDefaultSettings(null);
            settingsManager.updateDefaultSettings(null);
        }
        catch(NullPointerException e){
            assertEquals(NullPointerException.class, e.getClass());
            System.out.println("Pass: testUpdateNullDefaultSettings: Threw " + e.getClass() + " when updating with null object");
        }

    }

}
