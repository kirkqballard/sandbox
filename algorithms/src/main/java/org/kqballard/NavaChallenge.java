package org.kqballard;
import java.util.*;

/*
Note: Approach this as though it will be (eventually) promoted to production
Consider testability
Be thoughtful of scalability
Strategize around where this may fit in the broader scope of a full application
You are working with an agency to implement their Medicaid eligibility logic, with a simplified set of rules

An applicant is eligible for Medicaid if (any is true):

Their age is under 18, or 65 and older
Their income is below the threshold for their household size
Income thresholds:

1 person: $18,000
2 people: $24,000
3 people: $30,000
4+ people: $36,000
Additional rules:

If an applicant is pregnant, they are eligible regardless of income

If the applicant has a disability, their income threshold is increased by $5,000

Your Initial Task: Implement a function that takes an applicant record and determines Medicaid eligibility for an individual applicant.

A Realistic Approach: Implement a rules engine in which eligibility rules can be swapped out, modified, and tested.
 */
/*
 * To execute Java, please define "static void main" on a class
 * named Solution.
 *
 * If you need more classes, simply define them inline.
 */

class NavaChallenge {

    interface Rule {
        boolean isEligible(Applicant a);
    }

//    private static final Map<String, NavaChallenge.Rule> RULES = Map.of(
//            "age", NavaChallenge::ageEligibile,
//            "pregnancy", NavaChallenge::pregnancyEligible,
//            "income", NavaChallenge::incomeEligible,
//            "disabled", NavaChallenge::disabledEligible
//    );

    private static final Set<NavaChallenge.Rule> RULES = Set.of(
            NavaChallenge::ageEligibile,
            NavaChallenge::pregnancyEligible,
            NavaChallenge::incomeEligible,
            NavaChallenge::disabledEligible
    );

    private static int incomeThreshold(int householdSize) {
        if (householdSize < 1) {
            throw new IllegalArgumentException("Household size must be greater than 0");
        }
        return INCOME_THRESHOLDS.get(Math.min(householdSize, MAX_HOUSEHOLD_SIZE));
    }

    private static boolean incomeEligible(Applicant applicant) {
        return applicant.income <= incomeThreshold(applicant.householdSize);
    }

    private static boolean disabledEligible(Applicant applicant) {
        return applicant.disabled
                && applicant.income <= incomeThreshold(applicant.householdSize) + 5000;
    }

    private static boolean pregnancyEligible(Applicant applicant) {
        return applicant.pregnant;
    }

    private static boolean ageEligibile(Applicant applicant) {
        return applicant.age < 18 || applicant.age >= 65;
    }

    private static final Map<Integer, Integer> INCOME_THRESHOLDS = Map.of(
            1, 18000,
            2, 24000,
            3, 30000,
            4, 36000
    );

    private static final int MAX_HOUSEHOLD_SIZE =
            INCOME_THRESHOLDS.keySet().stream()
                    .max(Integer::compareTo)
                    .orElseThrow(() -> new IllegalStateException("Income thresholds must not be empty"));

    public static void main(String[] args) {
        List<Applicant> applicants = new ArrayList<>(List.of(
                new Applicant("B. Evans", 70, 3, 25000, false, false, "A00001", "legacy_portal"),
                new Applicant("S. Tompkins", 25, 1, 20000, false, false, "A00002", "mobile_app"),
                new Applicant("R. Johnson", 34, 2, 53000, true, false, "A00003", "walk_in_center"),
                new Applicant("P. Venter", 59, 3, 34000, false, true, "A00004", "call_center"),
                new Applicant("F. Smith", 34, 5, 37000, false, false, "A00005", "web_portal")
        ));

        applicants.forEach(a -> System.out.println("Name: " + a.name + ": " + RULES.stream().anyMatch(r -> r.isEligible(a))));

//        for (Applicant a : applicants) {
//            RULES.stream().filter((rule) -> rule.isEligible(a));
//            .forEach((rule) -> System.out.println("Name: " + a.name + ": " + rule));
//            ));
//        }
//
        // Leave this here so candidates can later use thresholds if needed
        // System.out.println("Thresholds: " + INCOME_THRESHOLDS);
    }

//    static boolean isEligible(Applicant a) {
//
//        // Rules are
//        // under 18 or 65+
//        if (a.pregnant || a.age< 18 || a.age >= 65 || (INCOME_THRESHOLDS.get(a.householdSize) != null && a.income <= INCOME_THRESHOLDS.get(a.householdSize)) ||
//                (a.disabled && a.withinDisabledThreshold())) {
//            // in the income threshold for householdSize
//            // pregnant
//            // if threshohold + 5000 and disabled
//            return true;
//        }
//        return false;
//    }

    // Simple POJO for applicants
    static class Applicant {
        String name;
        int age;
        int householdSize;
        int income;
        boolean pregnant;
        boolean disabled;
        String applicationId;
        String sourceSystem;

        Applicant(String name, int age, int householdSize, int income,
                  boolean pregnant, boolean disabled, String applicationId, String sourceSystem) {
            this.name = name;
            this.age = age;
            this.householdSize = householdSize;
            this.income = income;
            this.pregnant = pregnant;
            this.disabled = disabled;
            this.applicationId = applicationId;
            this.sourceSystem = sourceSystem;
        }
        boolean withinDisabledThreshold() {
            return false;
        }
    }
}
