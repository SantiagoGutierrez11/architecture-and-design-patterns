package co.unicauca.piedrazul.domain.services;

import co.unicauca.piedrazul.domain.entities.Doctor;
import co.unicauca.piedrazul.domain.entities.Patient;

/**
 *
 * @author santi
 */
public class ManualAppointmentValidationService {
    private final PatientValidationService patientValidator = new PatientValidationService();
    private final DoctorValidationService doctorValidator  = new DoctorValidationService();
    private final AppointmentDateValidationService dateValidator = new AppointmentDateValidationService();

    public void validatePatient(Patient patient) {
        patientValidator.validate(patient);
    }

    public void validateDoctor(Doctor doctor) {
        doctorValidator.validateForManual(doctor);
    }

    public void validateDate(String date, String start, String end) {
        dateValidator.validate(date, start, end);
    }
}
