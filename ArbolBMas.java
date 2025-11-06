import java.util.ArrayList;

public class ArbolBMas {
    private Nodo raiz;
    private int orden; // Número máximo de hijos por nodo

    public ArbolBMas(int orden) {
        this.orden = orden;
        this.raiz = new Nodo(true); // Raíz comienza como hoja
    }


    // INSERTAR

    public void insertar(int clave) {
        Nodo r = raiz;
        if (r.claves.size() == orden - 1) { // Nodo lleno, dividir
            Nodo nuevo = new Nodo(false);
            nuevo.hijos.add(r);
            dividir(nuevo, 0, r);
            raiz = nuevo;
        }
        insertarNoLleno(raiz, clave);
    }

    private void insertarNoLleno(Nodo nodo, int clave) {
        if (nodo.esHoja) {
            nodo.insertarClave(clave);
        } else {
            int i = nodo.obtenerIndiceHijo(clave);
            Nodo hijo = nodo.hijos.get(i);
            if (hijo.claves.size() == orden - 1) {
                dividir(nodo, i, hijo);
                if (clave > nodo.claves.get(i))
                    i++;
            }
            insertarNoLleno(nodo.hijos.get(i), clave);
        }
    }

    // Divide un nodo lleno
    private void dividir(Nodo padre, int indice, Nodo hijo) {
        int mitad = (orden - 1) / 2;
        Nodo nuevo = new Nodo(hijo.esHoja);

        // Copiar segunda mitad de claves al nuevo nodo
        for (int j = mitad + 1; j < hijo.claves.size(); j++) {
            nuevo.claves.add(hijo.claves.get(j));
        }

        if (!hijo.esHoja) {
            for (int j = mitad + 1; j < hijo.hijos.size(); j++) {
                nuevo.hijos.add(hijo.hijos.get(j));
            }
        }

        int clavePromocion = hijo.claves.get(mitad);

        // Reducir hijo
        hijo.claves = new ArrayList<>(hijo.claves.subList(0, mitad + (hijo.esHoja ? 1 : 0)));
        if (!hijo.esHoja)
            hijo.hijos = new ArrayList<>(hijo.hijos.subList(0, mitad + 1));

        // Conectar nodos hoja
        if (hijo.esHoja) {
            nuevo.siguiente = hijo.siguiente;
            hijo.siguiente = nuevo;
        }

        padre.claves.add(indice, clavePromocion);
        padre.hijos.add(indice + 1, nuevo);
    }


    // BUSCAR

    public boolean buscar(int clave) {
        return buscar(raiz, clave);
    }

    private boolean buscar(Nodo nodo, int clave) {
        int i = 0;
        while (i < nodo.claves.size() && clave > nodo.claves.get(i)) i++;

        if (nodo.esHoja) {
            return (i < nodo.claves.size() && nodo.claves.get(i) == clave);
        } else {
            return buscar(nodo.hijos.get(i), clave);
        }
    }


    // ELIMINAR (versión simplificada)

    public void eliminar(int clave) {
        eliminarRecursivo(raiz, clave);
        if (!raiz.esHoja && raiz.claves.size() == 0)
            raiz = raiz.hijos.get(0);
    }

    private void eliminarRecursivo(Nodo nodo, int clave) {
        int i = 0;
        while (i < nodo.claves.size() && clave > nodo.claves.get(i)) i++;

        if (nodo.esHoja) {
            if (i < nodo.claves.size() && nodo.claves.get(i) == clave)
                nodo.claves.remove(i);
        } else {
            eliminarRecursivo(nodo.hijos.get(i), clave);
        }
    }


    // RECORRER (desde una clave y mostrar n elementos)

    public void recorrer(int claveInicial, int n) {
        Nodo hoja = encontrarHoja(raiz, claveInicial);
        int count = 0;

        while (hoja != null && count < n) {
            for (int c : hoja.claves) {
                if (c >= claveInicial && count < n) {
                    System.out.print(c + " ");
                    count++;
                }
            }
            hoja = hoja.siguiente;
        }
        System.out.println();
    }

    private Nodo encontrarHoja(Nodo nodo, int clave) {
        if (nodo.esHoja) return nodo;
        int i = nodo.obtenerIndiceHijo(clave);
        return encontrarHoja(nodo.hijos.get(i), clave);
    }

    
    // IMPRIMIR ÁRBOL (DEBUG)

    public void imprimir() {
        imprimir(raiz, 0);
    }

    private void imprimir(Nodo nodo, int nivel) {
        System.out.println("Nivel " + nivel + " -> " + nodo.claves);
        if (!nodo.esHoja) {
            for (Nodo hijo : nodo.hijos)
                imprimir(hijo, nivel + 1);
        }
    }
}
