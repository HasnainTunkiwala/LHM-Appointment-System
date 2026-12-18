package lhm.service;

import lhm.model.MedicalRecord;
import lhm.model.Patient;
import lhm.model.Practitioner;
import lhm.model.TreatmentCourse;
import lhm.rules.TreatmentRuleValidator;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class AppointmentTreatmentService {
    private final TreatmentRuleValidator validator;

    public AppointmentTreatmentService(TreatmentRuleValidator validator) {
        this.validator = Objects.requireNonNull(validator, "validator cannot be null");
    }

    public List<MedicalRecord> retrieveMedicalHistoryAndAllergies(Patient patient) {
        return Objects.requireNonNull(patient, "patient cannot be null").getMedicalHistory();
    }

    public boolean requestAppointmentAndStartCourse(Patient patient, Practitioner practitioner,
                                                  LocalDateTime slot, TreatmentCourse course,
                                                  boolean clientAgreesToEstimate) {
        List<String> pre = validator.validatePreConditions(patient, practitioner, slot, course);
        if (!pre.isEmpty()) {
            throw new IllegalStateException("Pre-condition failed: " + String.join("; ", pre));
        }
        if (!practitioner.bookSlot(slot)) {
            throw new IllegalStateException("Practitioner double-booking prevented for slot: " + slot);
        }

        retrieveMedicalHistoryAndAllergies(patient);
        course.markAllergyCheckCompleted(true);
        course.agreeToCostEstimate(clientAgreesToEstimate);

        boolean started = course.startCourse();
        if (started) {
            patient.addTreatmentCourse(course);
            List<String> post = validator.validateCourseActivationRules(course);
            if (!post.isEmpty()) {
                throw new IllegalStateException("Post-condition failed: " + String.join("; ", post));
            }
        }
        return started;
    }
}