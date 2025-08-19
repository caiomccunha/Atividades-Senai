package Program;

import Application.Products;

import java.util.Locale;
import java.util.Scanner;

public class programProducts {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Products produtos;

        produtos = new Products();
        produtos.setStock();

        int escolha = 0;

        System.out.print("Nome do Produto: ");
        String name = sc.nextLine();
        produtos.setNameProduct(name);
        System.out.print("Preço do Produto: ");
        double preco = sc.nextDouble();
        produtos.setPrice(preco);
        System.out.println();
        do {
            System.out.println("\nEscolha uma operação: ");
            System.out.println("1 - Verificar estoque");
            System.out.println("2 - Adicionar itens ao estoque");
            System.out.println("3 - Remover itens do estoque");
            escolha = sc.nextInt();

            switch (escolha) {
                case 1:
                    System.out.printf("Nome do Produto: %s\n", produtos.getNameProduct());
                    System.out.printf("Preço: %.2f%n", produtos.getPrice());
                    System.out.printf("Quantidade em estoque: %d", produtos.getStock());
                    break;
                case 2:
                    System.out.print("Quantos produtos serão adicionados? : ");
                    int addProd = sc.nextInt();
                    produtos.setAddStock(addProd);
                    System.out.printf("Nome do Produto: %s", produtos.getNameProduct());
                    System.out.printf("Preço: %.2f%n", produtos.getPrice());
                    System.out.printf("Quantidade em estoque: %d", produtos.getAddStock());
                    break;
                case 3:
                    System.out.println("Quantos produtos serão removidos?: ");
                    int removeProd = sc.nextInt();
                    produtos.setRemoveStock(removeProd);
                    System.out.printf("Nome do Produto: %s", produtos.getNameProduct());
                    System.out.printf("Preço: %.2f%n", produtos.getPrice());
                    System.out.printf("Quantidade em estoque: %d", produtos.getRemoveStock());
                    break;
                default:
                    System.out.println("Escolha uma operação válida!");
                    break;
            }
        } while (escolha >= 1 && escolha <= 3);
        sc.close();

    }
}
