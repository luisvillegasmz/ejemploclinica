public class Medico extends Persona {
    private String especialidad;
    public Medico(String nombreCompleto, String cedula, String telefono,
                  String correo, String direccion, String fechaNacimiento,
                  String especialidad) {

        super(nombreCompleto, cedula, telefono, correo, direccion, fechaNacimiento);
        this.especialidad = especialidad;
    }
}
