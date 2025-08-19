package for_java;

public class atv06 {
    public static void main(String[] args) {
        int par = 0;
        for (int cont =  0; cont <= 100; cont++){
            if (cont % 2 == 0){
                par += cont;
            }
        }
        System.out.printf("O valor da soma dos números pares entre 1 e 100 é: %d" , par);
    }
}
