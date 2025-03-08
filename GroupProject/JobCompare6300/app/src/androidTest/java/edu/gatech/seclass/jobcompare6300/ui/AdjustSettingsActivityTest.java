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
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNotNull;

import android.content.Context;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.intent.rule.IntentsRule;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.uiautomator.By;
import androidx.test.uiautomator.UiDevice;
import androidx.test.uiautomator.UiObject2;
import androidx.test.uiautomator.Until;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.manager.SettingsManager;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import edu.gatech.seclass.jobcompare6300.manager.FakeSettingsManager;

// verify key ui component are displayed, simulates changes in seekbar, test click and cancel
// use UiAutomator to detect the transient UI elements (toast)

@RunWith(AndroidJUnit4.class)
public class AdjustSettingsActivityTest {

    @Rule
    public IntentsRule intentsRule = new IntentsRule();
    @Rule
    public ActivityScenarioRule<AdjustSettingsActivity> activityRule =
            new ActivityScenarioRule<>(AdjustSettingsActivity.class);
    private FakeSettingsManager fakeSettingsManager;

    @Before
    public void setUp() {
        // obtain a context from the test environment
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        FakeSettingsManager fakeSettingsManager = new FakeSettingsManager(context);
        SettingsManager.setInstanceForTesting(fakeSettingsManager);
    }


    @Test
    public void testUIComponentsAreDisplayed() {
        // Verify key UI components are visible
        onView(withId(R.id.salary_weight)).check(matches(isDisplayed()));
        onView(withId(R.id.bonus_weight)).check(matches(isDisplayed()));
        onView(withId(R.id.tuition_weight)).check(matches(isDisplayed()));
        onView(withId(R.id.health_weight)).check(matches(isDisplayed()));
        onView(withId(R.id.discount_weight)).check(matches(isDisplayed()));
        onView(withId(R.id.adoption_weight)).check(matches(isDisplayed()));
        onView(withId(R.id.btn_save_settings)).check(matches(isDisplayed()));
        onView(withId(R.id.btn_cancel_settings)).check(matches(isDisplayed()));
    }

    @Test
    public void testSeekBarValueUpdateTextView() {
        int testProgress = 60;
        // Set the salary SeekBar progress using our custom ViewAction
        onView(withId(R.id.salary_weight)).perform(new SetSeekBarProgressAction(testProgress));
        // Verify that the corresponding TextView displays the updated progress.
        onView(withId(R.id.salary_value)).check(matches(withText("Weight: " + testProgress)));
    }


    @Test
    public void testCancelButton() {
        onView(withId(R.id.btn_cancel_settings)).perform(click());
        intended(hasComponent(MainActivity.class.getName()));
    }

    @Test
    public void testSaveButton() {
        // adjust a SeekBar value if needed
        int testProgress = 60;
        onView(withId(R.id.salary_weight)).perform(new SetSeekBarProgressAction(testProgress));
        // click the Save button
        onView(withId(R.id.btn_save_settings)).perform(click());
        // check Toast message
        onView(withText("Settings saved successfully!"))
                .inRoot(new ToastMatcher())
                .check(matches(isDisplayed()));

    }

}


