package lhm.service;

import lhm.model.*;
import lhm.payment.IPaymentMethod;
import lhm.rules.TreatmentRuleValidator;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        AppointmentTreatmentService service = new AppointmentTreatmentService(new TreatmentRuleValidator());

        Patient p1 = TestSeedData.createInsuredPatient();
        TreatmentCourse c1 = TestSeedData.createSampleInsuranceCourse(
                p1, TestSeedData.createAvailablePractitioner(), TestSeedData.createInsurancePayment());
        System.out.println("Course 1: " + service.requestAppointmentAndStartCourse(
                p1, c1.getPractitioner(), LocalDateTime.of(2026, 12, 2, 10, 0), c1, true) + " -> " + c1);

        Patient p2 = TestSeedData.createDirectClientPatient();
        LongTermTreatment c2 = TestSeedData.createSampleLongTermCourse(
                p2, new Practitioner("DOC-202", "Dr. Omar Farooq", "Rehabilitation", true),
                TestSeedData.createDirectPayment());
        c2.adjustDuration(15, new BigDecimal("200.00"));
        System.out.println("Course 2: " + service.requestAppointmentAndStartCourse(
                p2, c2.getPractitioner(), LocalDateTime.of(2026, 12, 3, 14, 30), c2, true) + " -> " + c2);
    }
}