package co.unicauca.piedrazul.domain.builders;

import co.unicauca.piedrazul.domain.entities.Doctor;
import co.unicauca.piedrazul.domain.entities.Patient;
import co.unicauca.piedrazul.domain.services.ManualAppointmentValidationService;

/**
 *
 * @author santi
 */
public class ManualAppointmentBuilder extends AppointmentBuilder {
    private final ManualAppointmentValidationService validator =
            new ManualAppointmentValidationService();

    @Override
    public void buildPatientData(Patient patient) {
        validator.validatePatient(patient);
        appointment.setPatient(patient);
    }

    @Override
    public void buildProfessionalData(Doctor doctor) {
        validator.validateDoctor(doctor);
        appointment.setDoctor(doctor);
    }

    @Override
    public void buildDate(String date, String start, String end) {
        validator.validateDate(date, start, end);
        appointment.setDate(date);
        appointment.setStart(start);
        appointment.setEnd(end);
    }

    @Override
    public void buildAppointmentType() {
        appointment.setType("MANUAL");
        appointment.setStatus("CREADO");
    }

    @Override
    public void buildScheduledBy() {
        // En citas manuales quien agenda es el doctor asignado
        appointment.setScheduledBy(
            appointment.getDoctor().getFirstName() + " " +
            appointment.getDoctor().getFirstSurName()
        );
    }

    @Override
    public void buildScheduledByRole() {
        // El rol es el del doctor que registró la cita
        appointment.setScheduledByRole(appointment.getDoctor().getRole());
    }
    
}

