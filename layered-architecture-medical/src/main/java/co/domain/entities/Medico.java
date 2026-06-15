package co.domain.entities;

public class Medico {
    private int id;
    private String nombre;
    private String apellido;
    private TipoMedico tipo;
    private Boolean atiendeSiempre;

    public Medico() {
    }

    public Medico(int id, String nombre, String apellido, TipoMedico tipo, Boolean atiendeSiempre) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipo = tipo;
        this.atiendeSiempre = atiendeSiempre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public TipoMedico getTipo() {
        return tipo;
    }

    public void setTipo(TipoMedico tipo) {
        this.tipo = tipo;
    }

    public Boolean getAtiendeSiempre() {
        return atiendeSiempre;
    }

    public void setAtiendeSiempre(Boolean atiendeSiempre) {
        this.atiendeSiempre = atiendeSiempre;
    }

}