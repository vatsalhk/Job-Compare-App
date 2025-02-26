package edu.gatech.seclass.jobcompare6300.ui;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.data.AppDatabase;
import edu.gatech.seclass.jobcompare6300.data.JobDao;
import edu.gatech.seclass.jobcompare6300.data.SettingsDao;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;
import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.model.JobOffer;

/**
 * Activity to test database operations.
 */
public class TestDatabaseActivity extends AppCompatActivity {
    private static final String TAG = "TestDatabaseActivity";

    private JobDao jobDao;
    private Button insertJobBtn, insertOfferBtn, queryJobsBtn, queryOffersBtn, insertSettingsBtn, querySettingsBtn;

    private SettingsDao settingsDao;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test_database);

        // init database
        AppDatabase db = AppDatabase.getInstance(this);
        jobDao = db.jobDao();
        settingsDao = db.settingsDao();

        // init buttons
        insertJobBtn = findViewById(R.id.insert_job);
        insertOfferBtn = findViewById(R.id.insert_offer);
        queryJobsBtn = findViewById(R.id.query_jobs);
        queryOffersBtn = findViewById(R.id.query_offers);
        insertSettingsBtn = findViewById(R.id.insert_settings);
        querySettingsBtn = findViewById(R.id.query_settings);


        // insert Job
        insertJobBtn.setOnClickListener(view -> insertJob());

        // insert JobOffer
        insertOfferBtn.setOnClickListener(view -> insertJobOffer());

        // query all Jobs
        queryJobsBtn.setOnClickListener(view -> queryJobs());

        // query all JobOffers
        queryOffersBtn.setOnClickListener(view -> queryJobOffers());

        // insert Setting
        insertSettingsBtn.setOnClickListener(view -> insertSetting());

        // query all Settings
        querySettingsBtn.setOnClickListener(view -> querySettings());
    }

    private void insertJob() {
        AppDatabase.getInstance(this).getDatabaseExecutor().execute(() -> {
            Job job = new Job();
            job.setTitle("Software Engineer");
            job.setCompany("Google");
            job.setCity("Seattle");
            job.setState("WA");
            job.setCostOfLiving(100f);
            job.setYearlySalary(150000f);
            job.setYearlyBonus(20000f);
            job.setTuitionReimbursement(5000f);
            job.setHealthInsurance(900f);
            job.setEmployeeDiscount(3000f);
            job.setChildAdoptionAssistance(10000f);
            job.setCurrentJob(true);

            long id = jobDao.insertJob(job);
            Log.d(TAG, "Inserted Job with ID: " + id);
        });
    }


    private void insertJobOffer() {
        AppDatabase.getInstance(this).getDatabaseExecutor().execute(() -> {
            JobOffer offer = new JobOffer();
            offer.setTitle("Senior Engineer");
            offer.setCompany("Amazon");
            offer.setCity("New York");
            offer.setState("NY");
            offer.setCostOfLiving(120f);
            offer.setYearlySalary(180000f);
            offer.setYearlyBonus(25000f);
            offer.setTuitionReimbursement(6000f);
            offer.setHealthInsurance(950f);
            offer.setEmployeeDiscount(3200f);
            offer.setChildAdoptionAssistance(12000f);
            offer.setCurrentJob(false);

            long id = jobDao.insertJobOffer(offer);
            Log.d(TAG, "Inserted JobOffer with ID: " + id);
        });
    }

    private void insertSetting() {
        AppDatabase.getInstance(this).getDatabaseExecutor().execute(() -> {
            ComparisonSettings setting = new ComparisonSettings();
            setting.setRemarkName("Justin's Setting");
            setting.setSalaryWeight(5);
            setting.setBonusWeight(3);
            setting.setTuitionWeight(2);
            setting.setHealthInsuranceWeight(4);
            setting.setDiscountWeight(1);
            setting.setAdoptionWeight(2);

            long id = AppDatabase.getInstance(this).settingsDao().insertSettings(setting);
            runOnUiThread(() -> Log.d(TAG, "Inserted Setting with ID: " + id));
        });
    }


    private void queryJobs() {
        AppDatabase.getInstance(this).getDatabaseExecutor().execute(() -> {
            List<Job> jobs = jobDao.getAllJobs();
            runOnUiThread(() -> {
                Log.d(TAG, "Total Jobs in DB: " + jobs.size());
                for (Job job : jobs) {
                    Log.d(TAG, "Job: " + job.getId() + " - " + job.getTitle() + " at " + job.getCompany());
                }
            });
        });
    }

    private void queryJobOffers() {
        AppDatabase.getInstance(this).getDatabaseExecutor().execute(() -> {
            List<JobOffer> offers = jobDao.getAllOffers();
            runOnUiThread(() -> {
                Log.d(TAG, "Total Job Offers in DB: " + offers.size());
                for (JobOffer offer : offers) {
                    Log.d(TAG, "Offer: " + offer.getId() + " - " + offer.getTitle() + " at " + offer.getCompany());
                }
            });
        });
    }

    private void querySettings() {
        AppDatabase.getInstance(this).getDatabaseExecutor().execute(() -> {
            List<ComparisonSettings> settings = settingsDao.getAllSettings();
            runOnUiThread(() -> {
                Log.d(TAG, "Total Settings in DB: " + settings.size());
                for (ComparisonSettings setting : settings) {
                    Log.d(TAG, "Setting: " + setting.getId() + " - " + setting.getRemarkName() +
                            ", Salary Weight: " + setting.getSalaryWeight() +
                            ", Bonus Weight: " + setting.getBonusWeight() +
                            ", Tuition Weight: " + setting.getTuitionWeight() +
                            ", Health Insurance Weight: " + setting.getHealthInsuranceWeight() +
                            ", Discount Weight: " + setting.getDiscountWeight() +
                            ", Adoption Weight: " + setting.getAdoptionWeight());
                }
            });
        });
    }
}
