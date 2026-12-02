import java.util.Scanner;

public class q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("m[" + i + "][" + j + "]: ");
                m[i][j] = sc.nextInt();
            }
        }

        int acima = 0, abaixo = 0, principal = 0, secundaria = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i < j) acima += m[i][j];
                if (i > j) abaixo += m[i][j];
                if (i == j) principal += m[i][j];
                if (i + j == 2) secundaria += m[i][j];
            }
        }

        System.out.println("Soma acima da diagonal principal: " + acima);
        System.out.println("Soma abaixo da diagonal principal: " + abaixo);
        System.out.println("Soma da diagonal principal: " + principal);
        System.out.println("Soma da diagonal secundária: " + secundaria);
        sc.close();
    }
}