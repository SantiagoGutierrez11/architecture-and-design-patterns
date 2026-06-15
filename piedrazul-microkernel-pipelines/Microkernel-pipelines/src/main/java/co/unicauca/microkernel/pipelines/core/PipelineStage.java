package co.unicauca.microkernel.pipelines.core;

import co.unicauca.microkernel.common.entities.Appointment;
import java.util.List;

/**
 *
 * @author Santiago Solarte
 */
public interface PipelineStage {

    /**
     * @param appointments La lista de datos original
     * @param input El resultado de la etapa anterior (o vacío al inicio)
     * @return El resultado procesado para la siguiente etapa
     */
    public String process(List<Appointment> appointments, String input);
}
