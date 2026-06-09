package exercicio3;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClinicaDAO {

    public void criarTabelas() {
        String sqlPaciente = "CREATE TABLE IF NOT EXISTS pacientes ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT NOT NULL,"
                + "cpf TEXT NOT NULL,"
                + "telefone TEXT NOT NULL"
                + ");";

        String sqlMedico = "CREATE TABLE IF NOT EXISTS medicos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT NOT NULL,"
                + "especialidade TEXT NOT NULL,"
                + "crm TEXT NOT NULL"
                + ");";

        String sqlConsulta = "CREATE TABLE IF NOT EXISTS consultas ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "paciente_id INTEGER NOT NULL,"
                + "medico_id INTEGER NOT NULL,"
                + "data_hora TEXT NOT NULL,"
                + "status TEXT NOT NULL,"
                + "FOREIGN KEY (paciente_id) REFERENCES pacientes(id),"
                + "FOREIGN KEY (medico_id) REFERENCES medicos(id)"
                + ");";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON;");
            stmt.execute(sqlPaciente);
            stmt.execute(sqlMedico);
            stmt.execute(sqlConsulta);
            System.out.println("Tabelas prontas.");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabelas: " + e.getMessage());
        }
    }

    // Cadastrar paciente
    public void cadastrarPaciente(String nome, String cpf, String telefone) {
        String sql = "INSERT INTO pacientes (nome, cpf, telefone) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            pstmt.setString(2, cpf);
            pstmt.setString(3, telefone);
            pstmt.executeUpdate();
            System.out.println("Paciente cadastrado!");
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar paciente: " + e.getMessage());
        }
    }

    // Listar pacientes
    public List<Paciente> listarPacientes() {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM pacientes";
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Paciente(rs.getInt("id"), rs.getString("nome"),
                        rs.getString("cpf"), rs.getString("telefone")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar pacientes: " + e.getMessage());
        }
        return lista;
    }

    // Cadastrar médico
    public void cadastrarMedico(String nome, String especialidade, String crm) {
        String sql = "INSERT INTO medicos (nome, especialidade, crm) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            pstmt.setString(2, especialidade);
            pstmt.setString(3, crm);
            pstmt.executeUpdate();
            System.out.println("Médico cadastrado!");
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar médico: " + e.getMessage());
        }
    }

    // Listar médicos
    public List<Medico> listarMedicos() {
        List<Medico> lista = new ArrayList<>();
        String sql = "SELECT * FROM medicos";
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Medico(rs.getInt("id"), rs.getString("nome"),
                        rs.getString("especialidade"), rs.getString("crm")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar médicos: " + e.getMessage());
        }
        return lista;
    }

    // Agendar consulta
    public void agendarConsulta(int pacienteId, int medicoId, String dataHora) {
        String sql = "INSERT INTO consultas (paciente_id, medico_id, data_hora, status) VALUES (?, ?, ?, 'agendada')";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            conn.createStatement().execute("PRAGMA foreign_keys = ON;");
            pstmt.setInt(1, pacienteId);
            pstmt.setInt(2, medicoId);
            pstmt.setString(3, dataHora);
            pstmt.executeUpdate();
            System.out.println("Consulta agendada!");
        } catch (SQLException e) {
            System.out.println("Erro ao agendar consulta: " + e.getMessage());
        }
    }

    // Cancelar consulta
    public void cancelarConsulta(int consultaId) {
        String sql = "UPDATE consultas SET status = 'cancelada' WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, consultaId);
            int linhas = pstmt.executeUpdate();
            if (linhas > 0) {
                System.out.println("Consulta cancelada!");
            } else {
                System.out.println("Consulta não encontrada.");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao cancelar consulta: " + e.getMessage());
        }
    }

    // Listar consultas por médico
    public List<Consulta> listarPorMedico(int medicoId) {
        List<Consulta> lista = new ArrayList<>();
        String sql = "SELECT * FROM consultas WHERE medico_id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, medicoId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                lista.add(new Consulta(rs.getInt("id"), rs.getInt("paciente_id"),
                        rs.getInt("medico_id"), rs.getString("data_hora"), rs.getString("status")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar consultas: " + e.getMessage());
        }
        return lista;
    }

    // Listar consultas por paciente
    public List<Consulta> listarPorPaciente(int pacienteId) {
        List<Consulta> lista = new ArrayList<>();
        String sql = "SELECT * FROM consultas WHERE paciente_id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, pacienteId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                lista.add(new Consulta(rs.getInt("id"), rs.getInt("paciente_id"),
                        rs.getInt("medico_id"), rs.getString("data_hora"), rs.getString("status")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar consultas: " + e.getMessage());
        }
        return lista;
    }
}

