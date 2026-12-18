package lhm.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class MedicalRecord {
    private final String recordId;
    private final LocalDate recordDate;
    private final String category;
    private final String summary;
    private final List<String> allergies;

    public MedicalRecord(String recordId, LocalDate recordDate, String category,
                         String summary, List<String> allergies) {
        this.recordId = Objects.requireNonNull(recordId, "recordId cannot be null").trim();
        this.recordDate = Objects.requireNonNull(recordDate, "recordDate cannot be null");
        this.category = Objects.requireNonNull(category, "category cannot be null").trim();
        this.summary = Objects.requireNonNull(summary, "summary cannot be null").trim();
        this.allergies = allergies == null ? new ArrayList<>() : new ArrayList<>(allergies);
    }

    public String getRecordId() { return recordId; }
    public LocalDate getRecordDate() { return recordDate; }
    public String getCategory() { return category; }
    public String getSummary() { return summary; }
    public List<String> getAllergies() { return Collections.unmodifiableList(allergies); }

    @Override
    public String toString() {
        return recordId + " (" + recordDate + ", " + category + "): "
                + summary + " [Allergies: " + allergies + "]";
    }
}