package exercicio3;

public class Medico {

    private int id;
    private String nome;
    private String especialidade;
    private String crm;

    public Medico(int id, String nome, String especialidade, String crm) {
        this.id = id;
        this.nome = nome;
        this.especialidade = especialidade;
        this.crm = crm;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEspecialidade() { return especialidade; }
    public String getCrm() { return crm; }

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public void setCrm(String crm) { this.crm = crm; }

    @Override
    public String toString() {
        return "ID: " + id + " | Dr(a): " + nome + " | Especialidade: " + especialidade + " | CRM: " + crm;
    }
}

