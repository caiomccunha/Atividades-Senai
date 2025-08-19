package dowhile_java;

public class atv21 {
        public static void main(String[] args) {
            int cont = 0;
            int num = 2;

            // Laço para encontrar os 10 primeiros números perfeitos
            while (cont <= 10) {
                if (isPerfect(num)) {
                    System.out.println(num);
                    cont++;
                }
                num++;
            }
        }

        // Função para verificar se um número é perfeito
        public static boolean isPerfect(int num) {
            int sum = 1;  // Começamos com 1, pois 1 é sempre divisor de qualquer número maior que 1

            // Verificamos os divisores de num
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    sum += i;
                }
            }

            return sum == num;  // Se a soma dos divisores for igual ao número, ele é perfeito
        }
    }


