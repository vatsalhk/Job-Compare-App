package edu.gatech.seclass.jobcompare6300.ui;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.data.JobDao;
import edu.gatech.seclass.jobcompare6300.manager.JobManager;
import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.manager.SettingsManager;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;

public class CompareResultActivity extends AppCompatActivity {

    private Job job1, job2;
    private JobManager jobManager;

    private TextView job1Title, job2Title, job1Company, job2Company, job1Location, job2Location,
            job1Salary, job2Salary, job1Bonus, job2Bonus, job1TR, job2TR, job1HI, job2HI,
            job1EPSD, job2EPSD, job1CAA, job2CAA, job1Score, job2Score;

    private Button btnCompareAgain, btnReturnMainMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comparison_result);

        initUI();

        jobManager = JobManager.getInstance(this);

        long job1Id = getIntent().getLongExtra("job1", -1);
        long job2Id = getIntent().getLongExtra("job2", -1);

        if (job1Id == -1 || job2Id == -1) {
            finish();
            return;
        }

        jobManager.getJobById(job1Id, job -> {
            job1 = job;
            if (job2 != null) {
                updateUIIfReady();
            }
        });

        jobManager.getJobById(job2Id, job -> {
            job2 = job;
            if (job1 != null) {
                updateUIIfReady();
            }
        });

        btnCompareAgain.setOnClickListener(v -> {
            Intent intent = new Intent(this, CompareJobsActivity.class);
            startActivity(intent);
            finish();
        });

        btnReturnMainMenu.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }

    private void initUI() {
        job1Company = findViewById(R.id.job1_company);
        job2Company = findViewById(R.id.job2_company);
        job1Title = findViewById(R.id.job1_title);
        job2Title = findViewById(R.id.job2_title);
        job1Location = findViewById(R.id.job1_location);
        job2Location = findViewById(R.id.job2_location);
        job1Salary = findViewById(R.id.job1_salary);
        job2Salary = findViewById(R.id.job2_salary);
        job1Bonus = findViewById(R.id.job1_bonus);
        job2Bonus = findViewById(R.id.job2_bonus);
        job1TR = findViewById(R.id.job1_tr);
        job2TR = findViewById(R.id.job2_tr);
        job1HI = findViewById(R.id.job1_hi);
        job2HI = findViewById(R.id.job2_hi);
        job1EPSD = findViewById(R.id.job1_epsd);
        job2EPSD = findViewById(R.id.job2_epsd);
        job1CAA = findViewById(R.id.job1_caa);
        job2CAA = findViewById(R.id.job2_caa);
        job1Score = findViewById(R.id.job1_score);
        job2Score = findViewById(R.id.job2_score);

        btnCompareAgain = findViewById(R.id.btn_compare_again);
        btnReturnMainMenu = findViewById(R.id.btn_return_main_menu);
    }

    private void updateUIIfReady() {

        job1Title.setText(job1.getTitle());
        job2Title.setText(job2.getTitle());

        job1Company.setText(job1.getCompany());
        job2Company.setText(job2.getCompany());

        job1Location.setText(job1.getCity() + ", " + job1.getState());
        job2Location.setText(job2.getCity() + ", " + job2.getState());

        job1Salary.setText(String.format("$%.1f", job1.getAdjustedYearlySalary()));
        job2Salary.setText(String.format("$%.1f", job2.getAdjustedYearlySalary()));

        job1Bonus.setText(String.format("$%.1f", job1.getAdjustedYearlyBonus()));
        job2Bonus.setText(String.format("$%.1f", job2.getAdjustedYearlyBonus()));

        job1TR.setText(String.format("$%.1f", job1.getTuitionReimbursement()));
        job2TR.setText(String.format("$%.1f", job2.getTuitionReimbursement()));

        job1HI.setText(String.format("$%.1f", job1.getHealthInsurance()));
        job2HI.setText(String.format("$%.1f", job2.getHealthInsurance()));

        job1EPSD.setText(String.format("$%.1f", job1.getEmployeeDiscount()));
        job2EPSD.setText(String.format("$%.1f", job2.getEmployeeDiscount()));

        job1CAA.setText(String.format("$%.1f", job1.getChildAdoptionAssistance()));
        job2CAA.setText(String.format("$%.1f", job2.getChildAdoptionAssistance()));


        float score1 = getIntent().getFloatExtra("job1Score", 0);
        Log.d("CompareResultActivity", "Job 1 Score: " + score1);

        float score2 = getIntent().getFloatExtra("job2Score", 0);
        job1Score.setText(String.format("%.1f", score1));
        job2Score.setText(String.format("%.1f", score2));

        highlightBetterJob(score1, score2);
    }

    private void highlightBetterJob(double score1, double score2) {
        if (score1 > score2) {
            job1Score.setTypeface(null, Typeface.BOLD);
            job1Score.setTextColor(getResources().getColor(R.color.black, getTheme()));

            job2Score.setTypeface(null, Typeface.NORMAL);
            job2Score.setTextColor(getResources().getColor(android.R.color.darker_gray, getTheme()));
        } else if (score2 > score1) {
            job2Score.setTypeface(null, Typeface.BOLD);
            job2Score.setTextColor(getResources().getColor(R.color.black, getTheme()));

            job1Score.setTypeface(null, Typeface.NORMAL);
            job1Score.setTextColor(getResources().getColor(android.R.color.darker_gray, getTheme()));
        } else {
            job1Score.setTypeface(null, Typeface.NORMAL);
            job1Score.setTextColor(getResources().getColor(R.color.black, getTheme()));

            job2Score.setTypeface(null, Typeface.NORMAL);
            job2Score.setTextColor(getResources().getColor(R.color.black, getTheme()));
        }
    }
}
