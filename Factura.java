public class Factura {
    private Paciente paciente;
    private Medico medico;
    private double total;

    public Factura(Paciente paciente, Medico medico, double total) {
        this.paciente = paciente;
        this.medico = medico;
        this.total = total;
    }

    public void imprimirFactura() {
        System.out.println("Paciente: " + paciente.getNombreCompleto());
        System.out.println("Total: $" + total);
    }

}
