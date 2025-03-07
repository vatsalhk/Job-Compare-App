package edu.gatech.seclass.jobcompare6300.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isEnabled;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.hamcrest.CoreMatchers.not;

import android.content.Context;
import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.intent.rule.IntentsRule;
import androidx.test.espresso.intent.rule.IntentsTestRule;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.manager.ComparisonManager;
import edu.gatech.seclass.jobcompare6300.manager.FakeComparisonManager;

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public IntentsRule intentsRule = new IntentsRule();

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    private FakeComparisonManager fakeComparisonManager;

    @Before
    public void setUp() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();

        fakeComparisonManager = new FakeComparisonManager(context);
        ComparisonManager.setInstanceForTesting(fakeComparisonManager);

    }

    @Test
    public void testActivityIsDisplayed() {
        // verify that the main activity is displayed
        onView(withId(R.id.btn_edit_current_job)).check(matches(isDisplayed()));
        onView(withId(R.id.btn_enter_job_offer)).check(matches(isDisplayed()));
        onView(withId(R.id.btn_settings)).check(matches(isDisplayed()));
        onView(withId(R.id.btn_compare_job_offers)).check(matches(isDisplayed()));
    }

    @Test
    public void testEditCurrentJobButton() {
        onView(withId(R.id.btn_edit_current_job)).perform(click());

        intended(hasComponent(EditCurrentJobActivity.class.getName()));
        onView(withText("Enter Current Job Details")).check(matches(isDisplayed()));
    }

    @Test
    public void testEnterJobOfferButton() {
        onView(withId(R.id.btn_enter_job_offer)).perform(click());

        intended(hasComponent(EnterJobOfferActivity.class.getName()));
        onView(withText("Enter Job Offer Details")).check(matches(isDisplayed()));
    }

    @Test
    public void testSettingsButton() {
        onView(withId(R.id.btn_settings)).perform(click());

        intended(hasComponent(AdjustSettingsActivity.class.getName()));
        onView(withText("Settings")).check(matches(isDisplayed()));
    }
    
    @Test
    public void testCompareJobsButtonEnabled() {
        fakeComparisonManager.setCompareAvailable(true);

        activityRule.getScenario().recreate();

        onView(withId(R.id.btn_compare_job_offers))
                .check(matches(isDisplayed()))
                .check(matches(isEnabled()));
        onView(withId(R.id.btn_compare_job_offers)).perform(click());
        intended(hasComponent(CompareJobsActivity.class.getName()));
        onView(withText("View Job Offers")).check(matches(isDisplayed()));
    }

    @Test
    public void testCompareJobsButtonDisabled() {
        fakeComparisonManager.setCompareAvailable(false);

        activityRule.getScenario().recreate();

        onView(withId(R.id.btn_compare_job_offers))
                .check(matches(isDisplayed()))
                .check(matches(not(isEnabled())));

//        onView(withText("Please enter your current job first!"))
//                .inRoot(new ToastMatcher())
//                .check(matches(isDisplayed()));
    }
}
