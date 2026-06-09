package exercicio4;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        BancoDAO dao = new BancoDAO();
        dao.criarTabelas();

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== SISTEMA BANCÁRIO =====");
            System.out.println("1 - Cadastrar correntista");
            System.out.println("2 - Listar correntistas");
            System.out.println("3 - Abrir conta");
            System.out.println("4 - Listar contas");
            System.out.println("5 - Consultar saldo");
            System.out.println("6 - Depositar");
            System.out.println("7 - Sacar");
            System.out.println("8 - Ver extrato");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("CPF: ");
                String cpf = scanner.nextLine();
                dao.cadastrarCorrentista(nome, cpf);

            } else if (opcao == 2) {
                List<Correntista> lista = dao.listarCorrentistas();
                if (lista.isEmpty()) System.out.println("Nenhum correntista.");
                else for (Correntista c : lista) System.out.println(c);

            } else if (opcao == 3) {
                System.out.print("Número da conta: ");
                String num = scanner.nextLine();
                System.out.print("Saldo inicial: ");
                double saldo = scanner.nextDouble();
                System.out.print("ID do correntista: ");
                int cId = scanner.nextInt();
                scanner.nextLine();
                dao.abrirConta(num, saldo, cId);

            } else if (opcao == 4) {
                List<ContaBancaria> lista = dao.listarContas();
                if (lista.isEmpty()) System.out.println("Nenhuma conta.");
                else for (ContaBancaria c : lista) System.out.println(c);

            } else if (opcao == 5) {
                System.out.print("ID da conta: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                dao.consultarSaldo(id);

            } else if (opcao == 6) {
                System.out.print("ID da conta: ");
                int id = scanner.nextInt();
                System.out.print("Valor a depositar: ");
                double val = scanner.nextDouble();
                scanner.nextLine();
                dao.depositar(id, val);

            } else if (opcao == 7) {
                System.out.print("ID da conta: ");
                int id = scanner.nextInt();
                System.out.print("Valor a sacar: ");
                double val = scanner.nextDouble();
                scanner.nextLine();
                dao.sacar(id, val);

            } else if (opcao == 8) {
                System.out.print("ID da conta: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                dao.verExtrato(id);

            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        System.out.println("Encerrando sistema...");
        scanner.close();
    }
}

