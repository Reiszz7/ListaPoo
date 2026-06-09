package exercicio5;

public class Funcionario {

    private int id;
    private String nome;
    private String cargo;
    private int departamentoId;

    public Funcionario(int id, String nome, String cargo, int departamentoId) {
        this.id = id;
        this.nome = nome;
        this.cargo = cargo;
        this.departamentoId = departamentoId;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCargo() { return cargo; }
    public int getDepartamentoId() { return departamentoId; }

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public void setDepartamentoId(int departamentoId) { this.departamentoId = departamentoId; }

    @Override
    public String toString() {
        return "ID: " + id + " | Funcionário: " + nome + " | Cargo: " + cargo
                + " | DeptID: " + departamentoId;
    }
}

