package lhm.payment;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class DirectClientPayment implements IPaymentMethod {
    private final String payerName;
    private final String paymentChannel;
    private final boolean fundsAvailable;

    public DirectClientPayment(String payerName, String paymentChannel, boolean fundsAvailable) {
        this.payerName = Objects.requireNonNull(payerName, "payerName cannot be null").trim();
        this.paymentChannel = Objects.requireNonNull(paymentChannel, "paymentChannel cannot be null").trim();
        this.fundsAvailable = fundsAvailable;
    }

    @Override
    public BigDecimal calculateSurcharge(BigDecimal baseAmount) {
        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public boolean validatePaymentDetails() {
        return !payerName.isEmpty() && !paymentChannel.isEmpty();
    }

    @Override
    public boolean processPayment(BigDecimal amount) {
        return validatePaymentDetails()
                && amount != null
                && amount.compareTo(BigDecimal.ZERO) > 0
                && fundsAvailable;
    }

    @Override
    public String getPaymentDetails() {
        return "DirectClient(" + payerName + ", " + paymentChannel + ")";
    }
}