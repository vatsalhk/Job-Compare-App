package edu.gatech.seclass.jobcompare6300.service;

import java.util.List;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

import edu.gatech.seclass.jobcompare6300.model.Job;
import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;

public class JobRanker {
    private final ComparisonSettings settings;

    public JobRanker(ComparisonSettings settings) {
        this.settings = settings;
    }

    public List<Job> rankJobsByScore(List<Job> jobs) {
        jobs.sort(Comparator.comparingDouble(this::calculateScore).reversed());
        return jobs;
    }

    public Map<Float, List<Job>> rankJobsByScoreMap(List<Job> jobs) {
        return jobs.stream()
                .collect(Collectors.groupingBy(
                        this::calculateScore, // key: Score
                        Collectors.toList()   // value: Job List
                ))
                .entrySet()
                .stream()
                .sorted((e1, e2) -> Float.compare(e2.getKey(), e1.getKey())) // descending order
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new // maintain insertion order
                ));
    }

    public float calculateScore(Job job) {
        // acquire the weights from the settings
        int salaryWeight = settings.getSalaryWeight();
        int bonusWeight = settings.getBonusWeight();
        int tuitionWeight = settings.getTuitionWeight();
        int healthInsuranceWeight = settings.getHealthInsuranceWeight();
        int discountWeight = settings.getDiscountWeight();
        int adoptionWeight = settings.getAdoptionWeight();


        float AYS = job.getAdjustedYearlySalary();
        float AYB = job.getAdjustedYearlyBonus();
        float TR = job.getTuitionReimbursement();
        float HI = job.calculateHealthInsurance(job.getHealthInsurance());
        float EPSD = job.getEmployeeDiscount();
        float CAA = job.getChildAdoptionAssistance() / 5;

        int totalWeight = salaryWeight + bonusWeight + tuitionWeight +
                healthInsuranceWeight + discountWeight + adoptionWeight;
        if (totalWeight == 0) {
            totalWeight = 1;
        }

        return (salaryWeight * AYS +
                bonusWeight * AYB +
                tuitionWeight * TR +
                healthInsuranceWeight * HI +
                discountWeight * EPSD +
                adoptionWeight * CAA) / totalWeight;
    }
}
