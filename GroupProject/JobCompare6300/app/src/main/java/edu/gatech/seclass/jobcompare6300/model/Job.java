package edu.gatech.seclass.jobcompare6300.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * Represents the current job details.
 * Includes salary, bonus, cost of living index, tuition reimbursement,
 * health insurance, employee product/service discount, and child adoption assistance.
 */
@Entity(tableName = "jobs")
public class Job {

    @PrimaryKey(autoGenerate = true)
    private int id;

    // -------------------------
    // Basic Information
    // -------------------------
    private String title;   // e.g., "Software Engineer"
    private String company; // e.g., "ABC Corp"

    // For city and state, we use two separate fields
    private String city;
    private String state;

    /**
     * Cost of living index in the location (e.g., a float that could be used
     * to adjust salary for comparison).
     */
    private float costOfLiving;  // e.g., 100.0f for standard, 120.0f for a higher COL, etc.

    // -------------------------
    // Compensation
    // -------------------------
    /**
     * Yearly salary (base pay).
     * There's no explicit range given, but it should be a valid positive float.
     */
    private float yearlySalary;

    /**
     * Yearly bonus.
     */
    private float yearlyBonus;

    /**
     * Tuition reimbursement: a lump sum from $0 to $15,000 inclusive.
     */
    private float tuitionReimbursement;

    /**
     * Health insurance: $0 - $1000 plus 2% of Yearly Salary (AYS).
     * We store a single float. The UI or code can ensure it doesn't exceed (1000 + 0.02 * yearlySalary).
     */
    private float healthInsurance;

    /**
     * Employee product/service discount:
     * a dollar amount up to 18% of Yearly Salary.
     */
    private float employeeDiscount;

    /**
     * Child adoption assistance: a lump sum $0 to $30,000 inclusive (available over 5 years).
     */
    private float childAdoptionAssistance;

    /**
     * Whether this job is the "current job."
     */
    private boolean currentJob;

    private float calculatedScore;

    // ------------------------------------------------------------------
    // Constructors
    // ------------------------------------------------------------------

    public Job() {
        // Default constructor required by Room
    }

    // Room should ignore this constructor
    @Ignore
    public Job(
            String title, String company,
            String city, String state,
            float costOfLiving,
            float yearlySalary, float yearlyBonus,
            float tuitionReimbursement,
            float healthInsurance,
            float employeeDiscount,
            float childAdoptionAssistance,
            boolean currentJob
    ) {
        this.title = title;
        this.company = company;
        this.city = city;
        this.state = state;
        this.costOfLiving = costOfLiving;
        this.yearlySalary = yearlySalary;
        this.yearlyBonus = yearlyBonus;
        this.tuitionReimbursement = tuitionReimbursement;
        this.healthInsurance = healthInsurance;
        this.employeeDiscount = employeeDiscount;
        this.childAdoptionAssistance = childAdoptionAssistance;
        this.currentJob = currentJob;
    }

    // ------------------------------------------------------------------
    // ID (Primary Key)
    // ------------------------------------------------------------------
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // ------------------------------------------------------------------
    // Basic Info
    // ------------------------------------------------------------------
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title; // no range limit, just a string
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public float getCostOfLiving() {
        return costOfLiving;
    }

    /**
     * e.g., 100.0 means standard, 120.0 means 20% higher cost of living.
     */
    public void setCostOfLiving(float costOfLiving) {
        // No explicit max/min given, you might clamp or just set
        this.costOfLiving = Math.max(0, costOfLiving);
    }

    // ------------------------------------------------------------------
    // Compensation
    // ------------------------------------------------------------------
    public float getYearlySalary() {
        return yearlySalary;
    }

    public void setYearlySalary(float yearlySalary) {
        // You could enforce positive values only
        this.yearlySalary = Math.max(0, yearlySalary);
    }

    public float getYearlyBonus() {
        return yearlyBonus;
    }

    public void setYearlyBonus(float yearlyBonus) {
        // Could be zero or a positive number
        this.yearlyBonus = Math.max(0, yearlyBonus);
    }

    public float getTuitionReimbursement() {
        return tuitionReimbursement;
    }

    /**
     * Range: $0 - $15,000 inclusive
     */
    public void setTuitionReimbursement(float tuitionReimbursement) {
        this.tuitionReimbursement = Math.max(0, Math.min(tuitionReimbursement, 15000f));
    }

    public float getHealthInsurance() {
        return healthInsurance;
    }

    /**
     * Range: $0 - ($1000 + 0.02 * YearlySalary).
     * For simplicity, we clamp it here.
     * If your UI or code logic ensures valid input, this is optional.
     */
    public void setHealthInsurance(float healthInsurance) {
        this.healthInsurance = calculateHealthInsurance(healthInsurance);
    }

    public float getEmployeeDiscount() {
        return employeeDiscount;
    }

    /**
     * Range: $0 - (18% of YearlySalary).
     */
    public void setEmployeeDiscount(float employeeDiscount) {
        float maxDiscount = 0.18f * getYearlySalary();
        this.employeeDiscount = Math.max(0, Math.min(employeeDiscount, maxDiscount));
    }

    public float getChildAdoptionAssistance() {
        return childAdoptionAssistance;
    }

    /**
     * Range: $0 - $30,000 inclusive
     */
    public void setChildAdoptionAssistance(float childAdoptionAssistance) {
        this.childAdoptionAssistance = Math.max(0, Math.min(childAdoptionAssistance, 30000f));
    }

    // ------------------------------------------------------------------
    // Current job indicator
    // ------------------------------------------------------------------
    public boolean isCurrentJob() {
        return currentJob;
    }

    public void setCurrentJob(boolean currentJob) {
        this.currentJob = currentJob;
    }

    public float getCalculatedScore() {
        return calculatedScore;
    }

    public void setCalculatedScore(float calculatedScore) {
        this.calculatedScore = calculatedScore;
    }

    // ------------------------------------------------------------------
    // Helper methods for comparison logic
    // ------------------------------------------------------------------

    /**
     * Returns the adjusted yearly salary based on costOfLiving.
     * e.g., AYS = (YearlySalary / CostOfLiving) * 100 (if costOfLiving != 0).
     */
    public float getAdjustedYearlySalary() {
        if (costOfLiving <= 0) {
            return yearlySalary;
        }
        return yearlySalary / costOfLiving * 100f;
    }

    /**
     * Returns the adjusted yearly bonus based on costOfLiving.
     */
    public float getAdjustedYearlyBonus() {
        if (costOfLiving <= 0) {
            return yearlyBonus;
        }
        return yearlyBonus / costOfLiving * 100f;
    }

    /**
     * Calculates a valid health insurance amount based on the constraints:
     * range: [0.. (1000 + 0.02 * yearlySalary)].
     *
     * @param rawValue The user input or raw value for health insurance.
     * @return A clamped float within the valid range.
     */
    public float calculateHealthInsurance(float rawValue) {
        float maxPossible = 1000f + 0.02f * getYearlySalary();
        return Math.max(0f, Math.min(rawValue, maxPossible));
    }


}

