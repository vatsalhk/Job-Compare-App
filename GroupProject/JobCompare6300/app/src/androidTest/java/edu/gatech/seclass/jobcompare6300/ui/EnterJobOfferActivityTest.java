package edu.gatech.seclass.jobcompare6300.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isEnabled;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.hamcrest.CoreMatchers.not;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import android.content.Context;
import android.util.Log;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.intent.rule.IntentsRule;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.manager.JobManager;
import edu.gatech.seclass.jobcompare6300.model.Job;

@RunWith(AndroidJUnit4.class)
public class EnterJobOfferActivityTest {
    @Rule
    public IntentsRule intentsRule = new IntentsRule();

    @Rule
    public ActivityScenarioRule<EnterJobOfferActivity> activityRule =
            new ActivityScenarioRule<>(EnterJobOfferActivity.class);

    private Context context;
    private JobManager jobManager;
    private Job job;


    @Before
    public void before() {
        context = ApplicationProvider.getApplicationContext();
        jobManager = JobManager.getInstance(context);
        job = new Job();
    }


    /*
    Test all UI component renders as expected
     */
    @Test
    public void testActivityIsDisplayed() {
        //verify all form fields are rendered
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
        onView(withId(R.id.btn_another_offer)).check(matches(isDisplayed()));
        onView(withId(R.id.btn_compare)).check(matches(isDisplayed()));

        Log.d("EnterJobOfferActivityTest","Pass: testActivityIsDisplayed");
    }


    /*
    Test cancel button click
     */
    @Test
    public void testCancelButton() {
        onView(withId(R.id.btn_cancel)).perform(click());

        // Check application is redirected to Main Activity
        intended(hasComponent(MainActivity.class.getName()));
        onView(withText("Job Comparison App")).check(matches(isDisplayed()));

        Log.d("EnterJobOfferActivityTest","Pass: testCancelButton");
    }


    /*
    IT-4: Test Job offer save
    Purpose: Check save job offers functions as expected.
     */
    @Test
    public void testSaveButton() {
        onView(withId(R.id.title)).perform(typeText("Software Engineer"));
        onView(withId(R.id.company)).perform(typeText("Paycom"));
        onView(withId(R.id.location)).perform(typeText("Dallas, TX"));
        onView(withId(R.id.cost_of_living)).perform(typeText("124"));
        onView(withId(R.id.salary)).perform(typeText("134000"));
        onView(withId(R.id.bonus)).perform(typeText("7500"));
        onView(withId(R.id.tuition_reimbursement)).perform(typeText("3000"));
        onView(withId(R.id.health_insurance)).perform(typeText("698"));
        onView(withId(R.id.employee_discount)).perform(typeText("9500"));
        onView(withId(R.id.child_adoption)).perform(typeText("12000"));

        onView(withId(R.id.btn_save)).perform(click());

        // Check inserted job is being retrieved
        jobManager.getAllJobs((listOfJobs) -> {
            int insertedJobID = listOfJobs.size()-1;
            Job insertedJob = listOfJobs.get(insertedJobID);
            assertEquals("Paycom",insertedJob.getCompany());
            assertEquals("Software Engineer",insertedJob.getTitle());
        });

        Log.d("EnterJobOfferActivityTest","Pass: testSaveButton");
    }


