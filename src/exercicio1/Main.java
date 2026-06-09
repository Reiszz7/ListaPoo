package exercicio1;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ClienteDAO dao = new ClienteDAO();
        dao.criarTabela();

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE CLIENTES =====");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar todos os clientes");
            System.out.println("3 - Buscar por CPF");
            System.out.println("4 - Atualizar email e telefone");
            System.out.println("5 - Remover cliente");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpa o buffer

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("CPF: ");
                String cpf = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                System.out.print("Telefone: ");
                String telefone = scanner.nextLine();
                System.out.print("Data de cadastro (ex: 2025-06-01): ");
                String data = scanner.nextLine();

                Cliente c = new Cliente(nome, cpf, email, telefone, data);
                dao.cadastrar(c);

            } else if (opcao == 2) {
                List<Cliente> lista = dao.listarTodos();
                if (lista.isEmpty()) {
                    System.out.println("Nenhum cliente cadastrado.");
                } else {
                    for (Cliente c : lista) {
                        System.out.println(c);
                    }
                }

            } else if (opcao == 3) {
                System.out.print("Digite o CPF: ");
                String cpf = scanner.nextLine();
                Cliente c = dao.buscarPorCpf(cpf);
                if (c != null) {
                    System.out.println(c);
                } else {
                    System.out.println("Cliente não encontrado.");
                }

            } else if (opcao == 4) {
                System.out.print("CPF do cliente: ");
                String cpf = scanner.nextLine();
                System.out.print("Novo email: ");
                String email = scanner.nextLine();
                System.out.print("Novo telefone: ");
                String telefone = scanner.nextLine();
                dao.atualizar(cpf, email, telefone);

            } else if (opcao == 5) {
                System.out.print("CPF do cliente a remover: ");
                String cpf = scanner.nextLine();
                dao.remover(cpf);

            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        System.out.println("Encerrando sistema...");
        scanner.close();
    }
}

