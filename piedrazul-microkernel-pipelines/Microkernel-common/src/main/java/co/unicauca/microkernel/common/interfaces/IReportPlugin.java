package co.unicauca.microkernel.common.interfaces;

import co.unicauca.microkernel.common.entities.Appointment;
import java.util.List;

/**
 *
 * @author santi
 */
public interface IReportPlugin {
    String generateReport(List<Appointment> data);
}
