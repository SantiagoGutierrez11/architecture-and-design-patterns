import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import co.unicauca.piedrazul.domain.builders.SelfServiceAppointmentBuilder;
import co.unicauca.piedrazul.domain.entities.Doctor;
import co.unicauca.piedrazul.domain.entities.Patient;

/**
 *
 * @author GINNER
 */
public class SelfServiceAppointmentBuilderTest {

    @Test
    void deberiaConstruirCitaSelfServiceCorrectamente() {
        SelfServiceAppointmentBuilder builder = new SelfServiceAppointmentBuilder();

        // Datos válidos
        Patient patient = new Patient();
        patient.setId(1002);
        patient.setFirstName("Ana");
        patient.setFirstSurName("Gomez");
        patient.setPhoneNumber("3205231005");

        Doctor doctor = new Doctor();
        doctor.setId(2002);
        doctor.setFirstName("Luis");
        doctor.setFirstSurName("Perez");
        doctor.setRole("MEDICO");

        // Construcción
        builder.buildPatientData(patient);
        builder.buildProfessionalData(doctor);
        builder.buildDate("2026-03-25", "10:00", "11:00");
        builder.buildAppointmentType();
        builder.buildScheduledBy();
        builder.buildScheduledByRole();

        var appointment = builder.getResult();

        // Verificaciones
        assertNotNull(appointment);
        assertEquals("Ana", appointment.getPatient().getFirstName());
        assertEquals("Luis", appointment.getDoctor().getFirstName());
        assertEquals("SELF_SERVICE", appointment.getType());
        assertEquals("PENDIENTE", appointment.getStatus());
        assertEquals("Ana Gomez", appointment.getScheduledBy());
        assertEquals("PACIENTE", appointment.getScheduledByRole());
    }
}
