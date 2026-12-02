public class q3 {
    public static void main(String[] args) {
        int[][] m = new int[4][4];

        // linha e coluna contadas a partir de 1
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                m[i][j] = (i + 1) * (j + 1);
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }
    }
}