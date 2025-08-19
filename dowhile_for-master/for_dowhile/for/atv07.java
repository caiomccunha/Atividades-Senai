package for_java;

public class atv07 {
    public static void main(String[] args) {
        int ímpar = 0;
        for (int cont =  0; cont <= 100; cont++){
            if (cont % 2 != 0){
                ímpar += cont;
            }
        }
        System.out.printf("O valor da soma dos números ímpares entre 1 e 100 é: %d" , ímpar);
    }
}
