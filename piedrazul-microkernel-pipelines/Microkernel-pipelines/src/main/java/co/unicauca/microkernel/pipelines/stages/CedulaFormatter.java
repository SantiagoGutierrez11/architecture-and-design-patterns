package co.unicauca.microkernel.pipelines.stages;

import co.unicauca.microkernel.common.entities.Appointment;
import co.unicauca.microkernel.pipelines.core.PipelineStage;
import java.util.List;

/**
 *
 * @author Santiago Solarte
 */
public class CedulaFormatter implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {
        for (Appointment app : appointments) {
            try {
                String original = app.getDocumentPatient().replace(".", "");
                long num = Long.parseLong(original);

                String withPoints = String.format(java.util.Locale.GERMAN, "%,d", num);

                app.setDocumentPatient(withPoints);
            } catch (NumberFormatException e) {
                
            }
        }
        return input;
    }
}
