package dowhile_java;

import org.example.Main;

public class atv22 {
    public static void main(String[] args) {
        int cont = 0;
        int num = 2;

        do{
            if(primo (num)){
                System.out.println(num);
                cont++;
            }
            num++;
        }while (cont < 10);
    }
    public static boolean primo (int num){
        if (num <= 1){
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++){
            if (num % i == 0){
                return false;
            }
        }
        return true;
    }
}
