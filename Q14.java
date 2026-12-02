import java.util.Scanner;

public class q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] nomes = new String[n];
        String[][] presenca = new String[n][30];

        for (int i = 0; i < n; i++) {
            nomes[i] = sc.next();
            for (int d = 0; d < 30; d++) {
                presenca[i][d] = sc.next();
            }
        }

        for (int i = 0; i < n; i++) {
            int faltas = 0;
            for (int d = 0; d < 30; d++) {
                if (presenca[i][d].equals("F")) faltas++;
            }

            if (faltas > 10) {
                System.out.print(nomes[i] + " - dias:");
                for (int d = 0; d < 30; d++) {
                    if (presenca[i][d].equals("F")) {
                        System.out.print(" " + (d + 1));
                    }
                }
                System.out.println();
            }
        }
        sc.close();
    }
}