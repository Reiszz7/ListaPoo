package exercicio3;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ClinicaDAO dao = new ClinicaDAO();
        dao.criarTabelas();

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE AGENDAMENTO =====");
            System.out.println("1 - Cadastrar paciente");
            System.out.println("2 - Listar pacientes");
            System.out.println("3 - Cadastrar médico");
            System.out.println("4 - Listar médicos");
            System.out.println("5 - Agendar consulta");
            System.out.println("6 - Cancelar consulta");
            System.out.println("7 - Listar consultas por médico");
            System.out.println("8 - Listar consultas por paciente");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("CPF: ");
                String cpf = scanner.nextLine();
                System.out.print("Telefone: ");
                String tel = scanner.nextLine();
                dao.cadastrarPaciente(nome, cpf, tel);

            } else if (opcao == 2) {
                List<Paciente> lista = dao.listarPacientes();
                if (lista.isEmpty()) System.out.println("Nenhum paciente.");
                else for (Paciente p : lista) System.out.println(p);

            } else if (opcao == 3) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Especialidade: ");
                String esp = scanner.nextLine();
                System.out.print("CRM: ");
                String crm = scanner.nextLine();
                dao.cadastrarMedico(nome, esp, crm);

            } else if (opcao == 4) {
                List<Medico> lista = dao.listarMedicos();
                if (lista.isEmpty()) System.out.println("Nenhum médico.");
                else for (Medico m : lista) System.out.println(m);

            } else if (opcao == 5) {
                System.out.print("ID do paciente: ");
                int pac = scanner.nextInt();
                System.out.print("ID do médico: ");
                int med = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Data e hora (ex: 2025-06-10 14:30): ");
                String dt = scanner.nextLine();
                dao.agendarConsulta(pac, med, dt);

            } else if (opcao == 6) {
                System.out.print("ID da consulta: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                dao.cancelarConsulta(id);

            } else if (opcao == 7) {
                System.out.print("ID do médico: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                List<Consulta> lista = dao.listarPorMedico(id);
                if (lista.isEmpty()) System.out.println("Nenhuma consulta.");
                else for (Consulta c : lista) System.out.println(c);

            } else if (opcao == 8) {
                System.out.print("ID do paciente: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                List<Consulta> lista = dao.listarPorPaciente(id);
                if (lista.isEmpty()) System.out.println("Nenhuma consulta.");
                else for (Consulta c : lista) System.out.println(c);

            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        System.out.println("Encerrando sistema...");
        scanner.close();
    }
}

