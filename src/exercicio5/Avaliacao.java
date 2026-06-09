package exercicio5;

public class Avaliacao {

    private int id;
    private int funcionarioId;
    private double nota;        // nota de 0 a 10
    private String data;
    private String observacao;

    public Avaliacao(int id, int funcionarioId, double nota, String data, String observacao) {
        this.id = id;
        this.funcionarioId = funcionarioId;
        this.nota = nota;
        this.data = data;
        this.observacao = observacao;
    }

    public int getId() { return id; }
    public int getFuncionarioId() { return funcionarioId; }
    public double getNota() { return nota; }
    public String getData() { return data; }
    public String getObservacao() { return observacao; }

    public void setId(int id) { this.id = id; }
    public void setFuncionarioId(int funcionarioId) { this.funcionarioId = funcionarioId; }
    public void setNota(double nota) { this.nota = nota; }
    public void setData(String data) { this.data = data; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    @Override
    public String toString() {
        return "ID: " + id + " | FuncID: " + funcionarioId + " | Nota: " + nota
                + " | Data: " + data + " | Obs: " + observacao;
    }
}

