package edu.gatech.seclass.jobcompare6300.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * Represents a job offer, extending from Job.
 * This class is stored in its own "job_offers" table.
 *
 * Note: Inheritance with Room can be tricky.
 * Here, we simply reuse fields/methods from Job,
 * but also declare a separate primary key (offerId).
 */
@Entity(tableName = "job_offers")
public class JobOffer extends Job {

    /**
     * An optional field indicating the source of the offer
     * (e.g., "LinkedIn", "Recruiter", "Referral", etc.)
     */
    private String offerSource;

    /**
     * Unix timestamp or any long value representing
     * the date/time when the offer expires.
     */
    private long validUntil;

    /**
     * Indicates whether this offer is accepted, pending, declined, etc.
     * You could also store an enum or string depending on your design.
     */
    private String status;

    // -----------------------------------------------
    // Constructors
    // -----------------------------------------------

    public JobOffer() {
        // Default constructor required by Room.
        // Calls Job() constructor implicitly.
        super();
    }

    // Room should ignore this constructor
    @Ignore
    public JobOffer(
            String title,
            String company,
            String city,
            String state,
            float costOfLiving,
            float yearlySalary,
            float yearlyBonus,
            float tuitionReimbursement,
            float healthInsurance,
            float employeeDiscount,
            float childAdoptionAssistance,
            boolean currentJob,
            String offerSource,
            long validUntil,
            String status
    ) {
        // Reuse the parent constructor for shared fields
        super(
                title, company, city, state,
                costOfLiving, yearlySalary, yearlyBonus,
                tuitionReimbursement, healthInsurance,
                employeeDiscount, childAdoptionAssistance,
                currentJob
        );
        this.offerSource = offerSource;
        this.validUntil = validUntil;
        this.status = status;
    }

    // -----------------------------------------------
    // Getters & Setters
    // -----------------------------------------------

    public String getOfferSource() {
        return offerSource;
    }

    public void setOfferSource(String offerSource) {
        this.offerSource = offerSource;
    }

    public long getValidUntil() {
        return validUntil;
    }

    public void setValidUntil(long validUntil) {
        this.validUntil = validUntil;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

