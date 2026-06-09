package exercicio2;

public class Produto {

    private int id;
    private String nome;
    private double preco;
    private int quantidade;
    private int categoriaId; // chave estrangeira para Categoria

    public Produto(int id, String nome, double preco, int quantidade, int categoriaId) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.categoriaId = categoriaId;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getQuantidade() { return quantidade; }
    public int getCategoriaId() { return categoriaId; }

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setPreco(double preco) { this.preco = preco; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public void setCategoriaId(int categoriaId) { this.categoriaId = categoriaId; }

    @Override
    public String toString() {
        return "ID: " + id + " | Produto: " + nome + " | Preço: R$" + preco
                + " | Qtd: " + quantidade + " | CategoriaID: " + categoriaId;
    }
}

