package co.unicauca.piedrazul.main;

import co.unicauca.piedrazul.domain.builders.*;
import co.unicauca.piedrazul.domain.entities.*;

public class Main {
    public static void main(String[] args) {
        // --- 1. PREPARACIÓN DE DATOS ---
        Patient patient = new Patient();
        patient.setId(1); 
        patient.setFirstName("Valentina");
        patient.setFirstSurName("Dorado");
        patient.setPhoneNumber("3117596798");

        Doctor doctor = new Doctor();
        doctor.setId(101); 
        doctor.setFirstName("Carlos");
        doctor.setFirstSurName("Mendoza");
        doctor.setRole("Medico");

        // --- 2. INSTANCIAR EL DIRECTOR ---
        AppointmentDirector director = new AppointmentDirector();

        System.out.println("=== EJECUCIoN DEL TALLER: PATRON BUILDER ===\n");

        // --- 3. CONSTRUCCIÓN DE CITA MANUAL ---
        System.out.println("--- Construyendo Cita Manual ---");
        AppointmentBuilder manualBuilder = new ManualAppointmentBuilder();
        director.setBuilder(manualBuilder);
        
        director.buildManualAppointment(patient, doctor, "2026-03-25", "08:00", "08:30");
        
        Appointment manualApp = manualBuilder.getAppointment();
        System.out.println(manualApp);


        // --- 4. CONSTRUCCIÓN DE CITA AUTONOMA ---
        System.out.println("\n--- Construyendo Cita de Autonoma ---");
        AppointmentBuilder selfBuilder = new SelfServiceAppointmentBuilder();
        director.setBuilder(selfBuilder);
        
        director.buildManualAppointment(patient, doctor, "2026-03-26", "09:00", "09:30");
        
        Appointment selfApp = selfBuilder.getAppointment();
        System.out.println(selfApp);


        // --- 5. CONSTRUCCIÓN DE CITA RE-AGENDADA ---
        System.out.println("\n--- Construyendo Cita Re-agendada ---");
        AppointmentBuilder reschedBuilder = new RescheduleAppointmentBuilder();
        director.setBuilder(reschedBuilder);
        
        director.buildRescheduledAppointment(patient, doctor, "2026-03-25", "2026-04-01", "10:00", "10:30");
        
        Appointment reschedApp = reschedBuilder.getAppointment();
        System.out.println(reschedApp);

        System.out.println("\n=== FIN DE PRUEBAS DEL TALLER ===");
    }
}