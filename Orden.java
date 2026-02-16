
public class Orden {
    protected int numeroOrden;
    protected String cedulaPaciente;
    protected String cedulaMedico;
    protected Date fecha;

    public Orden(int numeroOrden, String cedulaPaciente,
                 String cedulaMedico, Date fecha) {
        this.numeroOrden = numeroOrden;
        this.cedulaPaciente = cedulaPaciente;
        this.cedulaMedico = cedulaMedico;
        this.fecha = fecha;
    }
}
