package edu.gatech.seclass.jobcompare6300.manager;

import static org.junit.Assert.assertEquals;

import android.content.Context;
import android.util.Log;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.gatech.seclass.jobcompare6300.data.AppDatabase;
import edu.gatech.seclass.jobcompare6300.data.SettingsDao;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;

@RunWith(AndroidJUnit4.class)
public class SettingsManagerTest {

    private AppDatabase db;
    private SettingsDao settingsDao;
    private SettingsManager settingsManager;
    private ComparisonSettings defaultSettings = new ComparisonSettings();
    private ComparisonSettings checkUpdatedSettings1 = new ComparisonSettings();
    private ComparisonSettings newDefaultSettings = new ComparisonSettings();
    private ComparisonSettings checkUpdatedSettings2 = new ComparisonSettings();

    @Before
    public void setupDb() {
        Context context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class)
                .allowMainThreadQueries() // Only for testing, to avoid async issues
                .build();

        settingsManager = SettingsManager.getInstance(context);
        settingsDao = db.settingsDao();

        defaultSettings.setRemarkName("Default Settings");
        defaultSettings.setSalaryWeight(2);
        defaultSettings.setBonusWeight(2);
        defaultSettings.setTuitionWeight(2);
        defaultSettings.setHealthInsuranceWeight(2);
        defaultSettings.setDiscountWeight(2);
        defaultSettings.setAdoptionWeight(2);

        newDefaultSettings.setId(1);
        newDefaultSettings.setRemarkName("Default Settings");
        newDefaultSettings.setSalaryWeight(9);
        newDefaultSettings.setBonusWeight(6);
        newDefaultSettings.setTuitionWeight(7);
        newDefaultSettings.setHealthInsuranceWeight(8);
        newDefaultSettings.setDiscountWeight(4);
        newDefaultSettings.setAdoptionWeight(1);

    }

    @After
    public void closeDb() {
        db.close();
    }

    @Test
    public void testUpdateSettings() throws InterruptedException {

        CountDownLatch latch = new CountDownLatch(1);
        ExecutorService executor1 = Executors.newSingleThreadExecutor();
        executor1.submit(() -> {
            settingsManager.insertSettings(defaultSettings);
            latch.countDown();
        });
        latch.await();
        executor1.shutdown();

        CountDownLatch latch2 = new CountDownLatch(1);
        settingsManager.getDefaultSettings(def -> {
            checkUpdatedSettings1 = def;
            latch2.countDown();
        });
        latch2.await();

        Log.d("SettingsManagerTest","AdoptionWeight before Update: " + checkUpdatedSettings1.getAdoptionWeight());

        CountDownLatch latch3 = new CountDownLatch(1);
        ExecutorService executor3 = Executors.newSingleThreadExecutor();
        executor3.submit(() -> {
            settingsManager.updateSettings(newDefaultSettings);
            latch3.countDown();
        });
        latch3.await();
        executor3.shutdown();

        //CountDownLatch latch4 = new CountDownLatch(1);
        settingsManager.getDefaultSettings(def2 -> {
            checkUpdatedSettings2 = def2;
            //latch4.countDown();
        });
        //latch4.await();

        int actualWeight = checkUpdatedSettings2.getAdoptionWeight();

        Log.d("SettingsManagerTest","AdoptionWeight after Update: " + actualWeight);
        assertEquals("AdoptionWeight after Update: ",1, actualWeight);

    }

}