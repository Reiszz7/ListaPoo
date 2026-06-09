package exercicio1;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // Cria a tabela se ainda não existir
    public void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS clientes ("
                + "cpf TEXT PRIMARY KEY,"
                + "nome TEXT NOT NULL,"
                + "email TEXT NOT NULL,"
                + "telefone TEXT NOT NULL,"
                + "data_cadastro TEXT NOT NULL"
                + ");";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabela 'clientes' pronta.");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }

    // Cadastrar novo cliente
    public void cadastrar(Cliente cliente) {
        // Verifica se CPF já existe antes de inserir
        if (buscarPorCpf(cliente.getCpf()) != null) {
            System.out.println("Erro: já existe um cliente com o CPF " + cliente.getCpf());
            return;
        }

        String sql = "INSERT INTO clientes (cpf, nome, email, telefone, data_cadastro) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cliente.getCpf());
            pstmt.setString(2, cliente.getNome());
            pstmt.setString(3, cliente.getEmail());
            pstmt.setString(4, cliente.getTelefone());
            pstmt.setString(5, cliente.getDataCadastro());
            pstmt.executeUpdate();
            System.out.println("Cliente cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar cliente: " + e.getMessage());
        }
    }

    // Listar todos os clientes
    public List<Cliente> listarTodos() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Cliente c = new Cliente(
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("email"),
                        rs.getString("telefone"),
                        rs.getString("data_cadastro")
                );
                lista.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar clientes: " + e.getMessage());
        }

        return lista;
    }

    // Buscar por CPF
    public Cliente buscarPorCpf(String cpf) {
        String sql = "SELECT * FROM clientes WHERE cpf = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cpf);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Cliente(
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("email"),
                        rs.getString("telefone"),
                        rs.getString("data_cadastro")
                );
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar cliente: " + e.getMessage());
        }

        return null;
    }

    // Atualizar email ou telefone
    public void atualizar(String cpf, String novoEmail, String novoTelefone) {
        if (buscarPorCpf(cpf) == null) {
            System.out.println("Erro: cliente com CPF " + cpf + " não encontrado.");
            return;
        }

        String sql = "UPDATE clientes SET email = ?, telefone = ? WHERE cpf = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, novoEmail);
            pstmt.setString(2, novoTelefone);
            pstmt.setString(3, cpf);
            pstmt.executeUpdate();
            System.out.println("Cliente atualizado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar cliente: " + e.getMessage());
        }
    }

    // Remover cliente
    public void remover(String cpf) {
        if (buscarPorCpf(cpf) == null) {
            System.out.println("Erro: cliente com CPF " + cpf + " não encontrado.");
            return;
        }

        String sql = "DELETE FROM clientes WHERE cpf = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cpf);
            pstmt.executeUpdate();
            System.out.println("Cliente removido com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao remover cliente: " + e.getMessage());
        }
    }
}

