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
        float actualAYS = job.getAdjustedYearlySalary();

        assertEquals("Adjusted Yearly salary should match", expectAYS, actualAYS, 0.001f);
        System.out.println("Test Pass: J1 testGETAYS: Expected AYS: " + expectAYS + ", Actual AYS: " + actualAYS);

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
        float actualAYB = job.getAdjustedYearlyBonus();
        assertEquals("Adjusted Yearly Bonus should match", expectAYB, actualAYB, 0.001f);
        System.out.println("Test Pass: J2 testGetAYB: Expected AYB: " + expectAYB + ", Actual AYB: " + actualAYB);

    }

    /**
     * J-3: calculateHealthInsurance()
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

        System.out.println("Test Pass: J3 testCalculateHealthInsurance");


    }

    /**
     * J-4B
     *
     */
    @Test
    public void testvaluerangeForJob() {
        Job job = new Job();

        // Test negative cost of living.
        job.setCostOfLiving(-50f);
        assertEquals("Cost of Living should be clamped to 0", 0f, job.getCostOfLiving(), 0.001f);

        // Test negative yearly salary.
        job.setYearlySalary(-100f);
        assertEquals("Yearly Salary should be clamped to 0", 0f, job.getYearlySalary(), 0.001f);

        // Test negative yearly bonus.
        job.setYearlyBonus(-50f);
        assertEquals("Yearly Bonus should be clamped to 0", 0f, job.getYearlyBonus(), 0.001f);

        // Test negative tuition reimbursement.
        job.setTuitionReimbursement(-1000f);
        assertEquals("Tuition Reimbursement should be clamped to 0", 0f, job.getTuitionReimbursement(), 0.001f);

        // Test tuition reimbursement above maximum.
        job.setTuitionReimbursement(20000f);
        assertEquals("Tuition Reimbursement should be clamped to 15000", 15000f, job.getTuitionReimbursement(), 0.001f);

        // Test negative employee discount.
        job.setYearlySalary(100000f);
        job.setEmployeeDiscount(-500f);
        assertEquals("Employee Discount should be clamped to 0", 0f, job.getEmployeeDiscount(), 0.001f);

        // Test employee discount above maximum.
        job.setEmployeeDiscount(50000f);
        float maxAllowedDiscount = 0.18f * 100000f;  // should be 18000 for a 100,000 salary.
        assertEquals("Employee Discount should be clamped to 18000", maxAllowedDiscount, job.getEmployeeDiscount(), 0.001f);

        // Test negative child adoption assistance.
        job.setChildAdoptionAssistance(-1000f);
        assertEquals("Child Adoption Assistance should be clamped to 0", 0f, job.getChildAdoptionAssistance(), 0.001f);

        // Test child adoption assistance above maximum.
        job.setChildAdoptionAssistance(50000f);
        assertEquals("Child Adoption Assistance should be clamped to 30000", 30000f, job.getChildAdoptionAssistance(), 0.001f);

        System.out.println("Test Pass: J4 testvaluerangeForJob");
    }






}