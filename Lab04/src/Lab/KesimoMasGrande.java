package Lab;

import java.util.Random;

public class KesimoMasGrande {

    public static int kesimoMasGrande(int[] arr, int k) {
        return quickSelect(arr, 0, arr.length - 1, arr.length - k);
    }

    private static int quickSelect(int[] arr, int left, int right, int targetIndex) {
        if (left == right) {
            return arr[left];
        }

        int pivotIndex = partition(arr, left, right);

        if (pivotIndex == targetIndex) {
            return arr[pivotIndex];
        } else if (targetIndex < pivotIndex) {
            return quickSelect(arr, left, pivotIndex - 1, targetIndex);
        } else {
            return quickSelect(arr, pivotIndex + 1, right, targetIndex);
        }
    }

    private static int partition(int[] arr, int left, int right) {
        Random rand = new Random();
        int randomIndex = left + rand.nextInt(right - left + 1);
        swap(arr, randomIndex, right);

        int pivot = arr[right];
        int i = left - 1;

        for (int j = left; j < right; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, right);
        return i + 1;
    }

    private static void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public static void main(String[] args) {
        int[][] arreglos = {
                { 4, 2, 7, 10, 4, 17 },
                { 4, 2, 7, 10, 4, 1, 6 },
                { 4, 2, 7, 1, 4, 6 },
                { 9, 2, 7, 1, 7 }
        };
        int[] ks = { 3, 5, 1, 4 };
        int[] esperados = { 7, 4, 7, 2 };

        System.out.printf("%-25s %-5s %-10s %-10s%n", "Entrada", "k", "Salida", "Esperado");
        System.out.println("-".repeat(55));

        for (int i = 0; i < arreglos.length; i++) {
            int[] copia = arreglos[i].clone();
            int resultado = kesimoMasGrande(copia, ks[i]);
            System.out.printf("%-25s %-5d %-10d %-10d%n",
                    java.util.Arrays.toString(arreglos[i]),
                    ks[i], resultado, esperados[i]);
        }
    }
}