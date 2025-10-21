// ...existing code...
class Nodo {
    int valor;
    Nodo izquierda, derecha;

    public Nodo(int valor) {
        this.valor = valor;
        izquierda = derecha = null;
    }
}


public class nodos {
    Nodo raiz;

    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo nodo, int valor) {
        if (nodo == null) return new Nodo(valor);
        if (valor < nodo.valor) nodo.izquierda = insertarRecursivo(nodo.izquierda, valor);
        else if (valor > nodo.valor) nodo.derecha = insertarRecursivo(nodo.derecha, valor);
        // Si es igual, no se inserta (evitamos duplicados)
        return nodo;
    }

    public void preOrden() {
        preOrdenRecursivo(raiz);
        System.out.println();
    }

    private void preOrdenRecursivo(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.valor + " ");
            preOrdenRecursivo(nodo.izquierda);
            preOrdenRecursivo(nodo.derecha);
        }
    }

    public int contarHojas() {
        return contarHojasRecursivo(raiz);
    }

    private int contarHojasRecursivo(Nodo nodo) {
        if (nodo == null) return 0;
        if (nodo.izquierda == null && nodo.derecha == null) return 1;
        return contarHojasRecursivo(nodo.izquierda) + contarHojasRecursivo(nodo.derecha);
    }

    public void eliminar(int valor) {
        raiz = eliminarRecursivo(raiz, valor);
    }

    private Nodo eliminarRecursivo(Nodo nodo, int valor) {
        if (nodo == null) return null;

        if (valor < nodo.valor) {
            nodo.izquierda = eliminarRecursivo(nodo.izquierda, valor);
        } else if (valor > nodo.valor) {
            nodo.derecha = eliminarRecursivo(nodo.derecha, valor);
        } else {
            // Nodo encontrado
            if (nodo.izquierda == null) return nodo.derecha;
            if (nodo.derecha == null) return nodo.izquierda;

            // Nodo con dos hijos: obtener sucesor inorden
            Nodo sucesor = encontrarMinimo(nodo.derecha);
            nodo.valor = sucesor.valor;
            nodo.derecha = eliminarRecursivo(nodo.derecha, sucesor.valor);
        }
        return nodo;
    }

    private Nodo encontrarMinimo(Nodo nodo) {
        while (nodo.izquierda != null) nodo = nodo.izquierda;
        return nodo;
    }


    // Reemplazado Main anidada por main estático dentro de la clase nodos
    public static void main(String[] args) {
        nodos arbol = new nodos();

        int[] valores = {42, 22, 62, 12, 52, 72, 42, 22, 62};
        for (int v : valores) arbol.insertar(v);

        System.out.print("Preorden inicial: ");
        arbol.preOrden();

        System.out.println("Cantidad de hojas: " + arbol.contarHojas());

        arbol.insertar(28);
        System.out.print("Preorden con 28: ");
        arbol.preOrden();

        arbol.eliminar(22);
        System.out.print("Preorden final (sin 22): ");
        arbol.preOrden();
    }
}
