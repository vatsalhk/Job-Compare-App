package edu.gatech.seclass.jobcompare6300.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.manager.ComparisonManager;
import edu.gatech.seclass.jobcompare6300.manager.JobManager;
import edu.gatech.seclass.jobcompare6300.model.Job;

public class EditCurrentJobActivity extends AppCompatActivity {
    private EditText titleInput, companyInput, locationInput, costOfLivingInput, salaryInput, bonusInput,
            tuitionInput, healthInsuranceInput, employeeDiscountInput, childAdoptionInput;
    private Button btnSave, btnCancel, btnClear;

    private JobManager jobManager;
    private Job currentJob;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_current_job);

        jobManager = JobManager.getInstance(this);

        // binding views
        titleInput = findViewById(R.id.title);
        companyInput = findViewById(R.id.company);
        locationInput = findViewById(R.id.location);
        costOfLivingInput = findViewById(R.id.cost_of_living);
        salaryInput = findViewById(R.id.salary);
        bonusInput = findViewById(R.id.bonus);
        tuitionInput = findViewById(R.id.tuition_reimbursement);
        healthInsuranceInput = findViewById(R.id.health_insurance);
        employeeDiscountInput = findViewById(R.id.employee_discount);
        childAdoptionInput = findViewById(R.id.child_adoption);

        btnSave = findViewById(R.id.btn_save);
        btnCancel = findViewById(R.id.btn_cancel);
        btnClear = findViewById(R.id.btn_clear);

        loadCurrentJob();

        btnSave.setOnClickListener(v -> saveCurrentJob());

        btnCancel.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        btnClear.setOnClickListener(v -> {
            titleInput.setText("");
            companyInput.setText("");
            locationInput.setText("");
            costOfLivingInput.setText("");
            salaryInput.setText("");
            bonusInput.setText("");
            tuitionInput.setText("");
            healthInsuranceInput.setText("");
            employeeDiscountInput.setText("");
            childAdoptionInput.setText("");
        });

//        btnCompare.setEnabled(currentJob != null);
    }

    /**
     * load the current job data from the database
     */
    private void loadCurrentJob() {
        jobManager.getCurrentJob(job -> {
            if (job != null) {
                runOnUiThread(() -> {
                    currentJob = job;
                    titleInput.setText(job.getTitle());
                    companyInput.setText(job.getCompany());
                    locationInput.setText(job.getCity() + ", " + job.getState());
                    costOfLivingInput.setText(String.valueOf(job.getCostOfLiving()));
                    salaryInput.setText(String.valueOf(job.getYearlySalary()));
                    bonusInput.setText(String.valueOf(job.getYearlyBonus()));
                    tuitionInput.setText(String.valueOf(job.getTuitionReimbursement()));
                    healthInsuranceInput.setText(String.valueOf(job.getHealthInsurance()));
                    employeeDiscountInput.setText(String.valueOf(job.getEmployeeDiscount()));
                    childAdoptionInput.setText(String.valueOf(job.getChildAdoptionAssistance()));
                });
            }
        });
    }

    /**
     * save the current job data to the database
     */
    private void saveCurrentJob() {
        if (!validateInput()) return;

        String title = titleInput.getText().toString();
        String company = companyInput.getText().toString();
        String[] locationParts = locationInput.getText().toString().split(",");
        String city = locationParts.length > 0 ? locationParts[0].trim() : "";
        String state = locationParts.length > 1 ? locationParts[1].trim() : "";
        float costOfLiving = Float.parseFloat(costOfLivingInput.getText().toString());
        float salary = Float.parseFloat(salaryInput.getText().toString());
        float bonus = Float.parseFloat(bonusInput.getText().toString());
        float tuition = Float.parseFloat(tuitionInput.getText().toString());
        float healthInsurance = Float.parseFloat(healthInsuranceInput.getText().toString());
        float employeeDiscount = Float.parseFloat(employeeDiscountInput.getText().toString());
        float childAdoption = Float.parseFloat(childAdoptionInput.getText().toString());

        Job job = new Job(title, company, city, state, costOfLiving, salary, bonus, tuition, healthInsurance, employeeDiscount, childAdoption, true);

        if (currentJob != null) {
//            Log.d("EditCurrentJobActivity", "Updating current job: jobId " + currentJob.getId());
            job.setId(currentJob.getId());
            jobManager.updateJob(job);
        } else {
//            Log.d("EditCurrentJobActivity", "Inserting current job");
            jobManager.insertJob(job);
        }

        Toast.makeText(this, "Current job saved!", Toast.LENGTH_SHORT).show();
        finish();
    }

    /**
     * validate the input data
     */
    private boolean validateInput() {
        if (TextUtils.isEmpty(titleInput.getText())) {
            titleInput.setError("Title required");
            return false;
        }
        if (TextUtils.isEmpty(companyInput.getText())) {
            companyInput.setError("Company required");
            return false;
        }
        if (!isValidLocation(locationInput.getText().toString().trim())) {
            locationInput.setError("Location must be in 'City, State' format");
            return false;
        }
        if (TextUtils.isEmpty(costOfLivingInput.getText()) || Float.parseFloat(costOfLivingInput.getText().toString()) <= 0) {
            costOfLivingInput.setError("Valid index required (greater than 0)");
            return false;
        }
        if (TextUtils.isEmpty(salaryInput.getText()) || Float.parseFloat(salaryInput.getText().toString()) < 0) {
            salaryInput.setError("Valid salary required");
            return false;
        }
        if (TextUtils.isEmpty(bonusInput.getText()) || Float.parseFloat(bonusInput.getText().toString()) < 0) {
            bonusInput.setError("Valid bonus required (0 if none)");
            return false;
        }
        if (TextUtils.isEmpty(tuitionInput.getText()) || Float.parseFloat(tuitionInput.getText().toString()) < 0 || Float.parseFloat(tuitionInput.getText().toString()) > 15000) {
            tuitionInput.setError("Valid tuition reimbursement required (0 - 15000)");
            return false;
        }
        if (TextUtils.isEmpty(healthInsuranceInput.getText()) || Float.parseFloat(healthInsuranceInput.getText().toString()) < 0 || Float.parseFloat(healthInsuranceInput.getText().toString()) > 1000) {
            healthInsuranceInput.setError("Valid health insurance required (0 - 1000)");
            return false;
        }
        if (TextUtils.isEmpty(employeeDiscountInput.getText()) || Float.parseFloat(employeeDiscountInput.getText().toString()) < 0 || Float.parseFloat(employeeDiscountInput.getText().toString()) > 0.18 * Float.parseFloat(salaryInput.getText().toString())) {
            employeeDiscountInput.setError("Valid employee discount required (0 - " + 0.18 * Float.parseFloat(salaryInput.getText().toString()) + ")");
            return false;
        }
        if (TextUtils.isEmpty(childAdoptionInput.getText()) || Float.parseFloat(childAdoptionInput.getText().toString()) < 0 || Float.parseFloat(childAdoptionInput.getText().toString()) > 30000) {
            childAdoptionInput.setError("Valid adoption assistance required (0 - 30000)");
            return false;
        }
        return true;
    }

    /**
     * validate the location input
     */
    private boolean isValidLocation(String location) {
        if (TextUtils.isEmpty(location)) {
            return false;
        }

        if (!location.contains(",")) {
            return false;
        }

        String[] parts = location.split(",");
        if (parts.length != 2) {
            return false;
        }

        String city = parts[0].trim();
        String state = parts[1].trim();

        return !city.isEmpty() && !state.isEmpty();
    }

}
