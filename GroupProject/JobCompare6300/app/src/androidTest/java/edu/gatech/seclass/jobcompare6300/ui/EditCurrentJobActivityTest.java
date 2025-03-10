package edu.gatech.seclass.jobcompare6300.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import android.content.Context;
import android.util.Log;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.intent.rule.IntentsRule;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.manager.JobManager;

@RunWith(AndroidJUnit4.class)
public class EditCurrentJobActivityTest {

    @Rule
    public IntentsRule intentsRule = new IntentsRule();

    @Rule
    public ActivityScenarioRule<EditCurrentJobActivity> activityRule =
            new ActivityScenarioRule<>(EditCurrentJobActivity.class);


    /*
    Test all UI component renders as expected
     */
    @Test
    public void testActivityIsDisplayed() {
        //verify all form components are rendered
        onView(withId(R.id.title)).check(matches(isDisplayed()));
        onView(withId(R.id.company)).check(matches(isDisplayed()));
        onView(withId(R.id.location)).check(matches(isDisplayed()));
        onView(withId(R.id.cost_of_living)).check(matches(isDisplayed()));
        onView(withId(R.id.salary)).check(matches(isDisplayed()));
        onView(withId(R.id.bonus)).check(matches(isDisplayed()));
        onView(withId(R.id.tuition_reimbursement)).check(matches(isDisplayed()));
        onView(withId(R.id.health_insurance)).check(matches(isDisplayed()));
        onView(withId(R.id.employee_discount)).check(matches(isDisplayed()));
        onView(withId(R.id.child_adoption)).check(matches(isDisplayed()));

        //verify all buttons are rendered
        onView(withId(R.id.btn_save)).check(matches(isDisplayed()));
        onView(withId(R.id.btn_cancel)).check(matches(isDisplayed()));
        onView(withId(R.id.btn_clear)).check(matches(isDisplayed()));

        Log.d("EditCurrentJobActivityTest","Pass: testActivityIsDisplayed");
    }


    /*
    Test cancel button click
     */
    @Test
    public void testCancelButton() {
        onView(withId(R.id.btn_cancel)).perform(click());

        // Check application redirected to Main Activity
        intended(hasComponent(MainActivity.class.getName()));
        onView(withText("Job Comparison App")).check(matches(isDisplayed()));

        Log.d("EditCurrentJobActivityTest","Pass: testCancelButton");
    }


    /*
    Test clear button click
     */
    @Test
    public void testClearButton() {
        onView(withId(R.id.title)).perform(typeText("Software Developer"));
        onView(withId(R.id.company)).perform(typeText("Paycom"));
        onView(withId(R.id.location)).perform(typeText("Dallas, TX"));
        onView(withId(R.id.cost_of_living)).perform(typeText("124"));
        onView(withId(R.id.salary)).perform(typeText("134000"));
        onView(withId(R.id.bonus)).perform(typeText("7500"));
        onView(withId(R.id.tuition_reimbursement)).perform(typeText("3000"));
        onView(withId(R.id.health_insurance)).perform(typeText("698"));
        onView(withId(R.id.employee_discount)).perform(typeText("9500"));
        onView(withId(R.id.child_adoption)).perform(typeText("12000"));

        onView(withId(R.id.btn_clear)).perform(click());

        // Check all form field values are cleared
        onView(withId(R.id.title)).check(matches(withText("")));
        onView(withId(R.id.company)).check(matches(withText("")));
        onView(withId(R.id.location)).check(matches(withText("")));
        onView(withId(R.id.cost_of_living)).check(matches(withText("")));
        onView(withId(R.id.salary)).check(matches(withText("")));
        onView(withId(R.id.bonus)).check(matches(withText("")));
        onView(withId(R.id.tuition_reimbursement)).check(matches(withText("")));
        onView(withId(R.id.health_insurance)).check(matches(withText("")));
        onView(withId(R.id.employee_discount)).check(matches(withText("")));
        onView(withId(R.id.child_adoption)).check(matches(withText("")));

        Log.d("EditCurrentJobActivityTest","Pass: testClearButton");
    }


    /*
    IT-4: Test Current Job activity functionality
    Purpose: Check save current job functions as expected
     */
    @Test
    public void testSaveButton() {
        onView(withId(R.id.title)).perform(typeText("Cloud Engineer"));
        onView(withId(R.id.company)).perform(typeText("Google Cloud"));
        onView(withId(R.id.location)).perform(typeText("Dallas, TX"));
        onView(withId(R.id.cost_of_living)).perform(typeText("124"));
        onView(withId(R.id.salary)).perform(typeText("134000"));
        onView(withId(R.id.bonus)).perform(typeText("7500"));
        onView(withId(R.id.tuition_reimbursement)).perform(typeText("3000"));
        onView(withId(R.id.health_insurance)).perform(typeText("698"));
        onView(withId(R.id.employee_discount)).perform(typeText("9500"));
        onView(withId(R.id.child_adoption)).perform(typeText("12000"));

        onView(withId(R.id.btn_save)).perform(click());

        // Check updated current job is being retrieved
        Context context = ApplicationProvider.getApplicationContext();
        JobManager jobManager = JobManager.getInstance(context);

        jobManager.getCurrentJob((currentJob) -> {
            assertNotNull("Current job saved successfully.",currentJob);
            assertEquals("Google Cloud",currentJob.getCompany());
            assertEquals("Cloud Engineer",currentJob.getTitle());
        });

        Log.d("EditCurrentJobActivityTest","Pass: testSaveButton");
    }
}
