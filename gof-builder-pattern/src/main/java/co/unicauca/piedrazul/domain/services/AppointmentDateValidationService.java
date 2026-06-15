package co.unicauca.piedrazul.domain.services;

/**
 *
 * @author santi
 */
public class AppointmentDateValidationService {
    // Utiliza validaciones de fecha
    private final DateValidationService dateValidator = new DateValidationService();

    public void validate(String date, String start, String end) {
        // 1. Valida formato y parsea
        var appointmentDate = dateValidator.parseAndValidateFormat(date);

        // 2. Valida que sea al menos 1 día futuro
        dateValidator.validateMinimumOneDay(appointmentDate);

        // 3. Valida rango de horas
        dateValidator.validateTimeRange(start, end);
    }
}
