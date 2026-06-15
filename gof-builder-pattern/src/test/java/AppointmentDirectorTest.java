import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import co.unicauca.piedrazul.domain.builders.*;
import co.unicauca.piedrazul.domain.entities.*;

/**
 *
 * @author GINNER
 */
public class AppointmentDirectorTest {

    @Test
    void deberiaConstruirCitaManual() {
        AppointmentDirector director = new AppointmentDirector();
        ManualAppointmentBuilder builder = new ManualAppointmentBuilder();
        director.setBuilder(builder);

        // Datos válidos
        Patient patient = new Patient();
        patient.setId(1001);
        patient.setFirstName("Juan");
        patient.setFirstSurName("Lopez");
        patient.setPhoneNumber("3107845590");

        Doctor doctor = new Doctor();
        doctor.setId(2001);
        doctor.setFirstName("Carlos");
        doctor.setFirstSurName("Perez");
        doctor.setRole("MEDICO");

        // Construcción
        director.buildManualAppointment(patient, doctor, "2026-03-25", "10:00", "11:00");

        var appointment = builder.getResult();

        // Validaciones
        assertEquals("MANUAL", appointment.getType());
        assertEquals("CREADO", appointment.getStatus());
        assertEquals("Carlos Perez", appointment.getScheduledBy());
    }

    @Test
    void deberiaConstruirCitaSelfService() {
        AppointmentDirector director = new AppointmentDirector();
        SelfServiceAppointmentBuilder builder = new SelfServiceAppointmentBuilder();
        director.setBuilder(builder);

        Patient patient = new Patient();
        patient.setId(1001);
        patient.setFirstName("Ana");
        patient.setFirstSurName("Gomez");
        patient.setPhoneNumber("3108951579");

        director.buildSelfServiceAppointment(patient, "2026-03-25", "10:00", "11:00");

        var appointment = builder.getResult();

        // Validaciones clave
        assertEquals("SELF_SERVICE", appointment.getType());
        assertEquals("PENDIENTE", appointment.getStatus());
        assertEquals("Ana Gomez", appointment.getScheduledBy());
        assertEquals("PACIENTE", appointment.getScheduledByRole());
        assertNull(appointment.getDoctor());
    }

    @Test
    void deberiaConstruirCitaReprogramada() {
        AppointmentDirector director = new AppointmentDirector();
        RescheduleAppointmentBuilder builder = new RescheduleAppointmentBuilder();
        director.setBuilder(builder);

        Patient patient = new Patient();
        patient.setId(1001);
        patient.setFirstName("Luis");
        patient.setFirstSurName("Martinez");
        patient.setPhoneNumber("310895");
        
        Doctor doctor = new Doctor();
        doctor.setId(2001);
        doctor.setFirstName("Pedro");
        doctor.setFirstSurName("Gomez");
        doctor.setRole("MEDICO");

        director.buildRescheduledAppointment(
                patient,
                doctor,
                "2026-03-20",
                "2026-03-25",
                "10:00",
                "11:00"
        );

        var appointment = builder.getResult();

        // Validaciones básicas
        assertNotNull(appointment);
        assertEquals("SISTEMA", appointment.getScheduledBy());
    }
}
