package lhm.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Patient {
    private final String patientId;
    private final String fullName;
    private final boolean walkInRequest;
    private final List<MedicalRecord> medicalHistory = new ArrayList<>();
    private final List<TreatmentCourse> treatmentCourses = new ArrayList<>();

    public Patient(String patientId, String fullName, boolean walkInRequest) {
        this.patientId = Objects.requireNonNull(patientId, "patientId cannot be null").trim();
        this.fullName = Objects.requireNonNull(fullName, "fullName cannot be null").trim();
        this.walkInRequest = walkInRequest;
    }

    public String getPatientId() { return patientId; }
    public String getFullName() { return fullName; }
    public boolean isWalkInRequest() { return walkInRequest; }

    public void addMedicalRecord(MedicalRecord record) {
        if (record != null) {
            medicalHistory.add(record);
        }
    }

    public List<MedicalRecord> getMedicalHistory() {
        return Collections.unmodifiableList(medicalHistory);
    }

    public void addTreatmentCourse(TreatmentCourse course) {
        if (course != null) {
            treatmentCourses.add(course);
        }
    }

    public List<TreatmentCourse> getTreatmentCourses() {
        return Collections.unmodifiableList(treatmentCourses);
    }

    @Override
    public String toString() {
        return fullName + " (" + patientId + ", " + (walkInRequest ? "Walk-In" : "Online") + ")";
    }
}