package Lab;

import java.util.PriorityQueue;
import java.util.Comparator;

class Limits {
    int[] a;
    int prim;
    int ult;

    public Limits() {
    }

    public Limits(int[] a, int prim, int ult) {
        this.a = a;
        this.prim = prim;
        this.ult = ult;
    }

    public int longitud() {
        return ult - prim + 1;
    }
}

class SetVectors {

    private PriorityQueue<Limits> heap;

    public SetVectors() {
        heap = new PriorityQueue<>(
                Comparator.comparingInt(l -> -l.longitud()));
    }

    public void Insertar(Limits l) {
        if (l != null && l.prim <= l.ult) {
            heap.offer(l);
        }
    }

    public Limits Mayor() {
        return heap.poll();
    }

    public int Long_Mayor() {
        if (heap.isEmpty())
            return 0;
        return heap.peek().longitud();
    }

    public boolean Esvacio() {
        return heap.isEmpty();
    }

    public void Destruir() {
        heap.clear();
    }
}

public class Moda3 {

    public static int[] Pivote2(int[] a, int mediana, int prim, int ult) {
        int izq = prim;
        int der = ult;
        int i = prim;

        while (i <= der) {
            if (a[i] < mediana) {
                swap(a, i, izq);
                izq++;
                i++;
            } else if (a[i] > mediana) {
                swap(a, i, der);
                der--;
            } else {
                i++;
            }
        }
        return new int[] { izq, der + 1 };
    }

    private static void swap(int[] a, int i, int j) {
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }

    public static int moda3(int[] a, int prim, int ult) {
        SetVectors homogeneo = new SetVectors();
        SetVectors heterogeneo = new SetVectors();

        Limits p = new Limits(a, prim, ult);
        heterogeneo.Insertar(p);

        while (heterogeneo.Long_Mayor() > homogeneo.Long_Mayor()) {

            p = heterogeneo.Mayor();

            int mediana = p.a[(p.prim + p.ult) / 2];

            int[] bounds = Pivote2(p.a, mediana, p.prim, p.ult);
            int izq = bounds[0];
            int der = bounds[1];

            Limits p1 = new Limits(p.a, p.prim, izq - 1);
            Limits p2 = new Limits(p.a, izq, der - 1);
            Limits p3 = new Limits(p.a, der, p.ult);

            if (p1.prim < p1.ult)
                heterogeneo.Insertar(p1);
            if (p3.prim < p3.ult)
                heterogeneo.Insertar(p3);
            if (p2.prim < p2.ult)
                homogeneo.Insertar(p2);
        }

        if (homogeneo.Esvacio()) {
            return a[prim];
        }

        p = homogeneo.Mayor();
        homogeneo.Destruir();
        heterogeneo.Destruir();
        return p.a[p.prim];
    }

    public static void main(String[] args) {
        int[] arr = { 3, 1, 4, 4, 5, 2, 4, 1, 1, 1, 2, 4 };

        System.out.print("Arreglo: ");
        for (int x : arr)
            System.out.print(x + " ");
        System.out.println();

        int moda = moda3(arr, 0, arr.length - 1);
        System.out.println("Moda: " + moda);
    }
}