package for_comando;

public class atv15 {
    public static void main(String[] args) {
        for (int cont = 0; cont <= 100; cont++) {
            if (cont % 3 == 0) {
                System.out.println("Fizz");
            } else if (cont % 5 == 0) {
                System.out.println("Buzz");
            } else if (cont % 3 == 0 && cont % 5 == 0) {
                System.out.println("FizzBuzz");
            } else {
                System.out.println(cont);
            }
        }
    }
}
