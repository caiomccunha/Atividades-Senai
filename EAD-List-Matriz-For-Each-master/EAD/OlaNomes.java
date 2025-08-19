package EAD;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class OlaNomes {
    public static void main(String[] args) {
        List <String> names = generateRandomNames(5);

        for (String name : names){
            System.out.println("Olá " + name + " !");
        }

        }
        private static List <String> generateRandomNames (int cont){
            List <String> randomNames = new ArrayList<>();
            Random nomes = new Random();
            String [] nomesPossiveis = {"João" , "Maria" , "Pedro", "Ana" , "Lucas", "Carla" , "Rafael", "Caio", "Maria Eduarda"};

            for (int i = 0; i < cont; i++){
                String randomName = nomesPossiveis[nomes.nextInt(nomesPossiveis.length)];
                randomNames.add(randomName);
            }
            return randomNames;
        }
    }

