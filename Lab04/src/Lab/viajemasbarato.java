package Lab;

public class viajemasbarato {

    public static int[][] costoMinimo(int[][] T) {
        int n = T.length;
        int[][] C = new int[n][n];

        // Inicialización
        
        for (int i = 0; i < n; i++) {
            C[i][i] = 0;
            for (int j = i + 1; j < n; j++) {
                C[i][j] = T[i][j];
            }
        }

        // Programación dinámica
        
        for (int d = 2; d < n; d++) { // distancia entre i y j
            for (int i = 0; i < n - d; i++) {
                int j = i + d;

                for (int k = i + 1; k < j; k++) {
                    C[i][j] = Math.min(C[i][j], T[i][k] + C[k][j]);
                }
            }
        }

        return C;
    }

    // Método para imprimir la matriz
    public static void imprimirMatriz(int[][] M) {
        int n = M.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(M[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int INF = 999999; // valor grande para representar "no conexión"

        int[][] T = {
            {0, 30, 80, 100},
            {INF, 0, 20, 40},
            {INF, INF, 0, 10},
            {INF, INF, INF, 0}
        };

        int[][] C = costoMinimo(T);

        System.out.println("Matriz de costos mínimos:");
        imprimirMatriz(C);
    }
}