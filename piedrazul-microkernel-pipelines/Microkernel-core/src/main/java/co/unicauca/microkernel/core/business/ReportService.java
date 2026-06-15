package co.unicauca.microkernel.core.business;

import co.unicauca.microkernel.common.entities.Report;
import co.unicauca.microkernel.pipelines.core.ReportPipeline;
import co.unicauca.microkernel.pipelines.stages.*;
import co.unicauca.microkernel.pipelines.plugins.PluginStage;

/**
 *
 * @author santi
 */
public class ReportService {

    public String generateReportFormat(Report report) throws Exception {
        // 1. Crear el orquestador del Pipeline
        ReportPipeline pipeline = new ReportPipeline();

        // 2. Agregar las etapas en el orden lógico requerido
        pipeline.addStage(new ValidationStage());            
        pipeline.addStage(new CedulaFormatter());            
        pipeline.addStage(new TransformCamelCaseNameStage()); 
        pipeline.addStage(new TransformCamelCaseDoctorStage()); 
        pipeline.addStage(new TransformDateStage());          

        // 3. Etapa final: Invocar el plugin correspondiente (HTML o JSON)
        // Se pasa el código de formato (html/json) que viene en el objeto Report
        pipeline.addStage(new PluginStage(report.getFormat()));

        // 4. Ejecutar el flujo completo y retornar el resultado final
        // Se le pasa la lista de citas: report.getDates()
        return pipeline.execute(report.getDates());
    }
}
