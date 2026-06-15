package co.unicauca.piedrazul.domain.builders;

import co.unicauca.piedrazul.domain.entities.Doctor;
import co.unicauca.piedrazul.domain.entities.Patient;
import co.unicauca.piedrazul.domain.services.SelfServiceAppointmentValidationService;

/**
 *
 * @author santi
 */
public class SelfServiceAppointmentBuilder extends AppointmentBuilder {

    private final SelfServiceAppointmentValidationService validator
            = new SelfServiceAppointmentValidationService();

    @Override
    public void buildPatientData(Patient patient) {
        validator.validatePatient(patient);
        appointment.setPatient(patient);
    }

    @Override
    public void buildProfessionalData(Doctor doctor) {
        if (doctor != null) {
            validator.validateDoctor(doctor);
            appointment.setDoctor(doctor);
        }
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
        appointment.setType("SELF_SERVICE");
        appointment.setStatus("PENDIENTE");
    }

    @Override
    public void buildScheduledBy() {
        // En self-service quien agenda es el propio paciente
        appointment.setScheduledBy(
                appointment.getPatient().getFirstName() + " "
                + appointment.getPatient().getFirstSurName()
        );
    }

    @Override
    public void buildScheduledByRole() {
        // El rol siempre es PACIENTE en self-service
        appointment.setScheduledByRole("PACIENTE");
    }
}
