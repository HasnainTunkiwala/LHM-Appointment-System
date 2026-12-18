package lhm.payment;

import java.math.BigDecimal;

public interface IPaymentMethod {
    BigDecimal calculateSurcharge(BigDecimal baseAmount);
    boolean validatePaymentDetails();
    boolean processPayment(BigDecimal amount);
    String getPaymentDetails();
}