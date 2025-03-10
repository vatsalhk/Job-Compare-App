package edu.gatech.seclass.jobcompare6300.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.manager.ComparisonManager;

/**
 * The test case of UI interaction with DB.
 */

//public class MainActivity extends AppCompatActivity {
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_main);
//
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
//
//        // fetch the button from the layout
//        Button testDbButton = findViewById(R.id.test_db_button);
//        testDbButton.setOnClickListener(v -> {
//            Intent intent = new Intent(MainActivity.this, TestDatabaseActivity.class);
//            startActivity(intent);
//        });
//    }
//}

public class MainActivity extends AppCompatActivity {
    private ComparisonManager comparisonManager;
    private Button btnEditCurrentJob;
    private Button btnEnterJobOffer;
    private Button btnSettings;
    private Button btnCompareJobs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_new);

        comparisonManager = ComparisonManager.getInstance(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // binding buttons
        btnEditCurrentJob = findViewById(R.id.btn_edit_current_job);
        btnEnterJobOffer = findViewById(R.id.btn_enter_job_offer);
        btnSettings = findViewById(R.id.btn_settings);
        btnCompareJobs = findViewById(R.id.btn_compare_job_offers);

        // enter "Edit Current Job" page
        btnEditCurrentJob.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EditCurrentJobActivity.class);
            startActivity(intent);
        });

        // enter "Enter Job Offer" page
        btnEnterJobOffer.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EnterJobOfferActivity.class);
            startActivity(intent);
        });

        // enter "Settings" page
        btnSettings.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdjustSettingsActivity.class);
            startActivity(intent);
        });

        // enter "View Job Offers" page
        btnCompareJobs.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CompareJobsActivity.class);
            startActivity(intent);
        });

        checkJobDbAndEnableComparison();
    }

    /**
     * added onResume() to call checkJobDbAndEnableComparison() in case
     * user comes back to Main Activity after adding current job or job offer
     * which should enable Compare Job Offers button if there are now 2 records
     * in jobs table
     */
    @Override
    protected void onResume(){
        super.onResume();
        checkJobDbAndEnableComparison();
    }

    public void setComparisonManager(ComparisonManager manager) {
        this.comparisonManager = manager;
    }

    /**
     * check whether there is a current job or two job offers to compare
     * if there is not, disable the "Compare Jobs" button
     */
    private void checkJobDbAndEnableComparison() {
        comparisonManager.isCompareAvailable(available -> {
            runOnUiThread(() -> {
                if (available) {
                    btnCompareJobs.setEnabled(true);
                    btnCompareJobs.setOnClickListener(v -> {
                        Intent intent = new Intent(MainActivity.this, CompareJobsActivity.class);
                        startActivity(intent);
                    });
                } else {
                    btnCompareJobs.setEnabled(false);
                    Toast.makeText(this, "You need at least 2 jobs to enable Compare Job Offers!", Toast.LENGTH_LONG).show();
                }
            });
        });
    }
}

