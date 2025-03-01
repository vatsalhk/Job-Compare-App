package edu.gatech.seclass.jobcompare6300.model;

import org.junit.Test;

import static org.junit.Assert.*;


public class JobOfferTest {
    @Test

    /**
     * JO-1: Inheritance of Job
     * Purpose: Confirm that JobOffer inherits and uses Job methods properly.
     * Steps:
     *   1. Instantiate JobOffer with specific attributes.
     *   2. Call inherited methods (e.g., getTitle(), getCompany(), getYearlySalary()).
     * Expected Result: The inherited methods return the values provided.
     */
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

        // Assert: Validate inherited Job methods.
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




}