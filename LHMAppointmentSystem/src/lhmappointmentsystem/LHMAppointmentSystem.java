package lhmappointmentsystem;

import lhm.service.Main;
import lhm.test.AppointmentTreatmentTest;

public class LHMAppointmentSystem {

    public static void main(String[] args) {
        System.out.println("=== LHM Appointment & Treatment Course System ===");
        Main.main(args);

        System.out.println("\n=== Running LHM Verification & OCL Unit Tests ===");
        AppointmentTreatmentTest.main(args);
    }
}
