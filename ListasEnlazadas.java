public class ListasEnlazadas {
    public static void main(String[] args) {
        Lista lista = new Lista();
        lista.agregar(10);
        lista.agregar(20);
        lista.agregar(30);

        System.out.print("Lista enlazada: ");
        lista.mostrar();
    }
}

class Nodo {
    int valor;
    Nodo siguiente;

    Nodo(int valor) {
        this.valor = valor;
        this.siguiente = null;
    }
}

class Lista {
    Nodo cabeza;

    void agregar(int valor) {
        Nodo nuevo = new Nodo(valor);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    void mostrar() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.valor + " ");
            actual = actual.siguiente;
        }
    }
}//     }
// }//