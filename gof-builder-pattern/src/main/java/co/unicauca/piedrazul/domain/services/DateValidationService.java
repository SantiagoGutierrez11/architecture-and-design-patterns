package co.unicauca.piedrazul.domain.services;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 *
 * @author santi
 */
public class DateValidationService {
     private static final DateTimeFormatter FORMATTER =
        DateTimeFormatter.ofPattern("yyyy-MM-dd");

   
    // 1)Parsea y valida el formato de la fecha.
  
    public LocalDate parseAndValidateFormat(String date) {
        if (date == null || date.isBlank()) {
            throw new IllegalArgumentException("La fecha no puede estar vacía.");
        }
        try {
            return LocalDate.parse(date, FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                "Formato de fecha incorrecto: '" + date + "'. Use yyyy-MM-dd.");
        }
    }
    
    // 2) Valida que la fecha sea al menos 1 día posterior a hoy.
  
    public void validateMinimumOneDay(LocalDate date) {
        if (!date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                "La fecha debe ser al menos 1 día posterior a hoy. " +
                "Fecha mínima: " + LocalDate.now().plusDays(1));
        }
    }

    // 3) Valida que el horario de inicio sea anterior al de fin.
  
    public void validateTimeRange(String start, String end) {
        if (start == null || start.isBlank() || end == null || end.isBlank()) {
            throw new IllegalArgumentException(
                "La hora de inicio y fin son obligatorias.");
        }
        if (start.compareTo(end) >= 0) {
            throw new IllegalArgumentException(
                "La hora de inicio (" + start + ") debe ser anterior " +
                "a la hora de fin (" + end + ").");
        }
    }
}
