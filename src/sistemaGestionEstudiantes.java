import java.util.ArrayList;
import java.util.Scanner;

/**
 * Crea la clase Estudiante en el sistema.
 * Aplica el principio de encapsulamiento para proteger los datos.
 */
class Estudiante {
    // Atributos privados: solo accesibles dentro de esta clase
    private final String nombre;
    private final String id;
    private final String contador;


    /**
     * Constructor para inicializar un nuevo estudiante.
     */
    public Estudiante(String contador, String id, String nombre) {
        this.contador = contador;
        this.id = id;
        this.nombre = nombre;
    }

    /**
     * Método 'Getter' para obtener el ID.
     * Es necesario porque el atributo 'id' es privado.
     * retorna el identificador del estudiante.
     */
    public String getId() {

        return id;
    }

    /**
     * Sobreescritura del método toString para personalizar la
     * impresión del objeto en consola.
     */
    public String toString() {

        return String.format("ITEM: [%2s] | ID: [%-10s] | Nombre: %-15s", contador, id, nombre);
    }
}

/**
 * Clase principal.
 */
public class sistemaGestionEstudiantes {
    // Lista dinámica para almacenar objetos de tipo Estudiante
    private final ArrayList<Estudiante> listaEstudiantes = new ArrayList<>();

    // Scanner para captura de datos por consola
    private final Scanner teclado = new Scanner(System.in);

    /**
     * Controla el flujo principal del programa mediante un bucle do-while.
     */
    public void ejecutarMenu() {
        int opcion = 0;
        int item = 0;
        do {
            menu();

            // Validación de entrada para evitar que el programa falle si se ingresa texto
            try {
                System.out.print("Seleccione una opción: ");
                opcion = Integer.parseInt(teclado.nextLine()); // Convierte el dato ingresado en entero y lo almacena en la variable opcion
            } catch (NumberFormatException e) {
                System.out.println(">> ERROR: Debe ingresar un número entero.");
                continue; // Reinicia el bucle
            }


            // Estructura de control para ejecutar la acción según la opción
            switch (opcion) {
                case 1:
                    item++;
                    agregarEstudiante(item);
                    break;
                case 2:
                    mostrarEstudiantes();
                    break;
                case 3:
                    buscarPorId();
                    break;
                case 4:
                    System.out.println("Sistema cerrado correctamente.");
                    break;
                default:
                    System.out.println("Opción no reconocida.");
                    break;
            }
        } while (opcion != 4);
    }

    /**
     * Solicita datos al usuario y crea una nueva instancia de Estudiante.
     * @param item 
     */
    private void agregarEstudiante(int item) {
        System.out.println("\n--- REGISTRO DE NUEVO ESTUDIANTE ---");
        System.out.print("ID: ");
        String id = teclado.nextLine();
        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();

        String contador = Integer.toString(item);

        // Creamos el objeto y lo añadimos a la colección ArrayList
        listaEstudiantes.add(new Estudiante(contador, id, nombre));
        System.out.println(">> ¡Estudiante guardado con éxito!");
    }

    /**
     * Recorre la lista y muestra los datos. Si está vacía, informa al usuario.
     */
    private void mostrarEstudiantes() {
        if (listaEstudiantes.isEmpty()) {
            System.out.println("\n>> No hay registros en el sistema.");
            return;
        }
        System.out.println("\n--- LISTA ACTUAL DE ESTUDIANTES ---");
        // Uso de Method Reference para imprimir cada elemento de la lista
        listaEstudiantes.forEach(System.out::println);
    }

    /**
     * Busca un estudiante comparando el ID ingresado con los existentes.
     */
    private void buscarPorId() {
        System.out.print("\nIngrese el ID del estudiante a buscar: ");
        String busqueda = teclado.nextLine();
        boolean encontrado = false;

        // Bucle for-each para iterar sobre la colección
        for (Estudiante e : listaEstudiantes) {
            // Comparamos ignorando mayúsculas/minúsculas para mayor flexibilidad
            if (e.getId().equalsIgnoreCase(busqueda)) {
                System.out.println(">> RESULTADO: " + e);
                encontrado = true;
                break; // Detener búsqueda al encontrar la primera coincidencia
            }
        }
        if (!encontrado) {
            System.out.println(">> No se encontró ningún estudiante con ID: " + busqueda);
        }
    }

    // --- MÉTODO AUXILIAR DE APOYO ---

    private void menu() {
        System.out.println("""
                =======================================
                   SISTEMA DE GESTIÓN DE ESTUDIANTES
                =======================================
                1. Agregar estudiante
                2. Mostrar lista de estudiantes
                3. Buscar estudiante por id
                4. Finalizar
                """);
    }

    /**
     * Método principal del sistema.
     */
    static void main(String[] args) {
        sistemaGestionEstudiantes app = new sistemaGestionEstudiantes();
        app.ejecutarMenu();
    }
}