public class OrdenMedicamento extends Orden {
    private String nombreMedicamento;
    private String dosis;
    private int duracion;
    private double costo;

    public OrdenMedicamento(int numeroOrden, String cedulaPaciente,
                            String cedulaMedico, Date fecha,
                            String nombreMedicamento,
                            String dosis, int duracion, double costo) {

        super(numeroOrden, cedulaPaciente, cedulaMedico, fecha);
        this.nombreMedicamento = nombreMedicamento;
        this.dosis = dosis;
        this.duracion = duracion;
        this.costo = costo;
    }
}
