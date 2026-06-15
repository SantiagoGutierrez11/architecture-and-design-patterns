package co.unicauca.piedrazul.domain.services;

import co.unicauca.piedrazul.domain.entities.Doctor;
import co.unicauca.piedrazul.domain.entities.Patient;
/**
 *
 * @author santi
 */
public class SelfServiceAppointmentValidationService {
    private final PatientValidationService patientValidator = new PatientValidationService();
    private final AppointmentDateValidationService dateValidator = new AppointmentDateValidationService();
    private final DoctorValidationService doctorValidator = new DoctorValidationService();
    public void validatePatient(Patient patient) {
        patientValidator.validate(patient);
    }
    public void validateDoctor(Doctor doctor){
        doctorValidator.validate(doctor);
    }

    public void validateDate(String date, String start, String end) {
        dateValidator.validate(date, start, end);
    }
}
