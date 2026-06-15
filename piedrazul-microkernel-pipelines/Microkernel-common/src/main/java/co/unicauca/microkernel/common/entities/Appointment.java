package co.unicauca.microkernel.common.entities;

/**
 *
 * @author santi
 */
public class Appointment {
    
    private int id;
    private String namePatient;
    private String documentPatient;
    private String nameDoctor;
    private String date;
    
    public Appointment(int id, String namePatient,String documentPatient, String nameDoctor, String date) {
        this.id = id;
        this.namePatient = namePatient;
        this.documentPatient = documentPatient;
        this.nameDoctor = nameDoctor;
        this.date = date;
    }
 
    public String getDocumentPatient() {
        return documentPatient;
    }

    public void setDocumentPatient(String documentPatient) {
        this.documentPatient = documentPatient;
    }
   
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNamePatient() {
        return namePatient;
    }

    public void setNamePatient(String namePatient) {
        this.namePatient = namePatient;
    }

    public String getNameDoctor() {
        return nameDoctor;
    }

    public void setNameDoctor(String nameDoctor) {
        this.nameDoctor = nameDoctor;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
