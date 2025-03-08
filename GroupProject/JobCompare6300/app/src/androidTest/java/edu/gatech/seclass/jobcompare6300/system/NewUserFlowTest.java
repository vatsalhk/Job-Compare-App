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
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.CoreMatchers.anything;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import androidx.test.espresso.IdlingRegistry;
import androidx.test.espresso.IdlingResource; // idlingResource test to increase test stability

import android.app.Activity;


import androidx.test.runner.lifecycle.ActivityLifecycleMonitorRegistry;
import androidx.test.runner.lifecycle.Stage;
import androidx.test.platform.app.InstrumentationRegistry;

import androidx.test.espresso.intent.rule.IntentsRule;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;


import org.junit.After;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import android.widget.ListView;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.ui.CompareJobsActivity;
import edu.gatech.seclass.jobcompare6300.ui.CompareResultActivityTest;
import edu.gatech.seclass.jobcompare6300.ui.MainActivity;


@RunWith(AndroidJUnit4.class)
public class NewUserFlowTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Rule
    public IntentsRule intentsRule = new IntentsRule();

    private IdlingResource listViewIdlingResource;

    @After
    public void tearDown() {
        if (listViewIdlingResource != null) {
            IdlingRegistry.getInstance().unregister(listViewIdlingResource);
        }
    }

    /**
     * Custom IdlingResource that waits until the ListView's adapter has at least one item.
     */
    public static class ListViewIdlingResource implements IdlingResource {

        private final ListView listView;
        private ResourceCallback callback;

        public ListViewIdlingResource(ListView listView) {
            this.listView = listView;
        }

        @Override
        public String getName() {
            return ListViewIdlingResource.class.getName();
        }

        @Override
        public boolean isIdleNow() {
            boolean idle = listView.getAdapter() != null && listView.getAdapter().getCount() > 0;
            if (idle && callback != null) {
                callback.onTransitionToIdle();
            }
            return idle;
        }

        @Override
        public void registerIdleTransitionCallback(ResourceCallback callback) {
            this.callback = callback;
        }
    }


    @Test
    public void testNewUserFlow_AddJobOfferAndCompare() throws Exception {
        // 1. (MainActivity is launched)

        // 2: navigate to "Enter Job Offer"
        onView(withId(R.id.btn_enter_job_offer)).perform(click());

        // 3: fill job offer details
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


        // tap "Save" in EnterJobOfferActivity.
        onView(withId(R.id.btn_save)).perform(click());

        // 4. allow 5s to react.
        Thread.sleep(5000);

        // 5 : main menu --> tap "Compare Jobs" button
        onView(withId(R.id.btn_compare_job_offers)).perform(click());

        // --- New bug test  Ensure CompareJobsActivity is launched.
        final Activity[] currentActivity = new Activity[1];
        InstrumentationRegistry.getInstrumentation().runOnMainSync(() -> {
            for (Activity activity : ActivityLifecycleMonitorRegistry.getInstance().getActivitiesInStage(Stage.RESUMED)) {
                currentActivity[0] = activity;
                break;
            }
        });
        assertNotNull("No resumed activity found", currentActivity[0]);
        assertTrue("Expected CompareJobsActivity", currentActivity[0] instanceof CompareJobsActivity);


        // 6: In CompareJobsActivity, wait for the job offers list to be populated.
        // Register IdlingResource to improve test stability
        // activityRule.getScenario().onActivity(activity -> {
        // ListView listView = activity.findViewById(R.id.job_offers_list);
        //    listViewIdlingResource = new ListViewIdlingResource(listView);
        //    IdlingRegistry.getInstance().register(listViewIdlingResource);
        //});


        // in CompareJobsActivity, verify the job offers list is displayed.
        onView(withId(R.id.job_offers_list)).check(matches(isDisplayed()));


        // 7: select exactly two jobs.
        onData(anything()).inAdapterView(withId(R.id.job_offers_list)).atPosition(0).perform(click());
        onData(anything()).inAdapterView(withId(R.id.job_offers_list)).atPosition(1).perform(click());

        // 8: tap the "Compare" button.
        onView(withId(R.id.btn_compare)).perform(click());

        // 8: verify that CompareResultActivity is launched.
        intended(hasComponent(CompareResultActivityTest.class.getName()));
    }
}