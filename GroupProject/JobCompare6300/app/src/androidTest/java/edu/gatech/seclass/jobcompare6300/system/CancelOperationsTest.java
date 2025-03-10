package edu.gatech.seclass.jobcompare6300.system;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.junit.Assert.assertEquals;

import android.content.Context;
import android.util.Log;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.intent.rule.IntentsRule;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.manager.JobManager;
import edu.gatech.seclass.jobcompare6300.manager.SettingsManager;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.ui.MainActivity;
import edu.gatech.seclass.jobcompare6300.ui.SetSeekBarProgressAction;

@RunWith(AndroidJUnit4.class)
public class CancelOperationsTest {

    private JobManager jobManager;
    private SettingsManager settingsManager;

    @Rule
    public IntentsRule intentsRule = new IntentsRule();

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void before() {
        Context context = ApplicationProvider.getApplicationContext();

        jobManager = JobManager.getInstance(context);
        settingsManager = SettingsManager.getInstance(context);
    }


    /*
    ST-4: Cancel Operations on Edit Job Offer Page and Return to Main
    Purpose: Ensure that canceling an operation returns the user to the Main Menu without saving changes
     */
    @Test
    public void testCancelForEditCurrentJob() throws ExecutionException, InterruptedException {
        CompletableFuture<Job> futureCurrentJob = new CompletableFuture<>();
        jobManager.getCurrentJob(retrievedCurrentJob -> {
            futureCurrentJob.complete(retrievedCurrentJob);
        });
        Job currentJob = futureCurrentJob.get();

        // Main App Activity is lunched.

        // Click on Edit Current Job button
        onView(withId(R.id.btn_edit_current_job)).perform(click());

        // Filling current job details
        onView(withId(R.id.title)).perform(typeText("System Admin"));
        onView(withId(R.id.company)).perform(typeText("HP Enterprise"));
        onView(withId(R.id.location)).perform(typeText("Dallas, TX"));
        onView(withId(R.id.cost_of_living)).perform(typeText("124"));
        onView(withId(R.id.salary)).perform(typeText("134000"));
        onView(withId(R.id.bonus)).perform(typeText("7500"));
        onView(withId(R.id.tuition_reimbursement)).perform(typeText("3000"));
        onView(withId(R.id.health_insurance)).perform(typeText("698"));
        onView(withId(R.id.employee_discount)).perform(typeText("9500"));
        onView(withId(R.id.child_adoption)).perform(typeText("12000"));

        // Click cancel button
        onView(withId(R.id.btn_cancel)).perform(click());

        // Check application redirected to Main Activity
        onView(withText("Job Comparison App")).check(matches(isDisplayed()));

        jobManager.getCurrentJob(reteievedCurrentJob -> {
            assertEquals(reteievedCurrentJob, currentJob);
        });

        Log.d("CancelOperationsTest", "Pass: testCancelForEditCurrentJob");
    }


    /*
    ST-4: Cancel Operations on Enter Job Offer page and Return to Main
    Purpose: Ensure that canceling an operation returns the user to the Main Menu without saving changes
     */
    @Test
    public void testCancelForEnterJobOffer() throws ExecutionException, InterruptedException {
        CompletableFuture<List<Job>> futureJobs = new CompletableFuture<>();
        jobManager.getAllJobs(retrievedJobs -> {
            futureJobs.complete(retrievedJobs);
        });
        List<Job> jobs = futureJobs.get();

        // Main App Activity is lunched.

        // Click on Enter Job Offer button
        onView(withId(R.id.btn_enter_job_offer)).perform(click());

        // Filling job offer details
        onView(withId(R.id.title)).perform(typeText("System Admin"));
        onView(withId(R.id.company)).perform(typeText("HP Enterprise"));
        onView(withId(R.id.location)).perform(typeText("Dallas, TX"));
        onView(withId(R.id.cost_of_living)).perform(typeText("124"));
        onView(withId(R.id.salary)).perform(typeText("134000"));
        onView(withId(R.id.bonus)).perform(typeText("7500"));
        onView(withId(R.id.tuition_reimbursement)).perform(typeText("3000"));
        onView(withId(R.id.health_insurance)).perform(typeText("698"));
        onView(withId(R.id.employee_discount)).perform(typeText("9500"));
        onView(withId(R.id.child_adoption)).perform(typeText("12000"));

        // Click cancel button
        onView(withId(R.id.btn_cancel)).perform(click());

        // Check application redirected to Main Activity
        onView(withText("Job Comparison App")).check(matches(isDisplayed()));

        jobManager.getAllJobs(retrievedJobs -> {
            assertEquals(retrievedJobs.size(), jobs.size());
        });

        Log.d("CancelOperationsTest", "Pass: testCancelForEnterJobOffer");
    }


    /*
    ST-4: Cancel Operations on Adjust Settings page and Return to Main
    Purpose: Ensure that canceling an operation returns the user to the Main Menu without saving changes
     */
    @Test
    public void testCancelAdjustSettings() throws ExecutionException, InterruptedException {
        CompletableFuture<ComparisonSettings> futureSettings = new CompletableFuture<>();
        settingsManager.getDefaultSettings(retrievedSettings -> {
            futureSettings.complete(retrievedSettings);
        });
        ComparisonSettings settings = futureSettings.get();

        // Main App Activity is lunched.

        // Click on Adjust Settings button
        onView(withId(R.id.btn_settings)).perform(click());

        // Filling current job details
        onView(withId(R.id.salary_weight)).perform(new SetSeekBarProgressAction(7));
        onView(withId(R.id.bonus_weight)).perform(new SetSeekBarProgressAction(5));
        onView(withId(R.id.tuition_weight)).perform(new SetSeekBarProgressAction(8));
        onView(withId(R.id.health_weight)).perform(new SetSeekBarProgressAction(2));
        onView(withId(R.id.discount_weight)).perform(new SetSeekBarProgressAction(6));
        onView(withId(R.id.adoption_weight)).perform(new SetSeekBarProgressAction(1));

        // Click cancel button
        onView(withId(R.id.btn_cancel_settings)).perform(click());

        // Check application redirected to Main Activity
        onView(withText("Job Comparison App")).check(matches(isDisplayed()));

        settingsManager.getDefaultSettings(retrievedSettings -> {
            assertEquals(retrievedSettings.getHealthInsuranceWeight(), settings.getHealthInsuranceWeight());
        });

        Log.d("CancelOperationsTest", "Pass: testCancelAdjustSettings");
    }
}
