package lhm.service;

import lhm.model.LongTermTreatment;
import lhm.model.MedicalRecord;
import lhm.model.Patient;
import lhm.model.Practitioner;
import lhm.model.TreatmentCourse;
import lhm.payment.DirectClientPayment;
import lhm.payment.IPaymentMethod;
import lhm.payment.InsurancePolicyPayment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;

public final class TestSeedData {
    private TestSeedData() {}

    public static Patient createInsuredPatient() {
        Patient p = new Patient("PAT-101", "Narendra Modi", false);
        p.addMedicalRecord(new MedicalRecord("REC-01", LocalDate.of(2025, 4, 12),
                "Consultation", "Seasonal sinusitis check-up", Collections.singletonList("Penicillin")));
        p.addMedicalRecord(new MedicalRecord("REC-02", LocalDate.of(2026, 1, 20),
                "Vaccination", "Annual influenza vaccine", Collections.emptyList()));
        return p;
    }

    public static Patient createDirectClientPatient() {
        Patient p = new Patient("PAT-102", "Hasnain S Tunkiwala", true);
        p.addMedicalRecord(new MedicalRecord("REC-03", LocalDate.of(2025, 9, 5),
                "Physiotherapy", "Lower back mobility check", Arrays.asList("Latex", "Ibuprofen")));
        return p;
    }

    public static Practitioner createAvailablePractitioner() {
        return new Practitioner("DOC-201", "Dr. Sarah Jenkins", "Orthopedics", true);
    }

    public static IPaymentMethod createInsurancePayment() {
        return new InsurancePolicyPayment("POL-8891", "Bupa Global", new BigDecimal("0.10"), true);
    }

    public static IPaymentMethod createDirectPayment() {
        return new DirectClientPayment("Hasnain S Tunkiwala", "Card", true);
    }

    public static TreatmentCourse createSampleInsuranceCourse(Patient p, Practitioner d, IPaymentMethod pay) {
        TreatmentCourse c = new TreatmentCourse("CRS-5001", p, d, pay,
                new BigDecimal("400.00"), LocalDate.of(2026, 12, 2), 14);
        c.addServiceItem("Initial Consultation");
        c.addServiceItem("Diagnostic X-Ray");
        return c;
    }

    public static LongTermTreatment createSampleLongTermCourse(Patient p, Practitioner d, IPaymentMethod pay) {
        LongTermTreatment c = new LongTermTreatment("CRS-5002", p, d, pay,
                new BigDecimal("1200.00"), LocalDate.of(2026, 12, 3), 60, 15);
        c.addServiceItem("Physiotherapy Sessions");
        return c;
    }
}