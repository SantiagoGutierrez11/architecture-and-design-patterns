package co.unicauca.piedrazul.domain.entities;

/**
 *
 * @author santi
 */
public class Appointment {
    private int id;
    private Doctor doctor;
    private Patient patient;
    private String date;
    private String start;
    private String end;
    private String type;
    private String status;

    private String scheduledBy;      // quién agendó la cita
    private String scheduledByRole;  // con qué rol la agendó
    
    public String getScheduledBy() {
        return scheduledBy;
    }

    public void setScheduledBy(String scheduledBy) {
        this.scheduledBy = scheduledBy;
    }

    public String getScheduledByRole() {
        return scheduledByRole;
    }

    public void setScheduledByRole(String scheduledByRole) {
        this.scheduledByRole = scheduledByRole;
    }
    
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
    
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStart() {
        return start;
    }

    public void setStart(String start) {
        this.start = start;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    
    @Override
    public String toString() {
        String doctorName = (doctor != null)
            ? doctor.getFirstName() + " " + doctor.getFirstSurName()
            : "Sin asignar";
        String patientName = (patient != null)
            ? patient.getFirstName() + " " + patient.getFirstSurName()
            : "Sin asignar";

        return "Appointment{" +
               "\n  id="       + id +
               "\n  paciente=" + patientName +
               "\n  doctor="   + doctorName +
               "\n  fecha="    + date +
               "\n  inicio="   + start +
               "\n  fin="      + end +
               "\n  tipo="     + type +
               "\n  estado="   + status +
               "\n}";
    }

}
