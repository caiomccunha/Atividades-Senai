package EAD;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TrocaNumNegativopor0 {
        public static void main(String[] args) {
            Random random = new Random();
            List<Integer> numbers = new ArrayList<>();

            // Gerar 10 números aleatórios, incluindo números negativos
            for (int i = 0; i < 10; i++) {
                numbers.add(random.nextInt(201) - 100); // Números aleatórios de -100 a 100
            }

            List<Integer> updatedNumbers = new ArrayList<>();
            for (int number : numbers) {
                if (number < 0) {
                    updatedNumbers.add(0);
                } else {
                    updatedNumbers.add(number);
                }
            }

            System.out.println("Lista original: " + numbers);
            System.out.println("Lista atualizada: " + updatedNumbers);
        }
    }

