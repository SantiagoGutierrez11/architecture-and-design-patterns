package co.unicauca.piedrazul.domain.services;

import co.unicauca.piedrazul.domain.entities.Doctor;

/**
 *
 * @author santi
 */
public class DoctorValidationService {
    // Reutiliza la validación de Person — no la duplica
    private final PersonValidationService personValidator = new PersonValidationService();
    private final RoleValidationService roleValidator   = new RoleValidationService();

    // Validacion de la entidad Doctor
    public void validate(Doctor doctor) {
        if (doctor == null) {
            throw new IllegalArgumentException("El doctor no puede ser nulo.");
        }

        // 1) valida los campos comunes heredados de Person
        personValidator.validate(doctor);

        // 2) valida los campos propios del doctor
        if (doctor.getRole() == null || doctor.getRole().isBlank()) {
            throw new IllegalArgumentException("El rol del doctor es obligatorio.");
        }
    }
    public void validateForReschedule(Doctor doctor) {
        validate(doctor);
        roleValidator.validateRoleForReschedule(doctor.getRole());
    }
    
    public void validateForManual(Doctor doctor) {
        validate(doctor);
        roleValidator.validateRoleForManual(doctor.getRole());
    }

}
