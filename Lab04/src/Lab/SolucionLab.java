package Lab;

import java.util.Scanner;

public class SolucionLab {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt();

            int[] arreglo = new int[n];
            for (int i = 0; i < n; i++) {
                arreglo[i] = sc.nextInt();
            }

            int objetivo = sc.nextInt();

            if (resolver(0, 0, arreglo, objetivo)) {
                System.out.println("true");
            } else {
                System.out.println("false");
            }

        } catch (Exception e) {
        } finally {
            sc.close();
        }
    }

    public static boolean resolver(int idx, int sumaActual, int[] arr, int objetivo) {
        if (sumaActual == objetivo) {
            for (int i = idx; i < arr.length; i++) {
                if (arr[i] % 3 == 0) return false; 
            }
            return true;
        }

        if (idx >= arr.length || sumaActual > objetivo) {
            return false;
        }

        int numActual = arr[idx];

        if (numActual % 3 == 0) {
            return resolver(idx + 1, sumaActual + numActual, arr, objetivo);
        }

        boolean bloqueadoPorSiguientePar = false;
        if (numActual % 2 == 0 && (idx + 1 < arr.length) && (arr[idx + 1] % 2 == 0)) {
            bloqueadoPorSiguientePar = true;
        }

        if (resolver(idx + 1, sumaActual, arr, objetivo)) {
            return true;
        }

        if (!bloqueadoPorSiguientePar) {
            if (resolver(idx + 1, sumaActual + numActual, arr, objetivo)) {
                return true;
            }
        }

        return false;
    }
}