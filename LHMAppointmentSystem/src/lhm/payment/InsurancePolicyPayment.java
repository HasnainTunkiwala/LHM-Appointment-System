package lhm.payment;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class InsurancePolicyPayment implements IPaymentMethod {
    private final String policyNumber;
    private final String insurerName;
    private final BigDecimal surchargeRate;
    private final boolean policyActive;

    public InsurancePolicyPayment(String policyNumber, String insurerName,
                                  BigDecimal surchargeRate, boolean policyActive) {
        this.policyNumber = Objects.requireNonNull(policyNumber, "policyNumber cannot be null").trim();
        this.insurerName = Objects.requireNonNull(insurerName, "insurerName cannot be null").trim();
        this.surchargeRate = surchargeRate == null
                ? BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)
                : surchargeRate;
        this.policyActive = policyActive;
    }

    @Override
    public BigDecimal calculateSurcharge(BigDecimal baseAmount) {
        if (baseAmount == null || baseAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Base amount cannot be negative.");
        }
        return baseAmount.multiply(surchargeRate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public boolean validatePaymentDetails() {
        return policyActive && !policyNumber.isEmpty() && !insurerName.isEmpty();
    }

    @Override
    public boolean processPayment(BigDecimal amount) {
        return validatePaymentDetails() && amount != null && amount.compareTo(BigDecimal.ZERO) > 0;
    }

    @Override
    public String getPaymentDetails() {
        return "Insurance(" + insurerName + " #" + policyNumber + ", rate=" + surchargeRate + ")";
    }
}