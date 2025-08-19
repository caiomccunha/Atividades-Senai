package dowhile_java;

import java.util.Random;

public class atv19 {
    public static void main(String[] args) {
        Random senha = new Random();
        String password = "";
        int comprimento = 6;

        do{
            char caractere = (char) (senha.nextInt(26) + 'a');
            password += caractere;
        }while (password.length() < comprimento);
        System.out.println("Senha aleatória: " + password);
    }
}
