package lhm.model;

import lhm.payment.IPaymentMethod;
import java.math.BigDecimal;
import java.time.LocalDate;

public class LongTermTreatment extends TreatmentCourse {
    private final int reviewIntervalDays;

    public LongTermTreatment(String courseId, Patient patient, Practitioner practitioner,
                             IPaymentMethod paymentMethod, BigDecimal estimatedCost,
                             LocalDate startDate, int durationDays, int reviewIntervalDays) {
        super(courseId, patient, practitioner, paymentMethod, estimatedCost, startDate, durationDays);
        if (reviewIntervalDays <= 0) {
            throw new IllegalArgumentException("Review interval must be positive.");
        }
        this.reviewIntervalDays = reviewIntervalDays;
    }

    public int getReviewIntervalDays() { return reviewIntervalDays; }

    public void adjustDuration(int additionalDays, BigDecimal costAdjustment) {
        setDurationDays(getDurationDays() + additionalDays);
        if (costAdjustment != null) {
            setEstimatedCost(getEstimatedCost().add(costAdjustment));
        }
    }
}