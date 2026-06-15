package co.unicauca.piedrazul.domain.services;

/**
 *
 * @author santi
 */
public class RescheduleDateValidationService {
    
    private final DateValidationService dateValidator = new DateValidationService();

    public void validate(String newDate, String originalDate, String start, String end) {
     
        // 1. Valida formato y parsea
        var newAppointmentDate = dateValidator.parseAndValidateFormat(newDate);

        // 2. Valida que sea al menos 1 día futuro
        dateValidator.validateMinimumOneDay(newAppointmentDate);

        // 3. Regla exclusiva: nueva fecha debe ser distinta a la original
        if (newDate.equals(originalDate)) {
            throw new IllegalArgumentException(
                "La nueva fecha (" + newDate + ") debe ser diferente " +
                "a la fecha original (" + originalDate + ").");
        }

        // 4. Valida rango de horas
        dateValidator.validateTimeRange(start, end);
    }
}
