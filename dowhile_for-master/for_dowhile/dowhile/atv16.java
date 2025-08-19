package dowhile_java;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class atv16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira um valor: ");
        int num = sc.nextInt();
        int cont = 1;
        int multi;

        do{
           multi = num * cont;
            System.out.println(multi);
            cont++;
        }while (cont <= 10);
        sc.close();
    }
}
