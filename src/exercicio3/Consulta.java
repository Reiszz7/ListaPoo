package exercicio3;

public class Consulta {

    private int id;
    private int pacienteId;
    private int medicoId;
    private String dataHora;
    private String status; // "agendada" ou "cancelada"

    public Consulta(int id, int pacienteId, int medicoId, String dataHora, String status) {
        this.id = id;
        this.pacienteId = pacienteId;
        this.medicoId = medicoId;
        this.dataHora = dataHora;
        this.status = status;
    }

    public int getId() { return id; }
    public int getPacienteId() { return pacienteId; }
    public int getMedicoId() { return medicoId; }
    public String getDataHora() { return dataHora; }
    public String getStatus() { return status; }

    public void setId(int id) { this.id = id; }
    public void setPacienteId(int pacienteId) { this.pacienteId = pacienteId; }
    public void setMedicoId(int medicoId) { this.medicoId = medicoId; }
    public void setDataHora(String dataHora) { this.dataHora = dataHora; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "ID: " + id + " | PacienteID: " + pacienteId + " | MedicoID: " + medicoId
                + " | Data: " + dataHora + " | Status: " + status;
    }
}

