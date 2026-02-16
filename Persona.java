public class Persona {
    protected String nombreCompleto;
    protected String cedula;
    protected String telefono;
    protected String correo;
    protected String direccion;
    protected String fechaNacimiento;
    public Persona(String nombreCompleto, String cedula, String telefono,
                   String correo, String direccion, String fechaNacimiento) {

        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }
    public String getCedula() {
        return cedula;
    }
}
