//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int[][] matrixA = {
                {5, 0,3,1,-2}
        };

        int[][] matrixB = {
                {5},
                {3},
                {-1},
                {2},
                {1}
        };

        int n = matrixA.length;    //строка матрицы А
        int m = matrixA[0].length; //столбец матрицы А
        int k = matrixB[0].length; //столбец матрицы В
        int[][] result = new int[n][k];

        for (int i = 0; i < n; i++) {            // строки A
            for (int j = 0; j < k; j++) {        // столбцы B
                for (int t = 0; t < m; t++) {    // пробегаем по строке A и столбцу B
                    result[i][j] += matrixA[i][t] * matrixB[t][j];
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < k; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}