package co.unicauca.microkernel.plugins.json;

import co.unicauca.microkernel.common.entities.Appointment;
import co.unicauca.microkernel.common.interfaces.IReportPlugin;
import java.util.List;

/**
 *
 * @author santi
 */
public class JsonReporterPlugin implements IReportPlugin {

    @Override
    public String generateReport(List<Appointment> appointments) {
        StringBuilder json = new StringBuilder();
        json.append("[\n"); 

        for (int i = 0; i < appointments.size(); i++) {
            Appointment app = appointments.get(i);
            json.append("  {\n");
            json.append("    \"ID\": \"").append(app.getId()).append("\",\n");
            json.append("    \"Fecha\": \"").append(app.getDate()).append("\",\n"); 
            json.append("    \"Paciente\": \"").append(app.getNamePatient()).append("\",\n");
            json.append("    \"Identificacion\": \"").append(app.getDocumentPatient()).append("\",\n");
            json.append("    \"Doctor\": \"").append(app.getNameDoctor()).append("\"\n");
            json.append("  }");

            if (i < appointments.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("]"); 

        return json.toString();
    }
}
