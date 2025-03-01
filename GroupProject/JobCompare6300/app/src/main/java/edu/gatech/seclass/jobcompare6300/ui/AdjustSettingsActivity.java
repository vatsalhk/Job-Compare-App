package edu.gatech.seclass.jobcompare6300.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import edu.gatech.seclass.jobcompare6300.R;
import edu.gatech.seclass.jobcompare6300.manager.SettingsManager;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;

public class AdjustSettingsActivity extends AppCompatActivity {
    private SeekBar salarySeekBar, bonusSeekBar, tuitionSeekBar, healthSeekBar, discountSeekBar, adoptionSeekBar;
    private TextView salaryValue, bonusValue, tuitionValue, healthValue, discountValue, adoptionValue;
    private Button btnSave, btnCancel;
    private SettingsManager settingsManager;
    private ComparisonSettings currentSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adjust_settings);

        salarySeekBar = findViewById(R.id.salary_weight);
        bonusSeekBar = findViewById(R.id.bonus_weight);
        tuitionSeekBar = findViewById(R.id.tuition_weight);
        healthSeekBar = findViewById(R.id.health_weight);
        discountSeekBar = findViewById(R.id.discount_weight);
        adoptionSeekBar = findViewById(R.id.adoption_weight);

        salaryValue = findViewById(R.id.salary_value);
        bonusValue = findViewById(R.id.bonus_value);
        tuitionValue = findViewById(R.id.tuition_value);
        healthValue = findViewById(R.id.health_value);
        discountValue = findViewById(R.id.discount_value);
        adoptionValue = findViewById(R.id.adoption_value);

        btnSave = findViewById(R.id.btn_save_settings);
        btnCancel = findViewById(R.id.btn_cancel_settings);

        settingsManager = SettingsManager.getInstance(this);

        loadCurrentSettings();

        setupSeekBar(salarySeekBar, salaryValue, "Salary Weight: ");
        setupSeekBar(bonusSeekBar, bonusValue, "Bonus Weight: ");
        setupSeekBar(tuitionSeekBar, tuitionValue, "Tuition Weight: ");
        setupSeekBar(healthSeekBar, healthValue, "Health Insurance Weight: ");
        setupSeekBar(discountSeekBar, discountValue, "Employee Discount Weight: ");
        setupSeekBar(adoptionSeekBar, adoptionValue, "Child Adoption Assistance Weight: ");

        btnCancel.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });


        btnSave.setOnClickListener(v -> saveSettings());
    }

    /**
     * loads the current settings from the database
     */
    private void loadCurrentSettings() {
        settingsManager.getDefaultSettings(settings -> {
            runOnUiThread(() -> {
                if (settings != null) {
                    currentSettings = settings;
                    salarySeekBar.setProgress(settings.getSalaryWeight());
                    bonusSeekBar.setProgress(settings.getBonusWeight());
                    tuitionSeekBar.setProgress(settings.getTuitionWeight());
                    healthSeekBar.setProgress(settings.getHealthInsuranceWeight());
                    discountSeekBar.setProgress(settings.getDiscountWeight());
                    adoptionSeekBar.setProgress(settings.getAdoptionWeight());

                    salaryValue.setText("Weight: " + settings.getSalaryWeight());
                    bonusValue.setText("Weight: " + settings.getBonusWeight());
                    tuitionValue.setText("Weight: " + settings.getTuitionWeight());
                    healthValue.setText("Weight: " + settings.getHealthInsuranceWeight());
                    discountValue.setText("Weight: " + settings.getDiscountWeight());
                    adoptionValue.setText("Weight: " + settings.getAdoptionWeight());
                }
            });
        });
    }

    /**
     * Sets up the SeekBar with a listener to update the TextView
     */
    private void setupSeekBar(SeekBar seekBar, TextView valueView, String prefix) {
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                valueView.setText(prefix + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    /**
     * saves the current settings to the database
     */
    private void saveSettings() {
        if (currentSettings == null) return;

        currentSettings.setSalaryWeight(salarySeekBar.getProgress());
        currentSettings.setBonusWeight(bonusSeekBar.getProgress());
        currentSettings.setTuitionWeight(tuitionSeekBar.getProgress());
        currentSettings.setHealthInsuranceWeight(healthSeekBar.getProgress());
        currentSettings.setDiscountWeight(discountSeekBar.getProgress());
        currentSettings.setAdoptionWeight(adoptionSeekBar.getProgress());

        settingsManager.updateSettings(currentSettings);

        Toast.makeText(this, "Settings saved successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }

    /**
     * Todo: enter user settings and save to database
     */
}

