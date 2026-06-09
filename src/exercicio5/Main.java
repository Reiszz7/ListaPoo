package exercicio5;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        EmpresaDAO dao = new EmpresaDAO();
        dao.criarTabelas();

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== AVALIAÇÃO DE FUNCIONÁRIOS =====");
            System.out.println("1 - Cadastrar departamento");
            System.out.println("2 - Listar departamentos");
            System.out.println("3 - Cadastrar funcionário");
            System.out.println("4 - Listar funcionários");
            System.out.println("5 - Registrar avaliação");
            System.out.println("6 - Ver média de um funcionário");
            System.out.println("7 - Listar funcionários por departamento (ordenado por média)");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Nome do departamento: ");
                String nome = scanner.nextLine();
                dao.cadastrarDepartamento(nome);

            } else if (opcao == 2) {
                List<Departamento> lista = dao.listarDepartamentos();
                if (lista.isEmpty()) System.out.println("Nenhum departamento.");
                else for (Departamento d : lista) System.out.println(d);

            } else if (opcao == 3) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Cargo: ");
                String cargo = scanner.nextLine();
                System.out.print("ID do departamento: ");
                int dId = scanner.nextInt();
                scanner.nextLine();
                dao.cadastrarFuncionario(nome, cargo, dId);

            } else if (opcao == 4) {
                List<Funcionario> lista = dao.listarFuncionarios();
                if (lista.isEmpty()) System.out.println("Nenhum funcionário.");
                else for (Funcionario f : lista) System.out.println(f);

            } else if (opcao == 5) {
                System.out.print("ID do funcionário: ");
                int fId = scanner.nextInt();
                System.out.print("Nota (0 a 10): ");
                double nota = scanner.nextDouble();
                scanner.nextLine();
                System.out.print("Data (ex: 2025-06-01): ");
                String data = scanner.nextLine();
                System.out.print("Observação: ");
                String obs = scanner.nextLine();
                dao.registrarAvaliacao(fId, nota, data, obs);

            } else if (opcao == 6) {
                System.out.print("ID do funcionário: ");
                int fId = scanner.nextInt();
                scanner.nextLine();
                dao.calcularMedia(fId);

            } else if (opcao == 7) {
                System.out.print("ID do departamento: ");
                int dId = scanner.nextInt();
                scanner.nextLine();
                dao.listarPorDepartamentoOrdenadoPorMedia(dId);

            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        System.out.println("Encerrando sistema...");
        scanner.close();
    }
}

