public class AyudaDiagnostica extends Orden {

    private String nombreExamen;
    private int cantidad;
    private double costo;

    public AyudaDiagnostica(int numeroOrden, String cedulaPaciente,String cedulaMedico, 
    Date fecha,String nombreExamen, int cantidad, double costo) {
            super(numeroOrden, cedulaPaciente, cedulaMedico, fecha);
            this.nombreExamen = nombreExamen;
            this.cantidad = cantidad;
            this.costo = costo;
    }
}
