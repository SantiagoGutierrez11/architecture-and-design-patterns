package co.unicauca.piedrazul.domain.facade;

import co.unicauca.piedrazul.domain.services.interfaces.IAuditService;
import co.unicauca.piedrazul.domain.services.interfaces.INotificationService;
import co.unicauca.piedrazul.domain.entities.Appointment;
import co.unicauca.piedrazul.domain.services.interfaces.IAppointmentService;

/**
 * Fachada que simplifica la interacción entre los diferentes subsistemas
 * de la plataforma: agendamiento, notificaciones y auditoría.
 *
 * El cliente solo habla con esta clase — no sabe que existen tres
 * servicios distintos trabajando por debajo.
 */
public class AppointmentFacade {

    // los tres subsistemas se reciben por interfaz, no por implementación concreta
    // así se puede cambiar PostgreSQL por MongoDB, o email por SMS, sin tocar esta clase
    private final IAppointmentService scheduler;
    private final INotificationService notification;
    private final IAuditService audit;

    public AppointmentFacade(IAppointmentService scheduler,
                             INotificationService notification,
                             IAuditService audit) {
        this.scheduler    = scheduler;
        this.notification = notification;
        this.audit        = audit;
    }

    public void createAppointment(Appointment appointment) {
        // primero se intenta persistir — si falla, no tiene sentido notificar ni auditar
        boolean scheduled = scheduler.scheduleAppointment(appointment);

        if (scheduled) {
            // el orden importa: primero el usuario se entera, después queda el registro
            notification.notifyUser(appointment);
            audit.register("Cita creada para paciente ID: "
                    + appointment.getPatient().getId());
        }
        // si scheduled == false, la fachada simplemente no hace nada más
        // el manejo del error le corresponde al scheduler, no a esta clase
    }

    public void cancelAppointment(Appointment appointment) {
        // se pasa el ID, no el objeto completo — el scheduler solo necesita saber cuál borrar
        boolean cancelled = scheduler.cancelAppointment(appointment.getAppointmentId());

        if (cancelled) {
            notification.notifyUser(appointment);
            // aquí se audita el ID de la cita, no el del paciente
            // porque lo que interesa rastrear es qué cita desapareció
            audit.register("Cita cancelada, ID: " + appointment.getAppointmentId());
        }
    }
}