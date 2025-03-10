package edu.gatech.seclass.jobcompare6300.ui;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.TextView;

import java.util.List;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.model.Job;

public class JobAdapter extends ArrayAdapter<Job> {
    private Context context;
    private List<Job> jobList;
    private List<Job> selectedJobs; // record selected jobs

    public JobAdapter(Context context, List<Job> jobs, List<Job> selectedJobs) {
        super(context, R.layout.job_list_item, jobs);
        this.context = context;
        this.jobList = jobs;
        this.selectedJobs = selectedJobs;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.job_list_item, parent, false);
        }

        Job job = jobList.get(position);
        TextView titleView = convertView.findViewById(R.id.job_title);
        TextView companyView = convertView.findViewById(R.id.job_company);
        TextView scoreView = convertView.findViewById(R.id.job_score);
        CheckBox checkBox = convertView.findViewById(R.id.job_checkbox);

        if (job.isCurrentJob()) {
            titleView.setText(job.getTitle() + " (current job)");
        }
        else {
            titleView.setText(job.getTitle());
        }
        companyView.setText(job.getCompany());
        scoreView.setText(String.format("%.1f", job.getCalculatedScore()));

        // set background color and checkbox state based on selection
        if (selectedJobs.contains(job)) {
            convertView.setBackgroundColor(Color.LTGRAY);
            checkBox.setChecked(true);
        } else {
            convertView.setBackgroundColor(Color.WHITE);
            checkBox.setChecked(false);
        }

        // set click listener to handle job selection
        View finalConvertView = convertView;
        convertView.setOnClickListener(v -> {
            if (selectedJobs.contains(job)) {
                selectedJobs.remove(job);
                checkBox.setChecked(false);
                finalConvertView.setBackgroundColor(Color.WHITE);
            } else {
                if (selectedJobs.size() < 2) {
                    selectedJobs.add(job);
                    checkBox.setChecked(true);
                    finalConvertView.setBackgroundColor(Color.LTGRAY);
                }
            }
            notifyDataSetChanged();
        });

        return convertView;
    }
}
