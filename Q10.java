import java.util.Scanner;

public class q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        int[] soma = new int[3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("m[" + i + "][" + j + "]: ");
                m[i][j] = sc.nextInt();
            }
        }

        for (int j = 0; j < 3; j++) {
            for (int i = 0; i < 3; i++) {
                soma[j] += m[i][j];
            }
        }

        System.out.println("Vetor com a soma das colunas:");
        for (int j = 0; j < 3; j++) {
            System.out.print(soma[j] + " ");
        }
        System.out.println();
        sc.close();
    }
}