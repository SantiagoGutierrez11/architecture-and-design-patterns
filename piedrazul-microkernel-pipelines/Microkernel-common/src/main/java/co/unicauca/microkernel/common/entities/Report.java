package co.unicauca.microkernel.common.entities;

import java.util.List;

/**
 *
 * @author santi
 */
public class Report {

    private List<Appointment> dates;
    private String formatCode;
    
    public Report(List<Appointment> dates, String formatCode) {
        this.dates = dates;
        this.formatCode = formatCode;
    }
    
    public List<Appointment> getDates() {
        return dates;
    }

    // Codigo del reporte : html , json
    public void setDates(List<Appointment> dates) {
        this.dates = dates;
    }
    
    
    public String getFormat() {
        return formatCode;
    }

    public void setCode(String format) {
        this.formatCode = format;
    }
   
    
}
