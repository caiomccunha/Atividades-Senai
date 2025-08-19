package for_comando;

public class atv26 {
    public static void main(String[] args) {
        int base = 5;

        // Parte superior do losango
        for (int i = 1; i <= base; i++) {
            for (int j = base; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }

        // Parte inferior do losango
        for (int i = base - 1; i >= 1; i--) {
            for (int j = base; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
