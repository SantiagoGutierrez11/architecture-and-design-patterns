package co.unicauca.microkernel.pipelines.stages;

import co.unicauca.microkernel.common.entities.Appointment;
import co.unicauca.microkernel.pipelines.core.PipelineStage;
import java.util.List;

/**
 *
 * @author Santiago Solarte
 */
public class ValidationStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {
        if (appointments == null || appointments.isEmpty()) {
            throw new IllegalArgumentException("Erro: La lista de citas no puede estar vacía.");
        }

        return input;
    }

}
