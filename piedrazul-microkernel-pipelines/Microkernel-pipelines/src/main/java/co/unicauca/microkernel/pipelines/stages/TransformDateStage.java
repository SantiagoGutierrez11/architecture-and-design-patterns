package co.unicauca.microkernel.pipelines.stages;

import co.unicauca.microkernel.common.entities.Appointment;
import co.unicauca.microkernel.pipelines.core.PipelineStage;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

/**
 *
 * @author Santiago Solarte
 */
public class TransformDateStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {
        // 1. Se define como viene la fecha originalmente
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // 2. Se define el formato de salida: dd-mmm-yyyy
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", new Locale("es", "ES"));

        for (Appointment app : appointments) {
            try {
                // Se convierte el String original a un objeto LocalDate
                LocalDate date = LocalDate.parse(app.getDate().trim(), inputFormatter);

                // Se convierte de nuevo a String con el formato solicitado
                String formattedDate = date.format(outputFormatter).toLowerCase();

                app.setDate(formattedDate);
            } catch (Exception e) {
                System.err.println("Error formateando fecha: " + app.getDate());
            }
        }
        return input;
    }

}
