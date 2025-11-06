import java.util.ArrayList;
import java.util.List;

public class Nodo {
    List<Integer> claves;             // Lista de claves
    List<Nodo> hijos;                 // Hijos (vacío en hojas)
    boolean esHoja;                   // Indica si el nodo es hoja
    Nodo siguiente;                   // Referencia a la siguiente hoja

    public Nodo(boolean esHoja) {
        this.esHoja = esHoja;
        this.claves = new ArrayList<>();
        this.hijos = new ArrayList<>();
        this.siguiente = null;
    }

    // Inserta una clave en orden
    public void insertarClave(int clave) {
        int i = 0;
        while (i < claves.size() && claves.get(i) < clave) i++;
        claves.add(i, clave);
    }

    // Devuelve el índice del hijo adecuado según la clave
    public int obtenerIndiceHijo(int clave) {
        int i = 0;
        while (i < claves.size() && clave >= claves.get(i)) i++;
        return i;
    }

    public String toString() {
        return claves.toString();
    }
}
