import java.util.Scanner;

public class q11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] alunos = new int[5][4];

        for (int i = 0; i < 5; i++) {
            System.out.println("Aluno " + (i + 1));
            System.out.print("Matrícula: ");
            alunos[i][0] = sc.nextInt();
            System.out.print("Média das provas: ");
            alunos[i][1] = sc.nextInt();
            System.out.print("Média dos trabalhos: ");
            alunos[i][2] = sc.nextInt();
            alunos[i][3] = alunos[i][1] + alunos[i][2]; // nota final
        }

        int maiorNota = alunos[0][3];
        int matriculaMaior = alunos[0][0];
        int somaFinal = 0;

        for (int i = 0; i < 5; i++) {
            somaFinal += alunos[i][3];
            if (alunos[i][3] > maiorNota) {
                maiorNota = alunos[i][3];
                matriculaMaior = alunos[i][0];
            }
        }

        System.out.println("Matrícula do aluno com maior nota final: " + matriculaMaior);
        System.out.println("Média aritmética das notas finais: " + ((double) somaFinal / 5));
        sc.close();
    }
}