    /*
    Test for Add another job button click and functionality
     */
    @Test
    public void testAddAnotherJobButton() {
        onView(withId(R.id.title)).perform(typeText("Software Tester"));
        onView(withId(R.id.company)).perform(typeText("Meta"));
        onView(withId(R.id.location)).perform(typeText("Dallas, TX"));
        onView(withId(R.id.cost_of_living)).perform(typeText("124"));
        onView(withId(R.id.salary)).perform(typeText("134000"));
        onView(withId(R.id.bonus)).perform(typeText("7500"));
        onView(withId(R.id.tuition_reimbursement)).perform(typeText("3000"));
        onView(withId(R.id.health_insurance)).perform(typeText("698"));
        onView(withId(R.id.employee_discount)).perform(typeText("9500"));
        onView(withId(R.id.child_adoption)).perform(typeText("12000"));

        onView(withId(R.id.btn_another_offer)).perform(click());

        // Check inserted job is being retrieved
//        jobManager.getAllJobs((listOfJobs) -> {
//            int insertedJobID = listOfJobs.size()-1;
//            Job insertedJob = listOfJobs.get(insertedJobID);
//            assertEquals("Meta",insertedJob.getCompany());
//            assertEquals("Software Tester",insertedJob.getTitle());
//        });

        // Verify all form field values are cleared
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

        Log.d("EnterJobOfferActivityTest","Pass: testAddAnotherJobButton");
    }


    /*
    Test for Compare ith current job offer button is disabled for first time user or if current job does not exist
     */
    @Test
    public void testCompareWithCurrentJobsButtonDisabled() {
        //Retrieve and then delete current job to simulate scenario
        jobManager.getCurrentJob((currentJob) -> {
            jobManager.deleteJob(currentJob, (rowAffected) -> {
                assertEquals("Current job deleted",Integer.valueOf(1),rowAffected);
            });
        });

        activityRule.getScenario().recreate();

        onView(withId(R.id.btn_compare))
                .check(matches(isDisplayed()))
                .check(matches(not(isEnabled())));

        Log.d("EnterJobOfferActivityTest","Pass: testCompareWithCurrentJobsButtonDisabled");
    }


    /*
    Test Compare with current job button is enabled if current job exits for local user.
     */
    @Test
    public void testCompareWithCurrentJobsButtonEnabled() {
        // Add current job to enable Compare Button
        job.setCurrentJob(true);

        jobManager.insertJob(job, (id) -> {
            assertTrue("Current job inserted successfully.",id>-1);
        });

        activityRule.getScenario().recreate();

        onView(withId(R.id.btn_compare))
                .check(matches(isDisplayed()))
                .check(matches(isEnabled()));

        Log.d("EnterJobOfferActivityTest","Pass: testCompareWithCurrentJobsButtonEnabled");
    }


    /*
    Test for Compare with current job button click and functionality
     */
    @Test
    public void testCompareWithCurrentJobsButton() {
        // Adding current job to test compare functionality.
        job.setCurrentJob(true);

        jobManager.insertJob(job);

        activityRule.getScenario().recreate();

        onView(withId(R.id.title)).perform(typeText("Social Media Marketer"));
        onView(withId(R.id.company)).perform(typeText("Nike"));
        onView(withId(R.id.location)).perform(typeText("Dallas, TX"));
        onView(withId(R.id.cost_of_living)).perform(typeText("124"));
        onView(withId(R.id.salary)).perform(typeText("134000"));
        onView(withId(R.id.bonus)).perform(typeText("7500"));
        onView(withId(R.id.tuition_reimbursement)).perform(typeText("3000"));
        onView(withId(R.id.health_insurance)).perform(typeText("698"));
        onView(withId(R.id.employee_discount)).perform(typeText("9500"));
        onView(withId(R.id.child_adoption)).perform(typeText("12000"));

        onView(withId(R.id.btn_compare)).perform(click());

        // Check compare function first insert job offer correctly
        jobManager.getAllJobs((listOfJobs) -> {
            int insertedJobID = listOfJobs.size()-1;
            Job insertedJob = listOfJobs.get(insertedJobID);
            assertEquals("Nike",insertedJob.getCompany());
            assertEquals("Social Media Marketer",insertedJob.getTitle());
        });

        // Check application flow directed to Compare Results page
        intended(hasComponent(CompareResultActivity.class.getName()));
        onView(withText("Job Comparison Results")).check(matches(isDisplayed()));

        Log.d("EnterJobOfferActivityTest","Pass: testCompareWithCurrentJobsButton");
    }
}
