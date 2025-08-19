package financas;

import java.util.Scanner;

public class atv04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o salário mensal: ");
        double salariomensal = sc.nextDouble();
        System.out.println("Informe valor do produto: ");
        double valorProd = sc.nextDouble();
        System.out.println("Informe o número de parcelas: ");
        int numParc = sc.nextInt();

        double valorParcela = (valorProd / numParc);
        double limite =  salariomensal * 0.10;

        if (valorParcela <= limite){
            System.out.println("A compra pode ser feita em " + numParc + " parcelas");
        }else {
            System.out.println("A compra não pode ser feita pois as parcelas excedem 10% do salário ");
        }
        sc.close();
    }
}
