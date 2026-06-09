package exercicio5;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpresaDAO {

    public void criarTabelas() {
        String sqlDept = "CREATE TABLE IF NOT EXISTS departamentos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT NOT NULL"
                + ");";

        String sqlFunc = "CREATE TABLE IF NOT EXISTS funcionarios ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT NOT NULL,"
                + "cargo TEXT NOT NULL,"
                + "departamento_id INTEGER NOT NULL,"
                + "FOREIGN KEY (departamento_id) REFERENCES departamentos(id)"
                + ");";

        // Um funcionário pode ter VÁRIAS avaliações (relacionamento 1 para muitos)
        String sqlAval = "CREATE TABLE IF NOT EXISTS avaliacoes ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "funcionario_id INTEGER NOT NULL,"
                + "nota REAL NOT NULL,"
                + "data TEXT NOT NULL,"
                + "observacao TEXT,"
                + "FOREIGN KEY (funcionario_id) REFERENCES funcionarios(id)"
                + ");";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON;");
            stmt.execute(sqlDept);
            stmt.execute(sqlFunc);
            stmt.execute(sqlAval);
            System.out.println("Tabelas prontas.");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabelas: " + e.getMessage());
        }
    }

    // Cadastrar departamento
    public void cadastrarDepartamento(String nome) {
        String sql = "INSERT INTO departamentos (nome) VALUES (?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            pstmt.executeUpdate();
            System.out.println("Departamento cadastrado!");
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // Listar departamentos
    public List<Departamento> listarDepartamentos() {
        List<Departamento> lista = new ArrayList<>();
        String sql = "SELECT * FROM departamentos";
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Departamento(rs.getInt("id"), rs.getString("nome")));
            }
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        return lista;
    }

    // Cadastrar funcionário
    public void cadastrarFuncionario(String nome, String cargo, int departamentoId) {
        String sql = "INSERT INTO funcionarios (nome, cargo, departamento_id) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            conn.createStatement().execute("PRAGMA foreign_keys = ON;");
            pstmt.setString(1, nome);
            pstmt.setString(2, cargo);
            pstmt.setInt(3, departamentoId);
            pstmt.executeUpdate();
            System.out.println("Funcionário cadastrado!");
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // Listar funcionários
    public List<Funcionario> listarFuncionarios() {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM funcionarios";
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Funcionario(rs.getInt("id"), rs.getString("nome"),
                        rs.getString("cargo"), rs.getInt("departamento_id")));
            }
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        return lista;
    }

    // Registrar avaliação de um funcionário
    public void registrarAvaliacao(int funcionarioId, double nota, String data, String observacao) {
        String sql = "INSERT INTO avaliacoes (funcionario_id, nota, data, observacao) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            conn.createStatement().execute("PRAGMA foreign_keys = ON;");
            pstmt.setInt(1, funcionarioId);
            pstmt.setDouble(2, nota);
            pstmt.setString(3, data);
            pstmt.setString(4, observacao);
            pstmt.executeUpdate();
            System.out.println("Avaliação registrada!");
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // Calcular média das avaliações de um funcionário
    public void calcularMedia(int funcionarioId) {
        String sql = "SELECT AVG(nota) as media FROM avaliacoes WHERE funcionario_id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, funcionarioId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                double media = rs.getDouble("media");
                System.out.println("Média do funcionário ID " + funcionarioId + ": " + String.format("%.2f", media));
            }
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // Listar funcionários de um departamento ordenados pela média de avaliações
    public void listarPorDepartamentoOrdenadoPorMedia(int departamentoId) {
        // Usamos LEFT JOIN para incluir funcionários sem avaliação (media = 0)
        // ORDER BY media DESC = do maior para o menor
        String sql = "SELECT f.id, f.nome, f.cargo, COALESCE(AVG(a.nota), 0) as media "
                + "FROM funcionarios f "
                + "LEFT JOIN avaliacoes a ON f.id = a.funcionario_id "
                + "WHERE f.departamento_id = ? "
                + "GROUP BY f.id, f.nome, f.cargo "
                + "ORDER BY media DESC";

        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, departamentoId);
            ResultSet rs = pstmt.executeQuery();
            System.out.println("--- Funcionários do departamento (por média) ---");
            boolean vazio = true;
            while (rs.next()) {
                vazio = false;
                System.out.println("ID: " + rs.getInt("id")
                        + " | " + rs.getString("nome")
                        + " | " + rs.getString("cargo")
                        + " | Média: " + String.format("%.2f", rs.getDouble("media")));
            }
            if (vazio) System.out.println("Nenhum funcionário neste departamento.");
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}

