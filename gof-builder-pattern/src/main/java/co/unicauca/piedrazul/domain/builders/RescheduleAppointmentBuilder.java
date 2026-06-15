package co.unicauca.piedrazul.domain.builders;

import co.unicauca.piedrazul.domain.entities.Doctor;
import co.unicauca.piedrazul.domain.entities.Patient;
import co.unicauca.piedrazul.domain.services.RescheduleAppointmentValidationService;
/**
 *
 * @author santi
 */
public class RescheduleAppointmentBuilder extends AppointmentBuilder {
    
    private final RescheduleAppointmentValidationService validator = new RescheduleAppointmentValidationService();

    private String originalDate;

    public void setOriginalDate(String originalDate) {
        this.originalDate = originalDate;
    }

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
        validator.validateDate(date, originalDate, start, end);
        appointment.setDate(date);
        appointment.setStart(start);
        appointment.setEnd(end);
    }

    @Override
    public void buildAppointmentType() {
        appointment.setType("RESCHEDULE");
        appointment.setStatus("REAGENDADO");
    }

    @Override
    public void buildScheduledBy() {
        // En reagendamiento siempre lo hace el sistema
        appointment.setScheduledBy("SISTEMA");
    }

    @Override
    public void buildScheduledByRole() {
        // El rol siempre es AGENDADOR_AUTOMATICO en reagendamiento
        appointment.setScheduledByRole("AGENDADOR_AUTOMATICO");
    }
}
