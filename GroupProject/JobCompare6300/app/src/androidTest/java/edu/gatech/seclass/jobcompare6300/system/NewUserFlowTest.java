package edu.gatech.seclass.jobcompare6300.system;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static org.hamcrest.CoreMatchers.anything;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.espresso.intent.rule.IntentsRule;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.ui.CompareJobsActivity;
import edu.gatech.seclass.jobcompare6300.ui.CompareResultActivity;
import edu.gatech.seclass.jobcompare6300.ui.MainActivity;

/***
 *  ST-1 system test, new user flow. split workflow into 2 tests for stability.
 * */

@RunWith(AndroidJUnit4.class)
public class NewUserFlowTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Rule
    public IntentsRule intentsRule = new IntentsRule();

    /**  Test 1: Add a Job Offer Successfully */
    @Test
    public void testAddJobOffer() {
        // 1. Navigate to "Enter Job Offer"
        onView(withId(R.id.btn_enter_job_offer)).check(matches(isDisplayed())).perform(click());

        // 2. Fill in job offer details
        onView(withId(R.id.title)).perform(replaceText("Job Offer Test Title"));
        onView(withId(R.id.company)).perform(replaceText("Test Company"));
        onView(withId(R.id.location)).perform(replaceText("MTV, CA"));
        onView(withId(R.id.cost_of_living)).perform(replaceText("100"));
        onView(withId(R.id.salary)).perform(replaceText("100000"));
        onView(withId(R.id.bonus)).perform(replaceText("2000"));
        onView(withId(R.id.tuition_reimbursement)).perform(replaceText("500"));
        onView(withId(R.id.health_insurance)).perform(replaceText("300"));
        onView(withId(R.id.employee_discount)).perform(replaceText("100"));
        onView(withId(R.id.child_adoption)).perform(replaceText("100"));

        // 3. Tap "Save"
        onView(withId(R.id.btn_save))
                .check(matches(isDisplayed()))
                .perform(click());

        // 4. Ensure we return to MainActivity
        onView(withId(R.id.btn_compare_job_offers))
                .check(matches(isDisplayed()));
    }

    /**  Test 2: Compare Jobs */
    @Test
    public void testCompareJobs() {
        // 1. click "Compare Jobs"
        onView(withId(R.id.btn_compare_job_offers)).check(matches(isDisplayed())).perform(click());

        // 2. verify the job offers list is displayed
        onView(withId(R.id.job_offers_list)).check(matches(isDisplayed()));

        // 3. select two jobs to compare
        onData(anything()).inAdapterView(withId(R.id.job_offers_list)).atPosition(0)
                .check(matches(isDisplayed()))
                .perform(click());

        onData(anything()).inAdapterView(withId(R.id.job_offers_list)).atPosition(1)
                .check(matches(isDisplayed()))
                .perform(click());

        // 4. click compare
        onView(withId(R.id.btn_compare)).check(matches(isDisplayed())).perform(click());

        // 5. Verify that CompareResultActivity is launched
        intended(hasComponent(CompareResultActivity.class.getName()));
    }
}