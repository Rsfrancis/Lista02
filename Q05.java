import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("m[" + i + "][" + j + "]: ");
                m[i][j] = sc.nextInt();
            }
        }

        System.out.print("Valor X a buscar: ");
        int x = sc.nextInt();

        boolean achou = false;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (m[i][j] == x) {
                    System.out.println("Encontrado na linha " + i + ", coluna " + j);
                    achou = true;
                }
            }
        }

        if (!achou) {
            System.out.println("não encontrado");
        }
        sc.close();
    }
}