package edu.gatech.seclass.jobcompare6300.model;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */

public class
ComparisonSettingTest {

    /**
     * CS-1 Instantiation.
     * Verify that creating a ComparisonSettings object defaults weights properly
     */

    @Test
    public void testDefaultInstantiation() {
        ComparisonSettings settings = new ComparisonSettings();

        assertEquals("User Settings", settings.getRemarkName());
        assertEquals(1,settings.getSalaryWeight());
        assertEquals(1, settings.getBonusWeight());
        assertEquals(1,settings.getTuitionWeight());
        assertEquals(1, settings.getHealthInsuranceWeight());
        assertEquals(1, settings.getDiscountWeight()); // Employee discount
        assertEquals(1, settings.getAdoptionWeight());
        System.out.println("Test Pass, CS-1 testDefaultInstantiation.");

    }

    /**
     * CS-2A: Attribute Update
     */
    @Test
    public void testAttributeUpdate(){
        ComparisonSettings settings = new ComparisonSettings();

        // Set initial weight values
        settings.setSalaryWeight(5);
        settings.setBonusWeight(3);
        settings.setTuitionWeight(2);
        settings.setHealthInsuranceWeight(4);
        settings.setDiscountWeight(1);
        settings.setAdoptionWeight(2);

        // Adjust weight
        settings.setSalaryWeight(-3);    // Should be 0 min 0
        settings.setBonusWeight(12);       // Should be 9 (max 9)
        settings.setAdoptionWeight(8);


        // Verify the  values.
        assertEquals(0, settings.getSalaryWeight());
        assertEquals(9, settings.getBonusWeight());
        assertEquals(8, settings.getAdoptionWeight());

        System.out.println("Test Pass, CS-2A testAttributeUpdate.");

    }

    /**
     * CS-2B
     * negative test: parameter clamping
     * verify that out of bound values will be clamped to the correct range.
     */
    @Test
    public void testAttributeUpdateNegative(){
        ComparisonSettings settings = new ComparisonSettings();

        // Set initial weight values
        settings.setSalaryWeight(-5);
        settings.setBonusWeight(10);
        settings.setTuitionWeight(-10);
        settings.setHealthInsuranceWeight(15);
        settings.setDiscountWeight(-6);
        settings.setAdoptionWeight(100);

        // Assert
        assertEquals("Salary weight should be 0", 0, settings.getSalaryWeight());
        assertEquals("Bonus weight should be 9", 9, settings.getBonusWeight());
        assertEquals("Tuition weight should be  0", 0, settings.getTuitionWeight());
        assertEquals("Health insurance weight should be 9", 9, settings.getHealthInsuranceWeight());
        assertEquals("Discount weight should be 0", 0, settings.getDiscountWeight());
        assertEquals("Adoption weight should be  9", 9, settings.getAdoptionWeight());
        System.out.println("Test Pass, CS-2B testAttributeUpdateNegative.");
    }

}