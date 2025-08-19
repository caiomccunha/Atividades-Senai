package classificações;

import java.util.Scanner;

public class atv05_class {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira a temperatura: ");
        double temp = sc.nextDouble();
        
        if (temp < 13){
            System.out.println(temp + " graus : O dia está frio");
        } else if (temp > 13 && temp <= 27) {
            System.out.println(temp + " graus : O dia está agradável");
        }else{
            System.out.println(temp + " graus : O dia está quente");
        }
        sc.close();
    }
}
