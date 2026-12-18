package lhm.test;

import lhm.model.*;
import lhm.payment.IPaymentMethod;
import lhm.rules.TreatmentRuleValidator;
import lhm.service.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AppointmentTreatmentTest {
    public static void main(String[] args) {
        AppointmentTreatmentService svc = new AppointmentTreatmentService(new TreatmentRuleValidator());

        // 1. Insurance 10% surcharge & ACTIVE start
        Patient p1 = TestSeedData.createInsuredPatient();
        Practitioner d1 = TestSeedData.createAvailablePractitioner();
        IPaymentMethod pay1 = TestSeedData.createInsurancePayment();
        TreatmentCourse c1 = TestSeedData.createSampleInsuranceCourse(p1, d1, pay1);
        if (!svc.requestAppointmentAndStartCourse(p1, d1, LocalDateTime.of(2026, 12, 2, 9, 0), c1, true)
                || c1.getStatus() != TreatmentCourse.Status.ACTIVE
                || c1.getFinalCost().compareTo(new BigDecimal("440.00")) != 0) {
            throw new AssertionError("Insurance course start or 440.00 surcharge failed.");
        }

        // 2. Double booking prevented
        LocalDateTime slot = LocalDateTime.of(2026, 12, 2, 11, 0);
        svc.requestAppointmentAndStartCourse(TestSeedData.createInsuredPatient(), d1, slot,
                TestSeedData.createSampleInsuranceCourse(p1, d1, TestSeedData.createInsurancePayment()), true);
        expectException(() -> svc.requestAppointmentAndStartCourse(
                TestSeedData.createDirectClientPatient(), d1, slot,
                TestSeedData.createSampleInsuranceCourse(p1, d1, TestSeedData.createDirectPayment()), true));

        // 3. Unagreed cost blocks start
        expectException(() -> svc.requestAppointmentAndStartCourse(
                TestSeedData.createDirectClientPatient(), TestSeedData.createAvailablePractitioner(),
                LocalDateTime.of(2026, 12, 2, 13, 0),
                TestSeedData.createSampleInsuranceCourse(p1, d1, TestSeedData.createDirectPayment()), false));

        System.out.println("All LHM tests passed.");
    }

    private static void expectException(Runnable action) {
        try { action.run(); } catch (IllegalStateException ex) { return; }
        throw new AssertionError("Expected IllegalStateException.");
    }
}