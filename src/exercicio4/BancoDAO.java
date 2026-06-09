package exercicio4;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class BancoDAO {

    public void criarTabelas() {
        String sqlCorrentista = "CREATE TABLE IF NOT EXISTS correntistas ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT NOT NULL,"
                + "cpf TEXT NOT NULL UNIQUE"
                + ");";

        String sqlConta = "CREATE TABLE IF NOT EXISTS contas ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "numero_conta TEXT NOT NULL UNIQUE,"
                + "saldo REAL NOT NULL,"
                + "correntista_id INTEGER NOT NULL,"
                + "FOREIGN KEY (correntista_id) REFERENCES correntistas(id)"
                + ");";

        // extrato registra cada operação com tipo, valor e data/hora
        String sqlExtrato = "CREATE TABLE IF NOT EXISTS extrato ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "conta_id INTEGER NOT NULL,"
                + "tipo TEXT NOT NULL,"
                + "valor REAL NOT NULL,"
                + "data_hora TEXT NOT NULL,"
                + "FOREIGN KEY (conta_id) REFERENCES contas(id)"
                + ");";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON;");
            stmt.execute(sqlCorrentista);
            stmt.execute(sqlConta);
            stmt.execute(sqlExtrato);
            System.out.println("Tabelas prontas.");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabelas: " + e.getMessage());
        }
    }

    // Cadastrar correntista
    public void cadastrarCorrentista(String nome, String cpf) {
        String sql = "INSERT INTO correntistas (nome, cpf) VALUES (?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nome);
            pstmt.setString(2, cpf);
            pstmt.executeUpdate();
            System.out.println("Correntista cadastrado!");
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar correntista: " + e.getMessage());
        }
    }

    // Abrir conta para correntista
    public void abrirConta(String numeroConta, double saldoInicial, int correntistaId) {
        String sql = "INSERT INTO contas (numero_conta, saldo, correntista_id) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            conn.createStatement().execute("PRAGMA foreign_keys = ON;");
            pstmt.setString(1, numeroConta);
            pstmt.setDouble(2, saldoInicial);
            pstmt.setInt(3, correntistaId);
            pstmt.executeUpdate();
            System.out.println("Conta aberta com saldo inicial de R$" + String.format("%.2f", saldoInicial));
        } catch (SQLException e) {
            System.out.println("Erro ao abrir conta: " + e.getMessage());
        }
    }

    // Consultar saldo
    public void consultarSaldo(int contaId) {
        String sql = "SELECT numero_conta, saldo FROM contas WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, contaId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                System.out.println("Conta: " + rs.getString("numero_conta")
                        + " | Saldo: R$" + String.format("%.2f", rs.getDouble("saldo")));
            } else {
                System.out.println("Conta não encontrada.");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao consultar saldo: " + e.getMessage());
        }
    }

    // Depositar
    public void depositar(int contaId, double valor) {
        String sqlAtualiza = "UPDATE contas SET saldo = saldo + ? WHERE id = ?";
        String sqlExtrato = "INSERT INTO extrato (conta_id, tipo, valor, data_hora) VALUES (?, 'deposito', ?, ?)";
        String agora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        try (Connection conn = Conexao.conectar()) {
            conn.createStatement().execute("PRAGMA foreign_keys = ON;");

            PreparedStatement pAtualiza = conn.prepareStatement(sqlAtualiza);
            pAtualiza.setDouble(1, valor);
            pAtualiza.setInt(2, contaId);
            int linhas = pAtualiza.executeUpdate();

            if (linhas == 0) {
                System.out.println("Conta não encontrada.");
                return;
            }

            PreparedStatement pExtrato = conn.prepareStatement(sqlExtrato);
            pExtrato.setInt(1, contaId);
            pExtrato.setDouble(2, valor);
            pExtrato.setString(3, agora);
            pExtrato.executeUpdate();

            System.out.println("Depósito de R$" + String.format("%.2f", valor) + " realizado!");
        } catch (SQLException e) {
            System.out.println("Erro ao depositar: " + e.getMessage());
        }
    }

    // Sacar
    public void sacar(int contaId, double valor) {
        // Primeiro verifica o saldo atual
        String sqlSaldo = "SELECT saldo FROM contas WHERE id = ?";

        try (Connection conn = Conexao.conectar()) {
            conn.createStatement().execute("PRAGMA foreign_keys = ON;");

            PreparedStatement pSaldo = conn.prepareStatement(sqlSaldo);
            pSaldo.setInt(1, contaId);
            ResultSet rs = pSaldo.executeQuery();

            if (!rs.next()) {
                System.out.println("Conta não encontrada.");
                return;
            }

            double saldoAtual = rs.getDouble("saldo");

            // Impede saque com saldo insuficiente
            if (valor > saldoAtual) {
                System.out.println("Saldo insuficiente! Saldo atual: R$" + String.format("%.2f", saldoAtual));
                return;
            }

            String sqlAtualiza = "UPDATE contas SET saldo = saldo - ? WHERE id = ?";
            PreparedStatement pAtualiza = conn.prepareStatement(sqlAtualiza);
            pAtualiza.setDouble(1, valor);
            pAtualiza.setInt(2, contaId);
            pAtualiza.executeUpdate();

            String agora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String sqlExtrato = "INSERT INTO extrato (conta_id, tipo, valor, data_hora) VALUES (?, 'saque', ?, ?)";
            PreparedStatement pExtrato = conn.prepareStatement(sqlExtrato);
            pExtrato.setInt(1, contaId);
            pExtrato.setDouble(2, valor);
            pExtrato.setString(3, agora);
            pExtrato.executeUpdate();

            System.out.println("Saque de R$" + String.format("%.2f", valor) + " realizado!");

        } catch (SQLException e) {
            System.out.println("Erro ao sacar: " + e.getMessage());
        }
    }

    // Listar extrato da conta
    public void verExtrato(int contaId) {
        String sql = "SELECT tipo, valor, data_hora FROM extrato WHERE conta_id = ? ORDER BY id";
        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, contaId);
            ResultSet rs = pstmt.executeQuery();
            System.out.println("--- EXTRATO ---");
            boolean vazio = true;
            while (rs.next()) {
                vazio = false;
                System.out.println(rs.getString("data_hora") + " | " + rs.getString("tipo")
                        + " | R$" + String.format("%.2f", rs.getDouble("valor")));
            }
            if (vazio) System.out.println("Nenhuma movimentação.");
        } catch (SQLException e) {
            System.out.println("Erro ao ver extrato: " + e.getMessage());
        }
    }

    // Listar correntistas
    public List<Correntista> listarCorrentistas() {
        List<Correntista> lista = new ArrayList<>();
        String sql = "SELECT * FROM correntistas";
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Correntista(rs.getInt("id"), rs.getString("nome"), rs.getString("cpf")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }
        return lista;
    }

    // Listar contas
    public List<ContaBancaria> listarContas() {
        List<ContaBancaria> lista = new ArrayList<>();
        String sql = "SELECT * FROM contas";
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new ContaBancaria(rs.getInt("id"), rs.getString("numero_conta"),
                        rs.getDouble("saldo"), rs.getInt("correntista_id")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar contas: " + e.getMessage());
        }
        return lista;
    }
}
