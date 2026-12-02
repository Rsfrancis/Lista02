import java.util.Random;

public class q9 {
    public static void main(String[] args) {
        Random rand = new Random();
        int[][] cartela = new int[5][5];
        boolean[] usado = new boolean[100];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                int num;
                do {
                    num = rand.nextInt(100); // 0 a 99
                } while (usado[num]);
                usado[num] = true;
                cartela[i][j] = num;
            }
        }

        System.out.println("Cartela de bingo:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.printf("%3d ", cartela[i][j]);
            }
            System.out.println();
        }
    }
}
