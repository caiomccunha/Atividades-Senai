package operações;

import java.util.Scanner;

public class atv05_op {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();

        if (QuadradoPerfeito(numero)) {
            System.out.println("O número " + numero + " é um quadrado perfeito.");
        } else {
            System.out.println("O número " + numero + " não é um quadrado perfeito.");
        }

        scanner.close();
    }

    public static boolean QuadradoPerfeito(int numero) {
        int raizQuadrada = (int) Math.sqrt(numero);
        return (raizQuadrada * raizQuadrada == numero);
    }
}
