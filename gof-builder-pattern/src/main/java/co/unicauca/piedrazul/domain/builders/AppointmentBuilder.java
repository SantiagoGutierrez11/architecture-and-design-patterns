package co.unicauca.piedrazul.domain.builders;

import co.unicauca.piedrazul.domain.entities.Appointment;
import co.unicauca.piedrazul.domain.entities.Doctor;
import co.unicauca.piedrazul.domain.entities.Patient;

/**
 *
 * @author santi
 */
public abstract class AppointmentBuilder {

    protected Appointment appointment;
    
    public AppointmentBuilder() {
        this.createAppointment();
    }
    
    // Inicializa una cita nueva antes de construirla
    public void createAppointment() {
        appointment = new Appointment();
    }

    // Retorna la cita construida
    public Appointment getAppointment() {
        return appointment;
    }

    public Appointment getResult() {
        return appointment;
    }

    // Asigna los datos del paciente a la cita.
    // Regla de negocio: el paciente no puede ser nulo
    public abstract void buildPatientData(Patient patient);

    // Asigna los datos del profesional (doctor) a la cita.
    // Regla de negocio: varía según el tipo de cita.
    public abstract void buildProfessionalData(Doctor doctor);

    // Asigna la fecha y horario de la cita.
    // Regla de negocio: los horarios no pueden estar vacíos y end debe ser posterior a start.
    public abstract void buildDate(String date, String start, String end);

    // Define el tipo y estado inicial de la cita.
    // Regla de negocio: cada modalidad tiene su propio tipo y estado por defecto.
    public abstract void buildAppointmentType();

    // Define el quien agendo la cita
    // Regla de negocio: agendamiento manual y reagendamiento solo puede ser realizado por los roles Agendador, Medico, Terapista
    public abstract void buildScheduledBy();

    public abstract void buildScheduledByRole();
}
