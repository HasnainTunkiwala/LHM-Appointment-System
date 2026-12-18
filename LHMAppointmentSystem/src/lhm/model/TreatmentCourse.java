package lhm.model;

import lhm.payment.IPaymentMethod;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class TreatmentCourse {
    public enum Status { PENDING_APPROVAL, ACTIVE, COMPLETED, CANCELLED }

    private final String courseId;
    private final Patient patient;
    private final Practitioner practitioner;
    private final IPaymentMethod paymentMethod;
    private final List<String> serviceItems = new ArrayList<>();

    private BigDecimal estimatedCost;
    private BigDecimal finalCost = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    private LocalDate startDate;
    private LocalDate completionDate;
    private int durationDays;
    private boolean costAgreedByClient;
    private boolean allergyCheckCompleted;
    private Status status = Status.PENDING_APPROVAL;

    public TreatmentCourse(String courseId, Patient patient, Practitioner practitioner,
                           IPaymentMethod paymentMethod, BigDecimal estimatedCost,
                           LocalDate startDate, int durationDays) {
        this.courseId = Objects.requireNonNull(courseId, "courseId cannot be null").trim();
        this.patient = Objects.requireNonNull(patient, "patient cannot be null");
        this.practitioner = Objects.requireNonNull(practitioner, "practitioner cannot be null");
        this.paymentMethod = Objects.requireNonNull(paymentMethod, "paymentMethod cannot be null");
        setEstimatedCost(estimatedCost);
        this.startDate = Objects.requireNonNull(startDate, "startDate cannot be null");
        setDurationDays(durationDays);
    }

    public String getCourseId() { return courseId; }
    public Patient getPatient() { return patient; }
    public Practitioner getPractitioner() { return practitioner; }
    public IPaymentMethod getPaymentMethod() { return paymentMethod; }
    public List<String> getServiceItems() { return Collections.unmodifiableList(serviceItems); }

    public void addServiceItem(String item) {
        if (item != null && !item.isBlank()) {
            serviceItems.add(item.trim());
        }
    }

    public BigDecimal getEstimatedCost() { return estimatedCost; }

    public final void setEstimatedCost(BigDecimal estimatedCost) {
        if (estimatedCost == null || estimatedCost.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Estimated cost must be positive.");
        }
        this.estimatedCost = estimatedCost.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getFinalCost() { return finalCost; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getCompletionDate() { return completionDate; }
    public int getDurationDays() { return durationDays; }

    public final void setDurationDays(int durationDays) {
        if (durationDays <= 0) {
            throw new IllegalArgumentException("Duration must be at least 1 day.");
        }
        this.durationDays = durationDays;
    }

    public boolean isCostAgreedByClient() { return costAgreedByClient; }
    public void agreeToCostEstimate(boolean agreed) { this.costAgreedByClient = agreed; }
    public boolean isAllergyCheckCompleted() { return allergyCheckCompleted; }
    public void markAllergyCheckCompleted(boolean completed) { this.allergyCheckCompleted = completed; }
    public Status getStatus() { return status; }

    public BigDecimal calculateTotalWithPayment() {
        return estimatedCost.add(paymentMethod.calculateSurcharge(estimatedCost))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public boolean startCourse() {
        if (!allergyCheckCompleted) {
            throw new IllegalStateException("Allergy check must be completed first.");
        }
        if (!costAgreedByClient) {
            throw new IllegalStateException("Client must agree to estimated cost first.");
        }
        BigDecimal total = calculateTotalWithPayment();
        if (!paymentMethod.processPayment(total)) {
            return false;
        }
        this.finalCost = total;
        this.status = Status.ACTIVE;
        return true;
    }

    public void completeCourse(LocalDate endDate, BigDecimal recordedFinalCost) {
        this.completionDate = Objects.requireNonNull(endDate, "endDate cannot be null");
        if (recordedFinalCost != null) {
            this.finalCost = recordedFinalCost.setScale(2, RoundingMode.HALF_UP);
        }
        this.status = Status.COMPLETED;
    }

    @Override
    public String toString() {
        return courseId + " [" + status + "] est=" + estimatedCost
                + ", final=" + finalCost + ", pay=" + paymentMethod.getPaymentDetails();
    }
}