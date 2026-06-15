package co.unicauca.microkernel.pipelines.core;

import co.unicauca.microkernel.common.entities.Appointment;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Santiago Solarte
 */
public class ReportPipeline {

    private final List<PipelineStage> stages = new ArrayList<>();

    public void addStage(PipelineStage stage) {
        stages.add(stage);
    }

    public String execute(List<Appointment> appointments) {
        String currentResult = "";
        for (PipelineStage stage : stages) {
            currentResult = stage.process(appointments, currentResult);
        }

        return currentResult;
    }

}
