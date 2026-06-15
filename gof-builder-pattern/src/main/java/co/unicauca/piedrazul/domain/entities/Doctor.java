package co.unicauca.piedrazul.domain.entities;

/**
 *
 * @author santi
 */
public class Doctor  extends Person{
       
    private String speciality;
    private String role;

    public void setRole(String role) {
        this.role = role;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }
    
    public String getRole() {
        return role;
    }


    
}
