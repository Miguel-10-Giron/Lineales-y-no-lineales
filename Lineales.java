import java.util.*;

public class Lineales {
    public static void main(String[] args) {
        System.out.println("=== Estructuras Lineales ===");

        int[] arreglo = {1, 2, 3, 4};
        System.out.println("Array: " + Arrays.toString(arreglo));

        List<String> lista = new ArrayList<>();
        lista.add("A");
        lista.add("B");
        lista.add("C");
        System.out.println("ArrayList: " + lista);

        Queue<String> cola = new LinkedList<>();
        cola.add("Uno");
        cola.add("Dos");
        cola.add("Tres");
        System.out.println("Queue: " + cola);

        Stack<Integer> pila = new Stack<>();
        pila.push(100);
        pila.push(200);
        pila.push(300);
        System.out.println("Stack: " + pila);
    }
}// Compare this snippet from Datos-no-lineales.java:
// public class Datos-no-lineales {git --version
// Código subido por José para ejemplo de estructuras lineales
// Modificación final para subir correctamente