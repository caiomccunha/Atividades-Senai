package EAD;

import java.util.*;

public class MaiorMenor {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            List<Integer> numeros = new ArrayList<>();
            Random random = new Random();

            for (int i = 0; i <= 10; i++) {
                numeros.add(random.nextInt(100) + 1);
            }

            System.out.print("Números gerados: " + numeros);
            System.out.println();

            int maior = Collections.max(numeros);
            int menor = Collections.min(numeros);

            System.out.println("Maior número: " + maior);
            System.out.println("Menor número: " + menor);
        }
    }

