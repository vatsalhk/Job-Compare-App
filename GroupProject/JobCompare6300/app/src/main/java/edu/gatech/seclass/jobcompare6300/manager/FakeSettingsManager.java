package edu.gatech.seclass.jobcompare6300.manager;

import android.content.Context;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import java.lang.reflect.Field;

/**
 * A fake implementation of SettingsManager for testing purposes.
 */
public class FakeSettingsManager extends SettingsManager {
    private ComparisonSettings fakeSettings;

    public FakeSettingsManager(Context context) {
        super(context);
        fakeSettings = new ComparisonSettings();
        // Initialize with default dummy values.
        fakeSettings.setSalaryWeight(50);
        fakeSettings.setBonusWeight(50);
        fakeSettings.setTuitionWeight(50);
        fakeSettings.setHealthInsuranceWeight(50);
        fakeSettings.setDiscountWeight(50);
        fakeSettings.setAdoptionWeight(50);

        // Use reflection to override the private static instance in SettingsManager.
        try {
            Field instanceField = SettingsManager.class.getDeclaredField("instance");
            instanceField.setAccessible(true);
            instanceField.set(null, this);
        } catch (Exception e) {
            throw new RuntimeException("Failed to inject FakeSettingsManager", e);
        }
    }


    @Override
    public void getDefaultSettings(DataCallback<ComparisonSettings> callback) {
        try {
            callback.onDataLoaded(fakeSettings);  // Potential source of InterruptedException
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Preserve interrupt status
            System.err.println("FakeSettingsManager: Interrupted while loading fake settings.");
        }
    }

    @Override
    public void updateSettings(ComparisonSettings settings) {

        fakeSettings = settings;
    }
}