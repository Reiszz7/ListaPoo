package exercicio2;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstoqueDAO {

    // Cria as duas tabelas se não existirem
    public void criarTabelas() {
        String sqlCategoria = "CREATE TABLE IF NOT EXISTS categorias ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT NOT NULL"
                + ");";

        // categoriaId é chave estrangeira referenciando categorias(id)
        String sqlProduto = "CREATE TABLE IF NOT EXISTS produtos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT NOT NULL,"
                + "preco REAL NOT NULL,"
                + "quantidade INTEGER NOT NULL,"
                + "categoria_id INTEGER NOT NULL,"
                + "FOREIGN KEY (categoria_id) REFERENCES categorias(id)"
                + ");";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON;");
            stmt.execute(sqlCategoria);
            stmt.execute(sqlProduto);
            System.out.println("Tabelas prontas.");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabelas: " + e.getMessage());
        }
    }

    // Cadastrar categoria
    public void cadastrarCategoria(String nome) {
        String sql = "INSERT INTO categorias (nome) VALUES (?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            pstmt.executeUpdate();
            System.out.println("Categoria cadastrada!");
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar categoria: " + e.getMessage());
        }
    }

    // Listar categorias
    public List<Categoria> listarCategorias() {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categorias";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Categoria(rs.getInt("id"), rs.getString("nome")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar categorias: " + e.getMessage());
        }

        return lista;
    }

    // Cadastrar produto vinculado a uma categoria
    public void cadastrarProduto(String nome, double preco, int quantidade, int categoriaId) {
        String sql = "INSERT INTO produtos (nome, preco, quantidade, categoria_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            conn.createStatement().execute("PRAGMA foreign_keys = ON;");
            pstmt.setString(1, nome);
            pstmt.setDouble(2, preco);
            pstmt.setInt(3, quantidade);
            pstmt.setInt(4, categoriaId);
            pstmt.executeUpdate();
            System.out.println("Produto cadastrado!");
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar produto: " + e.getMessage());
        }
    }

    // Listar produtos por categoria
    public List<Produto> listarPorCategoria(int categoriaId) {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE categoria_id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, categoriaId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                lista.add(new Produto(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getDouble("preco"),
                        rs.getInt("quantidade"),
                        rs.getInt("categoria_id")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        }

        return lista;
    }

    // Atualizar quantidade em estoque
    public void atualizarQuantidade(int produtoId, int novaQuantidade) {
        String sql = "UPDATE produtos SET quantidade = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, novaQuantidade);
            pstmt.setInt(2, produtoId);
            int linhas = pstmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("Estoque atualizado!");
            } else {
                System.out.println("Produto não encontrado.");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar estoque: " + e.getMessage());
        }
    }
}

