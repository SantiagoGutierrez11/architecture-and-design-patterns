import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import co.unicauca.piedrazul.domain.builders.ManualAppointmentBuilder;
import co.unicauca.piedrazul.domain.entities.Doctor;
import co.unicauca.piedrazul.domain.entities.Patient;

/**
 *
 * @author GINNER
 */
public class ManualAppointmentBuilderTest {

    @Test
    void deberiaConstruirCitaManualCorrectamente() {
        ManualAppointmentBuilder builder = new ManualAppointmentBuilder();

        // Datos de prueba
        Patient patient = new Patient();
        patient.setId(1001);
        patient.setFirstName("Juan");
        patient.setFirstSurName("Castro");
        patient.setPhoneNumber("3108951560");

        Doctor doctor = new Doctor();
        doctor.setId(2001);
        doctor.setFirstName("Carlos");
        doctor.setFirstSurName("Perez");
        doctor.setRole("MEDICO");
        
        
        // Construcción paso a paso
        builder.buildPatientData(patient);
        builder.buildProfessionalData(doctor);
        builder.buildDate("2026-03-25", "10:00", "11:00");
        builder.buildAppointmentType();
        builder.buildScheduledBy();
        builder.buildScheduledByRole();

        var appointment = builder.getResult();

        // Verificaciones
        assertNotNull(appointment);
        assertEquals(1001, appointment.getPatient().getId());
        assertEquals("Juan", appointment.getPatient().getFirstName());
        assertEquals("Castro", appointment.getPatient().getFirstSurName());
        assertEquals("3108951560", appointment.getPatient().getPhoneNumber());
        
        assertEquals(2001, appointment.getDoctor().getId());
        assertEquals("Carlos", appointment.getDoctor().getFirstName());
        assertEquals("Perez", appointment.getDoctor().getFirstSurName());
        assertEquals("2026-03-25", appointment.getDate());
        assertEquals("10:00", appointment.getStart());
        assertEquals("11:00", appointment.getEnd());
        assertEquals("MANUAL", appointment.getType());
        assertEquals("CREADO", appointment.getStatus());
        assertEquals("Carlos Perez", appointment.getScheduledBy());
        assertEquals("MEDICO", appointment.getScheduledByRole());
    }
}
