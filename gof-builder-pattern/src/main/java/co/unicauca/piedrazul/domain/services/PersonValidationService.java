package co.unicauca.piedrazul.domain.services;

import co.unicauca.piedrazul.domain.entities.Person;

/**
 *
 * @author santi
 */
public class PersonValidationService {
    public void validate(Person person) {
        if (person == null) {
            throw new IllegalArgumentException("La persona no puede ser nula.");
        }
        if (person.getFirstName () == null || person.getFirstName().isBlank()) {
            throw new IllegalArgumentException("El primer nombre es obligatorio.");
        }
        if (person.getFirstSurName() == null || person.getFirstSurName().isBlank()) {
            throw new IllegalArgumentException("El primer apellido es obligatorio.");
        }
        if (person.getId() <= 0) {
            throw new IllegalArgumentException("El ID de la persona debe ser mayor a 0.");
        }
    }
}
