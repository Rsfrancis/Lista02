import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[6];

        for (int i = 0; i < v.length; i++) {
            System.out.print("Digite o valor " + (i + 1) + ": ");
            v[i] = sc.nextInt();
        }

        System.out.println("Valores lidos:");
        for (int i = 0; i < v.length; i++) {
            System.out.println(v[i]);
        }
        sc.close();
    }
}