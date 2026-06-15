package co.unicauca.microkernel.pipelines.stages;

import co.unicauca.microkernel.common.entities.Appointment;
import co.unicauca.microkernel.pipelines.core.PipelineStage;
import java.util.List;

/**
 *
 * @author Santiago Solarte
 */
public class TransformCamelCaseDoctorStage implements PipelineStage{

    public String convertToCamelCase(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        String[] textSplit = text.split(" ");
        StringBuilder finalText = new StringBuilder();

        for (String word : textSplit) {
            if (!word.isEmpty()) { // Por si hay espacios dobles
                // 1. Se toma la primera letra en mayúscula
                // 2. Se toma el resto en minúscula
                String formattedWord = word.substring(0, 1).toUpperCase()
                        + word.substring(1).toLowerCase();

                // 3. Se acumula y se agrega un espacio
                finalText.append(formattedWord).append(" ");
            }
        }
        return finalText.toString().trim();
    }

    @Override
    public String process(List<Appointment> appointments, String input) {
        for (Appointment app : appointments) {
            // Se obtiene el nombre original
            String name = app.getNameDoctor();

            if (name != null && !name.isEmpty()) {
                String formattedName = convertToCamelCase(name);

                app.setNameDoctor(formattedName);
            }
        }
        return input;
    }
    
}
