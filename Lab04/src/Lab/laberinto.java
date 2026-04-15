package Lab;

public class laberinto {

    static int N, M;
    public static boolean resolverLaberinto(int[][] lab, int[][] sol, int x, int y) {

        // Caso base: llegar al destino
        if (x == N - 1 && y == M - 1 && lab[x][y] == 0) {
            sol[x][y] = 1;
            return true;
        }

        if (esValido(lab, x, y)) {

            // Evitar ciclos (ya que esta visitado)
            if (sol[x][y] == 1) return false;

            // Marcar camino
            sol[x][y] = 1;

            // Movimientos: derecha, abajo, izquierda, arriba
            if (resolverLaberinto(lab, sol, x, y + 1)) return true;
            if (resolverLaberinto(lab, sol, x + 1, y)) return true;
            if (resolverLaberinto(lab, sol, x, y - 1)) return true;
            if (resolverLaberinto(lab, sol, x - 1, y)) return true;

            
            sol[x][y] = 0;
            return false;
        }

        return false;
    }

    public static boolean esValido(int[][] lab, int x, int y) {
        return (x >= 0 && x < N && y >= 0 && y < M && lab[x][y] == 0);
    }

    public static void imprimirSolucion(int[][] sol) {
        for (int i = 0; i < sol.length; i++) {
            for (int j = 0; j < sol[0].length; j++) {
                System.out.print(sol[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] laberinto = {
            {0, 0, 1},
            {1, 0, 1},
            {1, 0, 0}
        };

        N = laberinto.length;
        M = laberinto[0].length;

        int[][] solucion = new int[N][M];

        if (resolverLaberinto(laberinto, solucion, 0, 0)) {
            System.out.println("Existe un camino:");
            imprimirSolucion(solucion);
        } else {
            System.out.println("No hay camino");
        }
    }
}