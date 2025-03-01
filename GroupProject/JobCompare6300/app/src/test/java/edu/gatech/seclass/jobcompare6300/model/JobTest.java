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
     * check the value correctly.
     * Rule: Valid health insurance range:  in [0, (1000 + 0.02 * yearlySalary)].
     */

    @Test
    public void testCalculateHealthInsurance(){
        Job job = new Job ();
        job.setYearlySalary(150000f);
        float maxValue = 1000f + 0.02f * 150000f ;  // maxValue = 4000

        // test case 1: value below the range
        float valueBelow = -100f;
        float calculateBelow = job.calculateHealthInsurance(valueBelow);
        assertEquals("Health Insurance below the range, 0", 0f, calculateBelow, 0.001f);


        // test case 2: value above the range
        float valueAbove = 5000f;
        float calculateAbove = job.calculateHealthInsurance(valueAbove);
        assertEquals("Health Insurance above the range, return maxValue", maxValue, calculateAbove, 0.001f);


        // test case 3: value in the range
        float valueIn = 2000f;
        float calculateIn = job.calculateHealthInsurance(valueIn);
        assertEquals("Health Insurance within the range, return valueIn", valueIn, calculateIn, 0.001f);


    }








}