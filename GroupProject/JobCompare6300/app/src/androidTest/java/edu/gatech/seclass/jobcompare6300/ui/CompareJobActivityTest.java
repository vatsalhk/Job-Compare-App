package edu.gatech.seclass.jobcompare6300.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isEnabled;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.junit.Assert.assertTrue;

import static org.hamcrest.CoreMatchers.instanceOf;
import static org.hamcrest.CoreMatchers.not;

import android.content.Context;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.intent.rule.IntentsRule;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.manager.ComparisonManager;
import edu.gatech.seclass.jobcompare6300.manager.FakeComparisonManager;
import edu.gatech.seclass.jobcompare6300.model.Job;

public class CompareJobActivityTest {
    @Rule
    public IntentsRule intentsRule = new IntentsRule();
    @Rule
    public ActivityScenarioRule<CompareJobsActivity> activityRule =
            new ActivityScenarioRule<>(CompareJobsActivity.class);
    private FakeComparisonManager fakeComparisonManager;

    @Before
    public void setUp() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        fakeComparisonManager = new FakeComparisonManager(context);
        try {
            java.lang.reflect.Field instanceField = ComparisonManager.class.getDeclaredField("instance");
            instanceField.setAccessible(true);
            instanceField.set(null, fakeComparisonManager);
        } catch (Exception e) {
            throw new RuntimeException("Failed to inject FakeComparisonManager", e);
        }
    }

    //Test: Job Offer List view; Cancel Button, Compare to launch CompareResultsActivity
    @Test
    public void testJobOffersListDisplayed() {
        onView(withId(R.id.job_offers_list)).check(matches(isDisplayed()));
    }

    @Test
    public void testCancelButton() {
        onView(withId(R.id.btn_cancel)).perform(click());
        // Verify that an intent is fired to launch MainActivity.
        intended(hasComponent(MainActivity.class.getName()));
    }

    @Test
    public void testCompareButtonNegativeTest() {
        onView(withId(R.id.btn_compare)).perform(click());
        try {
            Thread.sleep(2000); // wait 2 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // verify that a Toast with the expected message is shown.
        onView(withText("Please select exactly 2 jobs for comparison"))
                .inRoot(new ToastMatcher())
                .check(matches(isDisplayed()));
    }

    @Test
    public void testCompareButtonLaunchesResultActivity() {
        // The onData() matcher will target items in the adapter that are of type Job.
        onData(instanceOf(Job.class)).atPosition(0).perform(click());
        onData(instanceOf(Job.class)).atPosition(1).perform(click());

        onView(withId(R.id.btn_compare)).perform(click());
        // verify that  CompareResultActivity can be launched
        intended(hasComponent(CompareResultActivity.class.getName()));
    }






}
