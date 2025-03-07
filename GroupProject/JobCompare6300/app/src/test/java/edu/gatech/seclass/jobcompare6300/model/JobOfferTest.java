package edu.gatech.seclass.jobcompare6300.model;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;


public class JobOfferTest {

    private JobOffer baseJobOffer;

    @Before
    public void setUP(){
        // create a JobOffer object with valid default value
        baseJobOffer = new JobOffer(
                "Data Scientist",
                "Verily",
                "San Francisco",
                "CA",
                100.0f,         // cost of living
                180000.0f,      // yearly salary
                15000.0f,       // yearly bonus
                5000.0f,        // tuition reimbursement
                1000.0f,        // health insurance
                1500.0f,        // employee discount
                2000.0f,        // child adoption assistance
                false,          // current job flag
                "LinkedIn",     // offer source
                1735689600000L, // validUntil timestamp
                "Pending"       // status
        );
    }

    @After
    public void tearDown(){
        baseJobOffer = null; // clean up
    }



    /**
     * JO-1A: Inheritance of Job
     */
    @Test
    public void testJobOfferInheritance() {
        //  Validate inherited Job methods.
        assertNotNull("Baseline JobOffer should not be null", baseJobOffer);
        assertEquals("Title should match", "Data Scientist", baseJobOffer.getTitle());
        assertEquals("Company should match", "Verily", baseJobOffer.getCompany());
        assertEquals("City should match", "San Francisco", baseJobOffer.getCity());
        assertEquals("State should match", "CA", baseJobOffer.getState());
        assertEquals("Cost of Living should match", 100.0f, baseJobOffer.getCostOfLiving(), 0.001f);
        assertEquals("Yearly Salary should match", 180000.0f, baseJobOffer.getYearlySalary(), 0.001f);
        assertEquals("Yearly Bonus should match", 15000.0f, baseJobOffer.getYearlyBonus(), 0.001f);
        assertEquals("Tuition Reimbursement should match", 5000.0f, baseJobOffer.getTuitionReimbursement(), 0.001f);
        assertEquals("Health Insurance should match", 1000.0f, baseJobOffer.getHealthInsurance(), 0.001f);
        assertEquals("Employee Discount should match", 1500.0f, baseJobOffer.getEmployeeDiscount(), 0.001f);
        assertEquals("Child Adoption Assistance should match", 2000.0f, baseJobOffer.getChildAdoptionAssistance(), 0.001f);
        assertEquals("Current job flag should match", false, baseJobOffer.isCurrentJob());

        // Validate JobOffer-specific fields.
        assertEquals("Offer source should match", "LinkedIn", baseJobOffer.getOfferSource());
        assertEquals("Valid until timestamp should match", 1735689600000L, baseJobOffer.getValidUntil());
        assertEquals("Status should match", "Pending", baseJobOffer.getStatus());
        System.out.println("Test Pass, JO-1A testJobOfferInheritance.");


    }

    /**
     * JO-1B1
     * negative Test 1: Invalid value  (set to negative value)
     */

    @Test
    public void testJobOffer_InvalidValue() {
        JobOffer jobOffer = new JobOffer(
                baseJobOffer.getTitle(),
                baseJobOffer.getCompany(),
                baseJobOffer.getCity(),
                baseJobOffer.getState(),
                baseJobOffer.getCostOfLiving(),
                baseJobOffer.getYearlySalary(),
                baseJobOffer.getYearlyBonus(),
                baseJobOffer.getTuitionReimbursement(),
                baseJobOffer.getHealthInsurance(),
                baseJobOffer.getEmployeeDiscount(),
                baseJobOffer.getChildAdoptionAssistance(),
                baseJobOffer.isCurrentJob(),
                baseJobOffer.getOfferSource(),
                baseJobOffer.getValidUntil(),
                baseJobOffer.getStatus()
        );
        jobOffer.setCostOfLiving(-50f);  //  Set an invalid (negative) cost of living.
        jobOffer.setYearlyBonus(-50f);  //  Set an invalid (negative) yearly bonus
        jobOffer.setEmployeeDiscount(-50f);


        assertEquals("Cost of Living should be  0 when set to a negative value",
                0f, jobOffer.getCostOfLiving(), 0.001f);
        assertEquals("Yearly Bonus should be  0 when set to a negative value",
                0f, jobOffer.getYearlyBonus(), 0.001f);
        assertEquals("Employee discount should be  0 when negative",
                0f, jobOffer.getEmployeeDiscount(), 0.001f);
        System.out.println("Test Pass, JO-1B1 testJobOffer_InvalidValue.");
    }

    /**
     * JO-1B2 negative test : value above range
     */
    @Test
    public void testJobOffer_AboveRange() {
        JobOffer jobOffer = new JobOffer(
                baseJobOffer.getTitle(),
                baseJobOffer.getCompany(),
                baseJobOffer.getCity(),
                baseJobOffer.getState(),
                baseJobOffer.getCostOfLiving(),
                baseJobOffer.getYearlySalary(),
                baseJobOffer.getYearlyBonus(),
                baseJobOffer.getTuitionReimbursement(),
                baseJobOffer.getHealthInsurance(),
                baseJobOffer.getEmployeeDiscount(),
                baseJobOffer.getChildAdoptionAssistance(),
                baseJobOffer.isCurrentJob(),
                baseJobOffer.getOfferSource(),
                baseJobOffer.getValidUntil(),
                baseJobOffer.getStatus()
        );

        // Maximum allowed discount is 18% of 180,000
        float maxAllowedDiscount = 0.18f * 180000f;  // 32400
        jobOffer.setEmployeeDiscount(50000); // invalid input

        // The setter should clamp the employee discount to the maximum allowed value.
        assertEquals("Employee discount should be clamped to the maximum allowed value",
                maxAllowedDiscount, jobOffer.getEmployeeDiscount(), 0.001f);

        System.out.println("Test Pass, JO-1B2 testJobOffer_AboveRange.");
    }
}






