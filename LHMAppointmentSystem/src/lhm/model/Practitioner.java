package lhm.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Practitioner {
    private final String practitionerId;
    private final String name;
    private final String specialization;
    private boolean available;
    private final List<LocalDateTime> bookedSlots = new ArrayList<>();

    public Practitioner(String practitionerId, String name, String specialization, boolean available) {
        this.practitionerId = Objects.requireNonNull(practitionerId, "practitionerId cannot be null").trim();
        this.name = Objects.requireNonNull(name, "name cannot be null").trim();
        this.specialization = Objects.requireNonNull(specialization, "specialization cannot be null").trim();
        this.available = available;
    }

    public String getPractitionerId() { return practitionerId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public boolean isSlotAvailable(LocalDateTime slot) {
        return available && slot != null && !bookedSlots.contains(slot);
    }

    public boolean bookSlot(LocalDateTime slot) {
        if (!isSlotAvailable(slot)) {
            return false;
        }
        bookedSlots.add(slot);
        return true;
    }

    public List<LocalDateTime> getBookedSlots() {
        return Collections.unmodifiableList(bookedSlots);
    }

    @Override
    public String toString() {
        return name + " (" + practitionerId + ", " + specialization + ")";
    }
}