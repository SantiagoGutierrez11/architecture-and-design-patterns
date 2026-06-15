package co.unicauca.piedrazul.domain.builders;

import co.unicauca.piedrazul.domain.entities.Doctor;
import co.unicauca.piedrazul.domain.entities.Patient;

/**
 *
 * @author Santiago Solarte
 */
public class AppointmentDirector {
    private AppointmentBuilder builder;

    public void setBuilder(AppointmentBuilder builder) {
        this.builder = builder;
    }

    public void buildManualAppointment(Patient patient, Doctor doctor, String date, String start, String end) {
        builder.createAppointment();
        builder.buildPatientData(patient);
        builder.buildProfessionalData(doctor);
        builder.buildDate(date, start, end);
        builder.buildAppointmentType();
        builder.buildScheduledBy();
        builder.buildScheduledByRole();
    }

    public void buildSelfServiceAppointment(Patient patient, String date, String start, String end) {
        builder.createAppointment();
        builder.buildPatientData(patient);
        builder.buildProfessionalData(null); 
        builder.buildDate(date, start, end);
        builder.buildAppointmentType();
        builder.buildScheduledBy();
        builder.buildScheduledByRole();
    }

    public void buildRescheduledAppointment(Patient patient, Doctor doctor, String oldDate, String newDate, String start, String end) {
        builder.createAppointment();
        // Casting seguro para acceder a setOriginalDate si es el builder correcto
        if (builder instanceof RescheduleAppointmentBuilder) {
            ((RescheduleAppointmentBuilder) builder).setOriginalDate(oldDate);
        }
        builder.buildPatientData(patient);
        builder.buildProfessionalData(doctor);
        builder.buildDate(newDate, start, end);
        builder.buildAppointmentType();
        builder.buildScheduledBy();
        builder.buildScheduledByRole();
    }
}