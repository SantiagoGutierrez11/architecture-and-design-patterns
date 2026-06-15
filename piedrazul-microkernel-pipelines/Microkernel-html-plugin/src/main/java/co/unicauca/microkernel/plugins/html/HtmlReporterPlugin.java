package co.unicauca.microkernel.plugins.html;

import co.unicauca.microkernel.common.entities.Appointment;
import co.unicauca.microkernel.common.interfaces.IReportPlugin;
import java.util.List;

/**
 *
 * @author santi
 */
public class HtmlReporterPlugin implements IReportPlugin {

    @Override
    public String generateReport(List<Appointment> appointments) {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"es\">\n");
        html.append("<head>\n");
        html.append("\t<title>Reporte de Citas</title>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("\t<h1>Reporte de citas agendadas</h1>\n");
        html.append("\t<table>\n");
        html.append("\t\t<thead>\n");
        html.append("\t\t\t<tr>\n");
        html.append("\t\t\t\t<th>ID</th>\n");
        html.append("\t\t\t\t<th>Fecha de agendamiento</th>\n");
        html.append("\t\t\t\t<th>Nombre de solicitante</th>\n");
        html.append("\t\t\t\t<th>Identificacion</th>\n");
        html.append("\t\t\t\t<th>Doctor encargado</th>\n");
        html.append("\t\t\t</tr>\n");
        html.append("\t\t</thead>\n");
        html.append("\t\t<tbody>\n");
        
        for (Appointment app : appointments) {
            html.append("\t\t\t<tr>\n"); 
            html.append("\t\t\t\t<td>").append(app.getId()).append("</td>\n");
            html.append("\t\t\t\t<td>").append(app.getDate()).append("</td>\n");
            html.append("\t\t\t\t<td>").append(app.getNamePatient()).append("</td>\n");
            html.append("\t\t\t\t<td>").append(app.getDocumentPatient()).append("</td>\n");
            html.append("\t\t\t\t<td>").append(app.getNameDoctor()).append("</td>\n");
            html.append("\t\t\t</tr>\n"); 
        }
        
        html.append("\t\t</tbody>\n");
        html.append("\t</table>\n");
        html.append("</body>\n");
        html.append("</html>\n");
        return html.toString();
    }
}
