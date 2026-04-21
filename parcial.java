// clase Nodo
class Nodo {
    int valor;
    Nodo izquierda, derecha;

    Nodo(int valor) {
        this.valor = valor;
}
}

public class parcial {

    Nodo raiz;

// Insertar valores
    Nodo insertar(Nodo nodo, int valor) {
    if (nodo == null) return new Nodo(valor);

        if (valor < nodo.valor)
            nodo.izquierda = insertar(nodo.izquierda, valor);
     else if (valor > nodo.valor)
            nodo.derecha = insertar(nodo.derecha, valor);

     return nodo;
    }
// Recorrido in-orden y muestrar la secuencia de los nodos
    void inOrden(Nodo nodo) {
        if (nodo != null) {
            inOrden(nodo.izquierda);
            System.out.print(nodo.valor + " ");
            inOrden(nodo.derecha);
    }
    }

    // Contar los nodos finales 
    int contarFinales(Nodo nodo) {
        if (nodo == null) return 0;

        if (nodo.izquierda == null && nodo.derecha == null)
            return 1;

        return contarFinales(nodo.izquierda) + contarFinales(nodo.derecha);
}

 // Eliminar los nodos 
    Nodo eliminar(Nodo nodo, int valor) {
    if (nodo == null) return null;

    if (valor < nodo.valor)
            nodo.izquierda = eliminar(nodo.izquierda, valor);
    else if (valor > nodo.valor)
            nodo.derecha = eliminar(nodo.derecha, valor);
    else {
        if (nodo.izquierda == null) return nodo.derecha;
        if (nodo.derecha == null) return nodo.izquierda;

    Nodo temp = nodo.derecha;
            while (temp.izquierda != null)
                temp = temp.izquierda;

            nodo.valor = temp.valor;
            nodo.derecha = eliminar(nodo.derecha, temp.valor);
        }

        return nodo; //retorno del nodo
    }

    public static void main(String[] args) {
        parcial a = new parcial();

        int[] datos = {55, 25, 75, 15, 35, 65, 85};

    // Insertar... 
        for (int x : datos)
            a.raiz = a.insertar(a.raiz, x);

        System.out.print("Inicial: ");
        a.inOrden(a.raiz);

// Contar los finales o hojas
        System.out.println("\nFinales: " + a.contarFinales(a.raiz));

        // Insertar el numero 30 
        a.raiz = a.insertar(a.raiz, 30);
        System.out.print("Con 30: ");
        a.inOrden(a.raiz);

// liminar el numero 65 del nodo
        a.raiz = a.eliminar(a.raiz, 65);
        System.out.print("\nFinal: ");
        a.inOrden(a.raiz);
    }
}
