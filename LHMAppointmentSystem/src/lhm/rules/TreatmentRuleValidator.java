package lhm.rules;

import lhm.model.Patient;
import lhm.model.Practitioner;
import lhm.model.TreatmentCourse;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TreatmentRuleValidator {
    public List<String> validatePreConditions(Patient patient, Practitioner practitioner,
                                              LocalDateTime slot, TreatmentCourse course) {
        List<String> errors = new ArrayList<>();
        if (patient == null) {
            errors.add("Patient is required.");
        }
        if (practitioner == null || !practitioner.isSlotAvailable(slot)) {
            errors.add("Practitioner slot unavailable.");
        }
        if (course == null) {
            errors.add("TreatmentCourse is required.");
        } else {
            if (course.getEstimatedCost() == null || course.getEstimatedCost().signum() <= 0) {
                errors.add("Estimated cost must be positive.");
            }
            if (course.getPaymentMethod() == null || !course.getPaymentMethod().validatePaymentDetails()) {
                errors.add("Valid payment method is required.");
            }
        }
        return errors;
    }

    public List<String> validateCourseActivationRules(TreatmentCourse course) {
        List<String> errors = new ArrayList<>();
        if (course == null) {
            errors.add("TreatmentCourse is required.");
            return errors;
        }
        if (!course.isAllergyCheckCompleted()) {
            errors.add("Allergy check not completed.");
        }
        if (!course.isCostAgreedByClient()) {
            errors.add("Client cost agreement missing.");
        }
        if (course.getStatus() == TreatmentCourse.Status.ACTIVE
                && course.getFinalCost().compareTo(course.getEstimatedCost()) < 0) {
            errors.add("Final cost below estimated cost.");
        }
        return errors;
    }
}