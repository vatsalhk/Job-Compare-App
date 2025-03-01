package edu.gatech.seclass.jobcompare6300.model;

import org.junit.Test;

import static org.junit.Assert.*;


public class JobOfferTest {

    /**
     * JO-1: Inheritance of Job
     * Purpose: Confirm that JobOffer inherits and uses Job methods properly.
     * Steps:
     *   1. Instantiate JobOffer with specific attributes.
     *   2. Call inherited methods (e.g., getTitle(), getCompany(), getYearlySalary()).
     * Expected Result: The inherited methods return the values provided.
     */
    @Test
    public void testJobOfferInheritance() {
        // Define values for Job fields.
        String title = "Data Scientist";
        String company = "Verily";
        String city = "San Francisco";
        String state = "CA";
        float costOfLiving = 100.0f;
        float yearlySalary = 180000.0f;
        float yearlyBonus = 15000.0f;
        float tuitionReimbursement = 5000.0f;
        float healthInsurance = 1000.0f;
        float employeeDiscount = 1500.0f;
        float childAdoptionAssistance = 2000.0f;
        boolean currentJob = false;

        // Additional JobOffer-specific fields.
        String offerSource = "LinkedIn";
        long validUntil =  1735689600000L; // in millis timestamp
        String status = "Pending";

        // Create a JobOffer instance
        JobOffer jobOffer = new JobOffer(
                title,
                company,
                city,
                state,
                costOfLiving,
                yearlySalary,
                yearlyBonus,
                tuitionReimbursement,
                healthInsurance,
                employeeDiscount,
                childAdoptionAssistance,
                currentJob,
                offerSource,
                validUntil,
                status
        );

        //  Validate inherited Job methods.
        assertEquals("Title should match", title, jobOffer.getTitle());
        assertEquals("Company should match", company, jobOffer.getCompany());
        assertEquals("City should match", city, jobOffer.getCity());
        assertEquals("State should match", state, jobOffer.getState());
        assertEquals("Cost of Living should match", costOfLiving, jobOffer.getCostOfLiving(), 0.001);
        assertEquals("Yearly Salary should match", yearlySalary, jobOffer.getYearlySalary(), 0.001);
        assertEquals("Yearly Bonus should match",  yearlyBonus,jobOffer.getYearlyBonus(),0.001);
        assertEquals("Yearly Bonus should match",  yearlyBonus,jobOffer.getYearlyBonus(),0.001);
        assertEquals("Yearly Tuition Reimbursement should match",  tuitionReimbursement,jobOffer.getTuitionReimbursement(),0.001);
        assertEquals("Yearly Health Insurance should match",  healthInsurance,jobOffer.getHealthInsurance(),0.001);
        assertEquals("Yearly Employee Discount should match",  employeeDiscount,jobOffer.getEmployeeDiscount(),0.001);
        assertEquals("Yearly Child Adoption Assistance should match",  childAdoptionAssistance,jobOffer.getChildAdoptionAssistance(),0.001);
        assertEquals("Current job flag should match", currentJob, jobOffer.isCurrentJob());

        // Assert: Validate JobOffer-specific methods.
        assertEquals("Offer source should match", offerSource, jobOffer.getOfferSource());
        assertEquals("Valid until timestamp should match", validUntil, jobOffer.getValidUntil());
        assertEquals("Status should match", status, jobOffer.getStatus());
    }

    /**
     * negative Test 1: Invalid value : cost of Living (set to negative value)
     */

    @Test
    public void testJobOffer_InvalidValue() {
        // Arrange: Create a JobOffer instance with valid values.
        JobOffer jobOffer = new JobOffer(
                "Data Scientist",
                "Verily",
                "San Francisco",
                "CA",
                100.0f,         // initial valid cost of living
                180000.0f,
                15000.0f,
                5000.0f,
                1000.0f,
                1500.0f,
                2000.0f,
                false,
                "LinkedIn",
                1735689600000L,
                "Pending"
        );


        jobOffer.setCostOfLiving(-50f);  //  Set an invalid (negative) cost of living.
        jobOffer.setYearlyBonus(-50f);  //  Set an invalid (negative) yearly bonus


        assertEquals("Cost of Living should be  0 when set to a negative value",
                0f, jobOffer.getCostOfLiving(), 0.001f);
        assertEquals("Yearly Bonus should be  0 when set to a negative value",
                0f, jobOffer.getYearlyBonus(), 0.001f);
    }

    /**
     * negative Test 2: passing null value to JobOffer will throw a NullPointerException
     */

    @Test(expected = NullPointerException.class)
    public void testJobOffer_Null(){
        JobOffer jobOffer = new JobOffer(
                "Data Scientist",
                "Verily",
                "San Francisco",
                "CA",
                100.0f,
                180000.0f,
                15000.0f,
                5000.0f,
                1000.0f,
                1500.0f,
                2000.0f,
                false,
                null,
                1735689600000L,
                "Pending"

        );
        // Assert that the getter returns null
        assertNull("Offer source should be null", jobOffer.getOfferSource());


    }

    /**
     * negative test 3: Provide a negative employee discount value.
     */
    @Test
    public void testJobOffer_NegativeEmployeeDiscount() {
        JobOffer jobOffer = new JobOffer(
                "Data Scientist",
                "Verily",
                "San Francisco",
                "CA",
                100.0f,
                180000.0f,
                15000.0f,
                5000.0f,
                1000.0f,
                1500f,
                2000.0f,
                false,
                "LinkedIn",
                1735689600000L,
                "Pending"
        );

        jobOffer.setEmployeeDiscount(-50f);


        assertEquals("Employee discount should be  0 when negative",
                0f, jobOffer.getEmployeeDiscount(), 0.001f);
    }

    /**
     * negative test 4: provide an employee discount value above the allowed maximum.
     */
    @Test
    public void testJobOffer_EmployeeDiscountAboveRange() {
        JobOffer jobOffer = new JobOffer(
                "Data Scientist",
                "Verily",
                "San Francisco",
                "CA",
                100.0f,
                180000.0f,
                15000.0f,
                5000.0f,
                1000.0f,
                1500f,
                2000.0f,
                false,
                "LinkedIn",
                1735689600000L,
                "Pending"
        );

        // Maximum allowed discount is 18% of 180,000
        float maxAllowedDiscount = 0.18f * 180000f;  // 32400
        jobOffer.setEmployeeDiscount(50000); // invalid input

        // The setter should clamp the employee discount to the maximum allowed value.
        assertEquals("Employee discount should be clamped to the maximum allowed value",
                maxAllowedDiscount, jobOffer.getEmployeeDiscount(), 0.001f);
    }
}






