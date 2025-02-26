package edu.gatech.seclass.jobcompare6300.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * Represents user-defined weights for comparing jobs or offers.
 * Each factor has an integer weight from 0..9 (default=1).
 * <p>
 * This entity is stored in a single table "comparison_settings".
 */
@Entity(tableName = "settings")
public class ComparisonSettings {

    @PrimaryKey(autoGenerate = true)
    private int id;

    /**
     * A label or remark for identifying this set of settings.
     * e.g., "Default Settings", "High Salary Priority", etc.
     */
    private String remarkName = "User Settings";

    /**
     * Salary weight, range [0..9], default=1.
     */
    private int salaryWeight = 1;

    /**
     * Bonus weight, range [0..9], default=1.
     */
    private int bonusWeight = 1;

    /**
     * Tuition reimbursement weight, range [0..9], default=1.
     */
    private int tuitionWeight = 1;

    /**
     * Health insurance weight, range [0..9], default=1.
     */
    private int healthInsuranceWeight = 1;

    /**
     * Employee discount weight, range [0..9], default=1.
     */
    private int discountWeight = 1;

    /**
     * Child adoption assistance weight, range [0..9], default=1.
     */
    private int adoptionWeight = 1;

    // -----------------------------------------------------------------
    // Constructors
    // -----------------------------------------------------------------
    public ComparisonSettings() {
        // Default constructor required by Room.
    }

    // Room should ignore this constructor
    @Ignore
    public ComparisonSettings(String remarkName,
                              int salaryWeight,
                              int bonusWeight,
                              int tuitionWeight,
                              int healthInsuranceWeight,
                              int discountWeight,
                              int adoptionWeight) {
        this.remarkName = remarkName;
        this.setSalaryWeight(salaryWeight);
        this.setBonusWeight(bonusWeight);
        this.setTuitionWeight(tuitionWeight);
        this.setHealthInsuranceWeight(healthInsuranceWeight);
        this.setDiscountWeight(discountWeight);
        this.setAdoptionWeight(adoptionWeight);
    }

    // -----------------------------------------------------------------
    // Primary Key
    // -----------------------------------------------------------------
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // -----------------------------------------------------------------
    // Remark Name
    // -----------------------------------------------------------------
    public String getRemarkName() {
        return remarkName;
    }

    public void setRemarkName(String remarkName) {
        this.remarkName = remarkName;
    }

    // -----------------------------------------------------------------
    // Weights (0..9)
    // -----------------------------------------------------------------
    public int getSalaryWeight() {
        return salaryWeight;
    }

    public void setSalaryWeight(int salaryWeight) {
        this.salaryWeight = clampWeight(salaryWeight);
    }

    public int getBonusWeight() {
        return bonusWeight;
    }

    public void setBonusWeight(int bonusWeight) {
        this.bonusWeight = clampWeight(bonusWeight);
    }

    public int getTuitionWeight() {
        return tuitionWeight;
    }

    public void setTuitionWeight(int tuitionWeight) {
        this.tuitionWeight = clampWeight(tuitionWeight);
    }

    public int getHealthInsuranceWeight() {
        return healthInsuranceWeight;
    }

    public void setHealthInsuranceWeight(int healthInsuranceWeight) {
        this.healthInsuranceWeight = clampWeight(healthInsuranceWeight);
    }

    public int getDiscountWeight() {
        return discountWeight;
    }

    public void setDiscountWeight(int discountWeight) {
        this.discountWeight = clampWeight(discountWeight);
    }

    public int getAdoptionWeight() {
        return adoptionWeight;
    }

    public void setAdoptionWeight(int adoptionWeight) {
        this.adoptionWeight = clampWeight(adoptionWeight);
    }

    // -----------------------------------------------------------------
    // Utility: clamp weight to [0..9]
    // -----------------------------------------------------------------
    private int clampWeight(int w) {
        if (w < 0) {
            return 0;
        } else if (w > 9) {
            return 9;
        }
        return w;
    }
}
