package exercicio1;

public class Cliente {

    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private String dataCadastro;

    public Cliente(String nome, String cpf, String email, String telefone, String dataCadastro) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.dataCadastro = dataCadastro;
    }

    // Getters
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public String getDataCadastro() { return dataCadastro; }

    // Setters
    public void setNome(String nome) { this.nome = nome; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public void setEmail(String email) { this.email = email; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setDataCadastro(String dataCadastro) { this.dataCadastro = dataCadastro; }

    @Override
    public String toString() {
        return "Nome: " + nome + " | CPF: " + cpf + " | Email: " + email
                + " | Telefone: " + telefone + " | Cadastro: " + dataCadastro;
    }
}

