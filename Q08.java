import java.util.Random;

public class q8 {
    public static void imprimir(int[][] m) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Random rand = new Random();
        int[][] m = new int[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                m[i][j] = rand.nextInt(20) + 1; // [1, 20]
            }
        }

        System.out.println("Matriz original:");
        imprimir(m);

        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) {
                m[i][j] = 0;
            }
        }

        System.out.println("Matriz triangular inferior:");
        imprimir(m);
    }
}
