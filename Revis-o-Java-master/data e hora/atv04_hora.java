package horarios;

import java.util.Scanner;

public class atv04_hora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira uma hora: ");
        double hour = sc.nextDouble();

        if (hour < 12){
            System.out.println("Bom Dia");
        }else if (hour >= 12 && hour < 18) {
            System.out.println("Boa Tarde");
        } else if (hour >= 18 && hour <= 24) {
            System.out.println("Boa Noite");
        }else {
            System.out.println("Horário Inváido");
        }
        sc.close();
    }}

