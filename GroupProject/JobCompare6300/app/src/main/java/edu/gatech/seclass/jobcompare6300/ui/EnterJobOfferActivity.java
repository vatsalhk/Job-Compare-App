package edu.gatech.seclass.jobcompare6300.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.manager.ComparisonManager;
import edu.gatech.seclass.jobcompare6300.manager.JobManager;
import edu.gatech.seclass.jobcompare6300.model.Job;

public class EnterJobOfferActivity extends AppCompatActivity {
    private EditText titleInput, companyInput, locationInput, costOfLivingInput, salaryInput, bonusInput,
            tuitionInput, healthInsuranceInput, employeeDiscountInput, childAdoptionInput;
    private Button btnSave, btnCancel, btnAnotherOffer, btnCompare;

    private JobManager jobManager;
    private Job currentJob;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enter_job_offer);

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
        btnAnotherOffer = findViewById(R.id.btn_another_offer);
        btnCompare = findViewById(R.id.btn_compare);

//        loadCurrentJob();

        btnSave.setOnClickListener(v -> saveJobOffer());

        btnCancel.setOnClickListener(v -> finish());

        btnAnotherOffer.setOnClickListener(v -> {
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

        btnCompare.setEnabled(currentJob != null);

        btnCompare.setOnClickListener(v -> {
            if (currentJob != null && validateInput()) {
                Intent intent = new Intent(EnterJobOfferActivity.this, CompareJobsActivity.class);

                // put the current job data into the intent
                intent.putExtra("currentJobTitle", currentJob.getTitle());
                intent.putExtra("currentJobCompany", currentJob.getCompany());
                intent.putExtra("currentJobLocation", currentJob.getCity() + ", " + currentJob.getState());
                intent.putExtra("currentJobCostOfLiving", currentJob.getCostOfLiving());
                intent.putExtra("currentJobSalary", currentJob.getYearlySalary());
                intent.putExtra("currentJobBonus", currentJob.getYearlyBonus());
                intent.putExtra("currentJobTuition", currentJob.getTuitionReimbursement());
                intent.putExtra("currentJobHealthInsurance", currentJob.getHealthInsurance());
                intent.putExtra("currentJobEmployeeDiscount", currentJob.getEmployeeDiscount());
                intent.putExtra("currentJobChildAdoption", currentJob.getChildAdoptionAssistance());

                // put the new job data into the intent
                intent.putExtra("newJobTitle", titleInput.getText().toString());
                intent.putExtra("newJobCompany", companyInput.getText().toString());
                intent.putExtra("newJobLocation", locationInput.getText().toString());
                intent.putExtra("newJobCostOfLiving", Float.parseFloat(costOfLivingInput.getText().toString()));
                intent.putExtra("newJobSalary", Float.parseFloat(salaryInput.getText().toString()));
                intent.putExtra("newJobBonus", Float.parseFloat(bonusInput.getText().toString()));
                intent.putExtra("newJobTuition", Float.parseFloat(tuitionInput.getText().toString()));
                intent.putExtra("newJobHealthInsurance", Float.parseFloat(healthInsuranceInput.getText().toString()));
                intent.putExtra("newJobEmployeeDiscount", Float.parseFloat(employeeDiscountInput.getText().toString()));
                intent.putExtra("newJobChildAdoption", Float.parseFloat(childAdoptionInput.getText().toString()));

                startActivity(intent);
            } else {
                if (currentJob == null) {
                    Toast.makeText(EnterJobOfferActivity.this, "No current job to compare!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(EnterJobOfferActivity.this, "Please fill in all fields!", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }


    /**
     * save the job offer data to the database
     */
    private void saveJobOffer() {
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

        Job job = new Job(title, company, city, state, costOfLiving, salary, bonus, tuition, healthInsurance, employeeDiscount, childAdoption, false);

        jobManager.insertJob(job);

        Toast.makeText(this, "Current job offer saved!", Toast.LENGTH_SHORT).show();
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
        if (TextUtils.isEmpty(salaryInput.getText()) || Float.parseFloat(salaryInput.getText().toString()) < 0) {
            salaryInput.setError("Valid salary required");
            return false;
        }
        if (TextUtils.isEmpty(bonusInput.getText()) || Float.parseFloat(bonusInput.getText().toString()) < 0) {
            bonusInput.setError("Valid bonus required");
            return false;
        }
        if (TextUtils.isEmpty(tuitionInput.getText()) || Float.parseFloat(tuitionInput.getText().toString()) < 0 || Float.parseFloat(tuitionInput.getText().toString()) > 15000) {
            tuitionInput.setError("Valid tuition reimbursement required (0 - 15000)");
            return false;
        }
        if (TextUtils.isEmpty(healthInsuranceInput.getText()) || Float.parseFloat(healthInsuranceInput.getText().toString()) < 0 || Float.parseFloat(healthInsuranceInput.getText().toString()) > 1000) {
            healthInsuranceInput.setError("Valid health insurance required (0 - 1000 + 2% AYS)");
            return false;
        }
        if (TextUtils.isEmpty(employeeDiscountInput.getText()) || Float.parseFloat(employeeDiscountInput.getText().toString()) < 0 || Float.parseFloat(employeeDiscountInput.getText().toString()) > 0.18 * Float.parseFloat(salaryInput.getText().toString())) {
            employeeDiscountInput.setError("Valid employee discount required");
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

