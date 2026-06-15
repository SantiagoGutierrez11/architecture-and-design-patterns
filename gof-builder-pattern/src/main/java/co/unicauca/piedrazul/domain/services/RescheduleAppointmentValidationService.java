package co.unicauca.piedrazul.domain.services;
import co.unicauca.piedrazul.domain.entities.Doctor;
import co.unicauca.piedrazul.domain.entities.Patient;
/**
 *
 * @author santi
 */
public class RescheduleAppointmentValidationService {
    private final PatientValidationService        patientValidator = new PatientValidationService();
    private final DoctorValidationService         doctorValidator  = new DoctorValidationService();
    private final RescheduleDateValidationService dateValidator    = new RescheduleDateValidationService();

    public void validatePatient(Patient patient) {
        patientValidator.validate(patient);
    }

    public void validateDoctor(Doctor doctor) {
        doctorValidator.validateForReschedule(doctor);
    }

    public void validateDate(String newDate, String originalDate, String start, String end) {
        dateValidator.validate(newDate, originalDate, start, end);
    }
}
