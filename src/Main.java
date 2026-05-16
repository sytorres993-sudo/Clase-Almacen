// Clase genérica Almacen con capacidad fija de 3 elementos
class Almacen<T> {
    private static final int CAPACIDAD = 3;
    private T[] productos;
    private int tamaño;

    // Constructor
    @SuppressWarnings("unchecked")
    public Almacen() {
        this.productos = (T[]) new Object[CAPACIDAD];
        this.tamaño = 0;
    }

    // Método para agregar un elemento
    public boolean agregar(T item) {
        if (estaLleno()) {
            System.out.println("El almacén está lleno. No se puede agregar más elementos.");
            return false;
        }
        productos[tamaño] = item;
        tamaño++;
        return true;
    }

    // Método para obtener un elemento en un índice específico
    public T obtener(int indice) {
        if (indice < 0 || indice >= tamaño) {
            System.out.println("Índice fuera de rango.");
            return null;
        }
        return productos[indice];
    }

    // Método para verificar si el almacén está lleno
    public boolean estaLleno() {
        return tamaño == CAPACIDAD;
    }

    // Método para obtener el tamaño actual del almacén
    public int tamanoActual() {
        return tamaño;
    }

    // Método para mostrar el contenido del almacén
    public void mostrarContenido() {
        System.out.println("Contenido del almacén (Tamaño: " + tamaño + "/" + CAPACIDAD + "):");
        for (int i = 0; i < tamaño; i++) {
            System.out.println("  [" + i + "] " + productos[i]);
        }
    }
}

// Clase Main con pruebas
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Prueba con Almacén<String> ===");
        Almacen<String> almacenString = new Almacen<>();

        // Agregar elementos
        almacenString.agregar("Producto A");
        almacenString.agregar("Producto B");
        almacenString.agregar("Producto C");

        // Mostrar contenido
        almacenString.mostrarContenido();

        // Verificar si está lleno
        System.out.println("\n¿Está lleno? " + almacenString.estaLleno());
        System.out.println("Tamaño actual: " + almacenString.tamanoActual());

        // Intentar agregar otro elemento (debe fallar)
        System.out.println("\nIntentando agregar otro elemento...");
        almacenString.agregar("Producto D");

        // Obtener elementos específicos
        System.out.println("\nObteniendo elementos:");
        System.out.println("Índice 0: " + almacenString.obtener(0));
        System.out.println("Índice 1: " + almacenString.obtener(1));
        System.out.println("Índice 2: " + almacenString.obtener(2));

        System.out.println("\n=== Prueba con Almacén<Integer> ===");
        Almacen<Integer> almacenInteger = new Almacen<>();

        // Agregar elementos
        almacenInteger.agregar(100);
        almacenInteger.agregar(200);
        almacenInteger.agregar(300);

        // Mostrar contenido
        almacenInteger.mostrarContenido();

        // Verificar si está lleno
        System.out.println("\n¿Está lleno? " + almacenInteger.estaLleno());
        System.out.println("Tamaño actual: " + almacenInteger.tamanoActual());

        // Intentar agregar otro elemento (debe fallar)
        System.out.println("\nIntentando agregar otro elemento...");
        almacenInteger.agregar(400);

        // Obtener elementos específicos
        System.out.println("\nObteniendo elementos:");
        System.out.println("Índice 0: " + almacenInteger.obtener(0));
        System.out.println("Índice 1: " + almacenInteger.obtener(1));
        System.out.println("Índice 2: " + almacenInteger.obtener(2));

        // Prueba de índice inválido
        System.out.println("\nIntentando obtener índice inválido...");
        almacenInteger.obtener(5);
    }
}


