import java.util.Scanner;

/**
 * Clase Main que contiene el menú y orquesta las operaciones.
 * Aquí se utiliza la verificación de código único al agregar películas.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaPeliculas lista = new ListaPeliculas(); // Catálogo principal
        int opcion = -1;

        do {
            // Menú principal
            System.out.println("\n===== SISTEMA DE RENTA DE PELÍCULAS =====");
            System.out.println("1. Agregar película");
            System.out.println("2. Eliminar película");
            System.out.println("3. Rentar película");
            System.out.println("4. Devolver película");
            System.out.println("5. Reportes");
            System.out.println("6. Mostrar catálogo completo");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
            } else {
                System.out.println("Entrada inválida; ingrese un número.");
                sc.next(); // descarta entrada inválida
                continue;
            }
            sc.nextLine(); // Limpia el buffer

            switch (opcion) {
                case 1:
                    // Agregar nueva película - con validación de código único
                    System.out.print("Código: ");
                    String codigo = sc.nextLine().trim();
                    if (codigo.isEmpty()) {
                        System.out.println("El código no puede estar vacío.");
                        break;
                    }
                    if (lista.existeCodigo(codigo)) {
                        System.out.println("Error: Ya existe una película con ese código. Use otro código.");
                        break;
                    }
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Duración (minutos): ");
                    int duracion;
                    try {
                        duracion = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Duración inválida. Debe ser un número entero.");
                        break;
                    }
                    System.out.print("Género: ");
                    String genero = sc.nextLine();
                    System.out.print("Cantidad disponible: ");
                    int cantidad;
                    try {
                        cantidad = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Cantidad inválida. Debe ser un número entero.");
                        break;
                    }

                    Pelicula p = new Pelicula(codigo, titulo, duracion, genero, cantidad);
                    boolean agregado = lista.agregar(p);
                    if (agregado) {
                        System.out.println("Película agregada correctamente.");
                    } else {
                        // En teoría no se llega aquí porque ya validamos; es una segunda línea de defensa
                        System.out.println("No se pudo agregar la película (código duplicado).");
                    }
                    break;

                case 2:
                    // Eliminar película
                    System.out.print("Código de la película a eliminar: ");
                    String codEliminar = sc.nextLine().trim();
                    if (codEliminar.isEmpty()) {
                        System.out.println("Código inválido.");
                        break;
                    }
                    boolean eliminado = lista.eliminar(codEliminar);
                    if (eliminado) {
                        System.out.println("Película eliminada correctamente.");
                    } else {
                        System.out.println("No se encontró la película con ese código.");
                    }
                    break;

                case 3:
                    // Rentar película (comprueba disponibilidad antes de rentar)
                    System.out.print("Código de película a rentar: ");
                    String codRentar = sc.nextLine().trim();
                    Pelicula pr = lista.buscar(codRentar);
                    if (pr != null) {
                        boolean pudo = pr.rentar(); // ahora devuelve boolean
                        if (pudo) {
                            System.out.println("Película rentada exitosamente.");
                        } else {
                            System.out.println("No hay copias disponibles para rentar.");
                        }
                    } else {
                        System.out.println("No se encontró la película.");
                    }
                    break;

                case 4:
                    // Devolver película
                    System.out.print("Código de película a devolver: ");
                    String codDevolver = sc.nextLine().trim();
                    Pelicula pd = lista.buscar(codDevolver);
                    if (pd != null) {
                        pd.devolver();
                        System.out.println("Película devuelta correctamente.");
                    } else {
                        System.out.println("No se encontró la película.");
                    }
                    break;

                case 5:
                    // Submenú de reportes
                    System.out.println("\n=== REPORTES ===");
                    System.out.println("1. Películas disponibles");
                    System.out.println("2. Películas por género");
                    System.out.println("3. Más rentadas");
                    System.out.println("4. Menos rentadas");
                    System.out.print("Seleccione: ");
                    int r = -1;
                    if (sc.hasNextInt()) {
                        r = sc.nextInt();
                        sc.nextLine();
                    } else {
                        System.out.println("Entrada inválida en reportes.");
                        sc.next();
                        break;
                    }
                    switch (r) {
                        case 1:
                            lista.mostrarDisponibles();
                            break;
                        case 2:
                            System.out.print("Ingrese el género: ");
                            String g = sc.nextLine();
                            lista.mostrarPorGenero(g);
                            break;
                        case 3:
                            lista.reporteMasRentadas();
                            break;
                        case 4:
                            lista.reporteMenosRentadas();
                            break;
                        default:
                            System.out.println("Opción de reporte no válida.");
                    }
                    break;

                case 6:
                    // Mostrar todo el catálogo
                    lista.mostrarTodas();
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida, intente de nuevo.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
