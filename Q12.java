import java.util.Scanner;

public class q12 {
    public static void ler(Scanner sc, double[][] m, String nome) {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(nome + "[" + i + "][" + j + "]: ");
                m[i][j] = sc.nextDouble();
            }
        }
    }

    public static void imprimir(String titulo, double[][] m) {
        System.out.println(titulo);
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] a = new double[2][2];
        double[][] b = new double[2][2];

        ler(sc, a, "A");
        ler(sc, b, "B");

        int opcao;
        do {
            System.out.println("\nMenu:");
            System.out.println("a) Somar as duas matrizes (1)");
            System.out.println("b) Subtrair a primeira matriz da segunda (2)");
            System.out.println("c) Adicionar uma constante às duas matrizes (3)");
            System.out.println("d) Imprimir as matrizes (4)");
            System.out.println("0) Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                double[][] c = new double[2][2];
                for (int i = 0; i < 2; i++)
                    for (int j = 0; j < 2; j++)
                        c[i][j] = a[i][j] + b[i][j];
                imprimir("Soma:", c);
            } else if (opcao == 2) {
                double[][] c = new double[2][2];
                for (int i = 0; i < 2; i++)
                    for (int j = 0; j < 2; j++)
                        c[i][j] = b[i][j] - a[i][j];
                imprimir("Subtração (B - A):", c);
            } else if (opcao == 3) {
                System.out.print("Valor da constante: ");
                double k = sc.nextDouble();
                for (int i = 0; i < 2; i++) {
                    for (int j = 0; j < 2; j++) {
                        a[i][j] += k;
                        b[i][j] += k;
                    }
                }
                System.out.println("Constante adicionada às duas matrizes.");
            } else if (opcao == 4) {
                imprimir("Matriz A:", a);
                imprimir("Matriz B:", b);
            }
        } while (opcao != 0);

        sc.close();
    }
}
