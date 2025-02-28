package edu.gatech.seclass.jobcompare6300.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.manager.ComparisonManager;
import edu.gatech.seclass.jobcompare6300.model.Job;

public class CompareJobsActivity extends AppCompatActivity {
    private ListView jobListView;
    private Button btnCompare, btnCancel;
    private ComparisonManager comparisonManager;
    private Map<Float, List<Job>> rankedJobMap = new LinkedHashMap<>();
    private List<Job> jobList = new ArrayList<>();
    private List<Job> selectedJobs = new ArrayList<>();
    private JobAdapter jobAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_job_offers);

        jobListView = findViewById(R.id.job_offers_list);
        btnCompare = findViewById(R.id.btn_compare);
        btnCancel = findViewById(R.id.btn_cancel);

        comparisonManager = ComparisonManager.getInstance(this);

        loadJobOffers();

        btnCancel.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });


        btnCompare.setOnClickListener(v -> {
            if (selectedJobs.size() == 2) {
                Intent intent = new Intent(CompareJobsActivity.this, CompareResultActivity.class);
                intent.putExtra("job1", selectedJobs.get(0).getId());
                intent.putExtra("job1Score", selectedJobs.get(0).getCalculatedScore());
                Log.d("CompareJobsActivity", "Job 1 ID: " + selectedJobs.get(0).getId() + ", Score: " + selectedJobs.get(0).getCalculatedScore());
                intent.putExtra("job2", selectedJobs.get(1).getId());
                intent.putExtra("job2Score", selectedJobs.get(1).getCalculatedScore());
                Log.d("CompareJobsActivity", "Job 2 ID: " + selectedJobs.get(1).getId() + ", Score: " + selectedJobs.get(1).getCalculatedScore());
                startActivity(intent);
            } else {
                Toast.makeText(this, "Please select exactly 2 jobs for comparison", Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * ** load job offers from database and display them in the ListView **
     */
    private void loadJobOffers() {
        comparisonManager.getRankedJobs(rankedJobsMap -> {
            runOnUiThread(() -> {
                rankedJobMap.clear();
                jobList.clear();
                rankedJobMap.putAll(rankedJobsMap);

                for (Map.Entry<Float, List<Job>> entry : rankedJobMap.entrySet()) {
                    jobList.addAll(entry.getValue());
                }

                jobAdapter = new JobAdapter(this, jobList, selectedJobs);
                jobListView.setAdapter(jobAdapter);
            });
        });
    }
}
