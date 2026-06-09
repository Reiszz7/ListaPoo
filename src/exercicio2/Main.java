package exercicio2;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        EstoqueDAO dao = new EstoqueDAO();
        dao.criarTabelas();

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== CONTROLE DE ESTOQUE =====");
            System.out.println("1 - Cadastrar categoria");
            System.out.println("2 - Listar categorias");
            System.out.println("3 - Cadastrar produto");
            System.out.println("4 - Listar produtos por categoria");
            System.out.println("5 - Atualizar quantidade em estoque");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Nome da categoria: ");
                String nome = scanner.nextLine();
                dao.cadastrarCategoria(nome);

            } else if (opcao == 2) {
                List<Categoria> categorias = dao.listarCategorias();
                if (categorias.isEmpty()) {
                    System.out.println("Nenhuma categoria cadastrada.");
                } else {
                    for (Categoria c : categorias) System.out.println(c);
                }

            } else if (opcao == 3) {
                System.out.print("Nome do produto: ");
                String nome = scanner.nextLine();
                System.out.print("Preço: ");
                double preco = scanner.nextDouble();
                System.out.print("Quantidade: ");
                int qtd = scanner.nextInt();
                System.out.print("ID da categoria: ");
                int catId = scanner.nextInt();
                scanner.nextLine();
                dao.cadastrarProduto(nome, preco, qtd, catId);

            } else if (opcao == 4) {
                System.out.print("ID da categoria: ");
                int catId = scanner.nextInt();
                scanner.nextLine();
                List<Produto> produtos = dao.listarPorCategoria(catId);
                if (produtos.isEmpty()) {
                    System.out.println("Nenhum produto nesta categoria.");
                } else {
                    for (Produto p : produtos) System.out.println(p);
                }

            } else if (opcao == 5) {
                System.out.print("ID do produto: ");
                int id = scanner.nextInt();
                System.out.print("Nova quantidade: ");
                int qtd = scanner.nextInt();
                scanner.nextLine();
                dao.atualizarQuantidade(id, qtd);

            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        System.out.println("Encerrando sistema...");
        scanner.close();
    }
}

