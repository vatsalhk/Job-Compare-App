package edu.gatech.seclass.jobcompare6300.model;

import org.junit.Test;

import static org.junit.Assert.*;


public class JobTest {

    /**
     * J-1: getAYS() - Verify correct calculation of adjusted yearly salary.
     * Equation:  AYS = (YearlySalary / CostOfLiving) * 100 (if costOfLiving != 0).
     */
    @Test
    public void testGetAYS(){
        Job job = new Job ();
        job.setYearlySalary(150000f);
        job.setCostOfLiving(150f);

        float expectAYS = (150000f/150f) * 100f;
        assertEquals("Adjusted Yearly salary should match", expectAYS, job.getAdjustedYearlySalary(), 0.001f);

    }

    /**
     * J-2: getAYB() - Validate correct calculation of adjusted yearly bonus.
     * Equation: AYB = (yearlyBonus / costOfLiving) * 100
     */
    @Test
    public void testGetAYB(){
        Job job = new Job ();
        job.setYearlyBonus(15000f);
        job.setCostOfLiving(15f);

        float expectAYB = (15000f/15f) * 100f;
        assertEquals("Adjusted Yearly Bonus should match", expectAYB, job.getAdjustedYearlyBonus(), 0.001f);

    }

    /**
     * J-3: calculateHealthInsurance() - Ensure the health insurance calculation
     * check the value correctly. Include negative test
     * Rule: Valid health insurance range:  in [0, (1000 + 0.02 * yearlySalary)].
     */

    @Test
    public void testCalculateHealthInsurance(){
        Job job = new Job ();
        job.setYearlySalary(150000f);
        float maxValue = 1000f + 0.02f * 150000f ;  // maxValue = 4000

        // test case 1: value below the range (negative case)
        float valueBelow = -100f;
        float calculateBelow = job.calculateHealthInsurance(valueBelow);
        assertEquals("Health Insurance below the range, 0", 0f, calculateBelow, 0.001f);


        // test case 2: value above the range (negative case)
        float valueAbove = 5000f;
        float calculateAbove = job.calculateHealthInsurance(valueAbove);
        assertEquals("Health Insurance above the range, return maxValue", maxValue, calculateAbove, 0.001f);


        // test case 3: value in the range
        float valueIn = 2000f;
        float calculateIn = job.calculateHealthInsurance(valueIn);
        assertEquals("Health Insurance within the range, return valueIn", valueIn, calculateIn, 0.001f);


    }

    /**
     * testCostOfLiving - negative value
     *
     */
    @Test
    public void testSetCostOfLivingNegative() {
        Job job = new Job();
        job.setCostOfLiving(-50f);
        // Negative cost of living should be clamped to 0.
        assertEquals("Cost of Living should be clamped to 0", 0f, job.getCostOfLiving(), 0.001f);
    }

    @Test
    public void testSetYearlySalaryNegative() {
        Job job = new Job();
        job.setYearlySalary(-100f);
        // Negative salary should be clamped to 0.
        assertEquals("Yearly Salary should be clamped to 0", 0f, job.getYearlySalary(), 0.001f);
    }

    @Test
    public void testSetYearlyBonusNegative() {
        Job job = new Job();
        job.setYearlyBonus(-50f);
        // Negative bonus should be clamped to 0.
        assertEquals("Yearly Bonus should be clamped to 0", 0f, job.getYearlyBonus(), 0.001f);

    }

    @Test
    public void testSetTuitionReimNegative() {
        Job job = new Job();
        job.setTuitionReimbursement(-1000f);
        // Negative tuition reimbursement should be clamped to 0.
        assertEquals("Tuition Reimbursement should be clamped to 0", 0f, job.getTuitionReimbursement(), 0.001f);
    }

    @Test
    public void testSetTuitionReimAboveMax() {
        Job job = new Job();
        job.setTuitionReimbursement(20000f);
        // Maximum allowed is 15,000.
        assertEquals("Tuition Reimbursement should be clamped to 15000", 15000f, job.getTuitionReimbursement(), 0.001f);
    }

    @Test
    public void testSetEmployeeDiscountNegative() {
        Job job = new Job();
        job.setYearlySalary(100000f);
        job.setEmployeeDiscount(-500f);
        // Negative discount should be clamped to 0.
        assertEquals("Employee Discount should be clamped to 0", 0f, job.getEmployeeDiscount(), 0.001f);
    }

    @Test
    public void testSetEmployeeDiscountAboveMax() {
        Job job = new Job();
        job.setYearlySalary(100000f);
        // Trying to set discount to 50000, but maximum allowed is  18000.
        job.setEmployeeDiscount(50000f);
        assertEquals("Employee Discount should be clamped to 18000", 18000f, job.getEmployeeDiscount(), 0.001f);
    }

    @Test
    public void testSetChildAdoptionAssistanceNegative() {
        Job job = new Job();
        job.setChildAdoptionAssistance(-1000f);
        // Negative child adoption assistance should be clamped to 0.
        assertEquals("Child Adoption Assistance should be clamped to 0", 0f, job.getChildAdoptionAssistance(), 0.001f);
    }

    @Test
    public void testSetChildAdoptionAssistanceAboveMax() {
        Job job = new Job();
        job.setChildAdoptionAssistance(50000f);
        // Maximum allowed is 30,000.
        assertEquals("Child Adoption Assistance should be clamped to 30000", 30000f, job.getChildAdoptionAssistance(), 0.001f);
    }




















}