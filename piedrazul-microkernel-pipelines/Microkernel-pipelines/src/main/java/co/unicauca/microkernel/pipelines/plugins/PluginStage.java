package co.unicauca.microkernel.pipelines.plugins;

import co.unicauca.microkernel.common.entities.Appointment;
import co.unicauca.microkernel.common.interfaces.IReportPlugin;
import co.unicauca.microkernel.core.plugin.manager.ReportPluginManager;
import co.unicauca.microkernel.pipelines.core.PipelineStage;
import java.util.List;

/**
 *
 * @author Santiago Solarte
 */
public class PluginStage implements PipelineStage {

    private final String formatCode;

    /**
     * @param formatCode Código del formato (ej: "html", "json") que buscará el manager
     */
    public PluginStage(String formatCode) {
        this.formatCode = formatCode;
    }

    @Override
    public String process(List<Appointment> appointments, String input) {
        // 1. Se obtiene la instancia del Manager
        ReportPluginManager manager = ReportPluginManager.getInstance();
        
        // 2. Se pide el plugin correspondiente (HTML o JSON)
        IReportPlugin plugin = manager.getReportPlugin(formatCode);
        
        if (plugin == null) {
            throw new RuntimeException("No se encontró un plugin para el formato: " + formatCode);
        }
        
        // 3. Se genera el reporte usando la lista ya procesada por las etapas anteriores
        // El resultado de este método será el String final (el reporte)
        return plugin.generateReport(appointments);
    }
}
