

public class HistoriaClinica {
    private String cedulaPaciente;
    private HashMap<String, String> registros;

    public HistoriaClinica(String cedulaPaciente) {

        this.cedulaPaciente = cedulaPaciente;
        registros = new HashMap<>();
    }

    public void agregarRegistro(String fecha, String diagnostico) {

        registros.put(fecha, diagnostico);
    }

}
