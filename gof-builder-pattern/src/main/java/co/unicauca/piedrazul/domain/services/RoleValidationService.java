package co.unicauca.piedrazul.domain.services;

/**
 *
 * @author santi
 */
public class RoleValidationService {
    
    // Roles válidos para registrar citas manuales
    private static final String ROL_MEDICO    = "MEDICO";
    private static final String ROL_TERAPISTA = "TERAPISTA";
    private static final String ROL_AGENDADOR = "AGENDADOR";
    
    //Roles válidos para registrar citas autonomas
    private static final String ROL_PACIENTE = "PACIENTE";
   
    // 1) valida que el rol permita registrar citas manuales
    
    public void validateRoleForManual(String role) {
        if (role == null || role.isBlank()) {
            throw new IllegalArgumentException("El rol no puede estar vacío.");
        }
        if (!ROL_MEDICO.equalsIgnoreCase(role) &&
            !ROL_TERAPISTA.equalsIgnoreCase(role) && !ROL_AGENDADOR.equalsIgnoreCase(role)) {
            throw new IllegalArgumentException(
                "El rol '" + role + "' no tiene permiso para registrar citas manuales. " +
                "Roles permitidos: " + ROL_MEDICO + ", " + ROL_TERAPISTA + ", " + ROL_AGENDADOR);
        }
    }
    
        
    // 2) Valida que el rol permita realizar un Agendamineto Autonomo
    
    public void validateRoleForSelfService(String role) {
        validateRole(role); // primero verifica que sea un rol válido del sistema
        if (!ROL_PACIENTE.equalsIgnoreCase(role)) {
            throw new IllegalArgumentException(
                "El rol '" + role + "' no tiene permiso para registrar citas self-service. " +
                "Rol permitido: " + ROL_PACIENTE);
        }
    }
    
    // 2) Valida que el rol permita realizar un REAGENDAMIENTO

    public void validateRoleForReschedule(String role) {
        validateRole(role); // primero verifica que sea un rol válido del sistema
        if (!ROL_MEDICO.equalsIgnoreCase(role) &&
            !ROL_TERAPISTA.equalsIgnoreCase(role) &&
            !ROL_AGENDADOR.equalsIgnoreCase(role)) {
            throw new IllegalArgumentException(
                "El rol '" + role + "' no tiene permiso para reagendar citas. " +
                "Roles permitidos: " + ROL_MEDICO + ", " + ROL_TERAPISTA +
                ", " + ROL_AGENDADOR);
        }
    }


    // 2) Valida que el rol sea válido dentro del sistema

    public void validateRole(String role) {
        if (role == null || role.isBlank()) {
            throw new IllegalArgumentException("El rol no puede estar vacío.");
        }
        if (!ROL_MEDICO.equalsIgnoreCase(role) &&
            !ROL_TERAPISTA.equalsIgnoreCase(role) &&
            !"AGENDADOR".equalsIgnoreCase(role) &&
            !"PACIENTE".equalsIgnoreCase(role)) {
            throw new IllegalArgumentException(
                "El rol '" + role + "' no es un rol válido en el sistema.");
        }
    }
}
