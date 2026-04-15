package Lab;

public class triagulorecursion {

    public static void main(String[] args) {
        sierpinski(3, "▲");
    }

    public static void sierpinski(int nivel, String figura) {

        // Caso base
        if (nivel == 0) {
            System.out.println(figura);
            return;
        }

        // 🔁 Llamadas recursivas (3 triángulos)
        sierpinski(nivel - 1, figura + "▲"); // superior
        sierpinski(nivel - 1, figura + "▲"); // izquierdo
        sierpinski(nivel - 1, figura + "▲"); // derecho
    }
}