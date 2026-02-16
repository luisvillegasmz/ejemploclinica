public class Seguro {
    private String nombreCompania;
    private String numeroPoliza;
    private boolean activa;
    private String fechaFin;

    public Seguro(String nombreCompania, String numeroPoliza,
                  boolean activa, String fechaFin) {

        this.nombreCompania = nombreCompania;
        this.numeroPoliza = numeroPoliza;
        this.activa = activa;
        this.fechaFin = fechaFin;
    }
    public boolean isActiva() {
        return activa;
    }
}
s