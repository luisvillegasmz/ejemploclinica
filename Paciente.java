public class Paciente extends Persona {

    private String genero;
    private Seguro seguro;
    private ContactoEmergencia contacto;

    public Paciente(String nombreCompleto, String cedula, String telefono,
                    String correo, String direccion, String fechaNacimiento,
                    String genero, Seguro seguro, ContactoEmergencia contacto) {

        super(nombreCompleto, cedula, telefono, correo, direccion, fechaNacimiento);

        this.genero = genero;
        this.seguro = seguro;
        this.contacto = contacto;
    }

    public Seguro getSeguro() {
        return seguro;
    }

}
