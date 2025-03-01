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
     * Steps:
     * 1. Instantiate ComparisonSettings without parameters
     * 2. Check default attribute values (salaryWeight=1, bonusWeight=1, etc.)
     * Expect: Default values are set as document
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

    }

    /**
     * CS-2: Attribute Update
     * Confirm that attributes can be updated correctly and that the clamping logic works.
     * Steps:
     * 1. Instantiate ComparisonSettings
     * 2. Set weight attributes to new values
     * 3. Validate updated attributes
     * Steps:
     * Updated values reflect correctly in the instance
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




    }

}