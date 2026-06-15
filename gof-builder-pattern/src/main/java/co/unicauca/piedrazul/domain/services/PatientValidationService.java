package co.unicauca.piedrazul.domain.services;

import co.unicauca.piedrazul.domain.entities.Patient;

/**
 *
 * @author santi
 */
public class PatientValidationService {
   // Reutiliza la validación de Person
    private final PersonValidationService personValidator = new PersonValidationService();

    public void validate(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("El paciente no puede ser nulo.");
        }

        // Primero se validan los campos comunes heredados de Person
        personValidator.validate(patient);

        // Luego valida los campos propios del paciente
        if (patient.getPhoneNumber() == null || patient.getPhoneNumber().isBlank()) {
            throw new IllegalArgumentException(
                "El número de teléfono del paciente es obligatorio.");
        }
    }
}
