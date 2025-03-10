package edu.gatech.seclass.jobcompare6300.ui;


import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.hasTextColor;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.not;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.rule.ActivityTestRule;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.manager.ComparisonManager;
import edu.gatech.seclass.jobcompare6300.manager.FakeComparisonManager;
import edu.gatech.seclass.jobcompare6300.model.Job;

@RunWith(AndroidJUnit4.class)
public class CompareResultActivityTest {

    @Rule
    public ActivityTestRule<CompareResultActivity> activityRule =
            new ActivityTestRule<>(CompareResultActivity.class, false, false);

    @Before
    public void setUp() {
        Intents.init();
    }

    @After
    public void tearDown() {
        Intents.release();
    }

    @Test
    public void testCompareResultUI_DisplaysCorrectly() {
        // Create an Intent with sample job data
        Intent intent = new Intent();
        intent.putExtra("job1", 1L);
        intent.putExtra("job2", 2L);
        intent.putExtra("job1Score", 85.0f);
        intent.putExtra("job2Score", 75.0f);

        // Launch activity with Intent
        activityRule.launchActivity(intent);

        onView(withId(R.id.job1_score)).check(matches(withText("85.0")));
        onView(withId(R.id.job2_score)).check(matches(withText("75.0")));

        onView(withId(R.id.job1_score)).check(matches(hasTextColor(R.color.black)));
        onView(withId(R.id.job2_score)).check(matches(not(hasTextColor(R.color.black))));
    }

    @Test
    public void testNavigation_CompareAgainButton() {
        Intent intent = new Intent();
        intent.putExtra("job1", 1L);
        intent.putExtra("job2", 2L);
        activityRule.launchActivity(intent);

        // click  "Compare Again" button
        onView(withId(R.id.btn_compare_again)).perform(click());

        //  it navigates to CompareJobsActivity
        intended(hasComponent(CompareJobsActivity.class.getName()));
    }

    @Test
    public void testNavigation_ReturnToMainMenuButton() {
        Intent intent = new Intent();
        intent.putExtra("job1", 1L);
        intent.putExtra("job2", 2L);
        activityRule.launchActivity(intent);

        // Click the "Return to Main Menu" button
        onView(withId(R.id.btn_return_main_menu)).perform(click());

        // Verify it navigates to MainActivity
        intended(hasComponent(MainActivity.class.getName()));
    }
}
