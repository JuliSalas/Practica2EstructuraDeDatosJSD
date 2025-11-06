import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("=========================================");
        System.out.println("      SIMULADOR DE ÁRBOL B+ EN JAVA      ");
        System.out.println("=========================================\n");

        System.out.print("Ingrese el orden del Árbol B+ (por ejemplo 4): ");
        int orden = Integer.parseInt(br.readLine());
        ArbolBMas arbol = new ArbolBMas(orden);

        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            String opcion = br.readLine();

            switch (opcion) {
                case "1":
                    System.out.print("Ingrese la clave a insertar: ");
                    int claveInsertar = Integer.parseInt(br.readLine());
                    arbol.insertar(claveInsertar);
                    System.out.println("Clave insertada correctamente.");
                    break;

                case "2":
                    System.out.print("Ingrese la clave a buscar: ");
                    int claveBuscar = Integer.parseInt(br.readLine());
                    boolean encontrada = arbol.buscar(claveBuscar);
                    System.out.println(encontrada ? "🔎 Clave encontrada " : "Clave no encontrada.");
                    break;

                case "3":
                    System.out.print("Ingrese la clave a eliminar: ");
                    int claveEliminar = Integer.parseInt(br.readLine());
                    arbol.eliminar(claveEliminar);
                    System.out.println("Clave eliminada (si existía).");
                    break;

                case "4":
                    System.out.print("Ingrese la clave desde la cual recorrer: ");
                    int claveInicial = Integer.parseInt(br.readLine());
                    System.out.print("Ingrese cuántos elementos mostrar: ");
                    int n = Integer.parseInt(br.readLine());
                    arbol.recorrer(claveInicial, n);
                    break;

                case "5":
                    System.out.println("Estructura actual del árbol:");
                    arbol.imprimir();
                    break;

                case "0":
                    System.out.println("Saliendo del programa...");
                    salir = true;
                    break;

                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }

            System.out.println();
        }
    }

    private static void mostrarMenu() {
        System.out.println("========= MENÚ DEL ÁRBOL B+ =========");
        System.out.println("1. Insertar clave");
        System.out.println("2. Buscar clave");
        System.out.println("3. Eliminar clave");
        System.out.println("4. Recorrer desde una clave (mostrar n elementos)");
        System.out.println("5. Mostrar estructura del árbol");
        System.out.println("0. Salir");
        System.out.println("=====================================");
    }
}
