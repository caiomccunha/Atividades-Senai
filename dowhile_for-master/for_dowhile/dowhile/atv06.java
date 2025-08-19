package dowhile_java;

public class atv06 {
    public static void main(String[] args) {
        int soma = 0;
        int cont = 0;
        do {
            soma += cont;
            cont ++;
        }while (cont <= 50);

        System.out.printf("A soma dos números entre 1 e 50 é: %d%n", soma);
    }
}
