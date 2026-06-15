package co.unicauca.piedrazul.domain.entities;

/**
 *
 * @author santi
 */
public class Patient extends Person {
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    String phoneNumber;
    
    public String getPhoneNumber() {
        return this.phoneNumber;
    }
}
