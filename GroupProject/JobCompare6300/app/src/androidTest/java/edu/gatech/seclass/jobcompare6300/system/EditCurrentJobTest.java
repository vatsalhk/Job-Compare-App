package edu.gatech.seclass.jobcompare6300.system;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.util.Log;

import androidx.test.espresso.intent.rule.IntentsRule;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.ui.MainActivity;

@RunWith(AndroidJUnit4.class)
public class EditCurrentJobTest {
    @Rule
    public IntentsRule intentsRule = new IntentsRule();

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    /*
    ST-2 Edit Existing Job and Confirm Changes
    Purpose: Ensure that updates to an existing job are reflected
     */
    @Test
    public void testEditCurrentJob() {
        // Main App Activity is lunched.

        // Click on Edit Current Job button
        onView(withId(R.id.btn_edit_current_job)).perform(click());

        // Filling current job details
        onView(withId(R.id.title)).perform(typeText("Database Administrator"));
        onView(withId(R.id.company)).perform(typeText("Oracle"));
        onView(withId(R.id.location)).perform(typeText("Dallas, TX"));
        onView(withId(R.id.cost_of_living)).perform(typeText("124"));
        onView(withId(R.id.salary)).perform(typeText("134000"));
        onView(withId(R.id.bonus)).perform(typeText("7500"));
        onView(withId(R.id.tuition_reimbursement)).perform(typeText("3000"));
        onView(withId(R.id.health_insurance)).perform(typeText("698"));
        onView(withId(R.id.employee_discount)).perform(typeText("9500"));
        onView(withId(R.id.child_adoption)).perform(typeText("12000"));

        // Click save button
        onView(withId(R.id.btn_save)).perform(click());

        // Click on Edit Current Job button again to verified saved details
        onView(withId(R.id.btn_edit_current_job)).perform(click());

        // Verify Saved details
        onView(withId(R.id.title)).check(matches(withText("Database Administrator")));
        onView(withId(R.id.company)).check(matches(withText("Oracle")));
        onView(withId(R.id.location)).check(matches(withText("Dallas, TX")));
        onView(withId(R.id.cost_of_living)).check(matches(withText("124.0")));
        onView(withId(R.id.salary)).check(matches(withText("134000.0")));
        onView(withId(R.id.bonus)).check(matches(withText("7500.0")));
        onView(withId(R.id.tuition_reimbursement)).check(matches(withText("3000.0")));
        onView(withId(R.id.health_insurance)).check(matches(withText("698.0")));
        onView(withId(R.id.employee_discount)).check(matches(withText("9500.0")));
        onView(withId(R.id.child_adoption)).check(matches(withText("12000.0")));

        Log.d("EditCurrentJobTest","Pass: testEditCurrentJob");
    }
}
