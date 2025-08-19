package EAD;



import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VerificarNumeroLista {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> num = new ArrayList<>();

        System.out.println("Digite 5 números: ");
        for (int i = 0; i < 5; i++){
            System.out.print("Número " + (i + 1) + ": ");
            int numeros = sc.nextInt();
            num.add(numeros);
        }

        System.out.println("Digite um número: ");
        int numVerificar = sc.nextInt();

        if (num.contains(numVerificar)){
            System.out.println("O número " + numVerificar + " está na lista");
        }else{
            System.out.println("O número " + numVerificar + " não está na lista");
        }
        sc.close();

    }
}
