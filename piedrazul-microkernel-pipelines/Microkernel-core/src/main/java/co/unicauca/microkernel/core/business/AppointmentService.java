package co.unicauca.microkernel.core.business;

import co.unicauca.microkernel.common.entities.Appointment;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author santi
 */
public class AppointmentService {
    
    public List<Appointment> getAll(){
        List<Appointment> appointments = new ArrayList();

        Appointment appointmentOne = new Appointment(1001, "Santiago Gutierrez", "1002819524", "Pedro Ramierz", "20-03-2026");
        Appointment appointmentTwo = new Appointment(1002, "Andres Cepeda", "1002819522", "Alvaro Uribe", "20-04-2026");
        Appointment appointmentThree = new Appointment(1003, "Gustavo Petro", "1002819521", "Miguel Polo", "11-05-2026");
        Appointment appointmentFour = new Appointment(1004, "Abelardo De la Asprilla", "1002819520", "Ginner Ortega", "05-07-2026");

        appointments.add(appointmentOne);
        appointments.add(appointmentTwo);
        appointments.add(appointmentThree);
        appointments.add(appointmentFour);
        return appointments;
    }

    
}
