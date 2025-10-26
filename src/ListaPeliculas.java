/**
 * Implementación de una lista enlazada simple para almacenar Pelicula.
 * Incluye métodos de búsqueda, inserción (con verificación de código único),
 * eliminación y reportes.
 */
public class ListaPeliculas {
    private Nodo cabeza; // primer nodo de la lista

    public ListaPeliculas() {
        cabeza = null;
    }

    // Verifica si la lista está vacía
    public boolean estaVacia() {
        return cabeza == null;
    }

     //Verifica si existe una película con el código dado.
    public boolean existeCodigo(String codigo) {
        Nodo aux = cabeza;
        while (aux != null) {
            if (aux.pelicula.getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
            aux = aux.siguiente;
        }
        return false;
    }

    //Agrega una nueva película al final de la lista solo si el código es único.

    public boolean agregar(Pelicula pelicula) {
        // Validación de código único
        if (existeCodigo(pelicula.getCodigo())) {
            return false; // no se agrega porque el código ya existe
        }

        Nodo nuevo = new Nodo(pelicula);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo aux = cabeza;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
        return true;
    }

    //Busca una película por su código y la devuelve.

    public Pelicula buscar(String codigo) {
        Nodo aux = cabeza;
        while (aux != null) {
            if (aux.pelicula.getCodigo().equalsIgnoreCase(codigo)) {
                return aux.pelicula;
            }
            aux = aux.siguiente;
        }
        return null;
    }

    //Elimina una película del catálogo por su código.
    public boolean eliminar(String codigo) {
        if (cabeza == null) return false;

        // Caso especial: el primer nodo es el que se elimina
        if (cabeza.pelicula.getCodigo().equalsIgnoreCase(codigo)) {
            cabeza = cabeza.siguiente;
            return true;
        }

        // Recorre buscando el nodo a eliminar
        Nodo anterior = cabeza;
        Nodo actual = cabeza.siguiente;
        while (actual != null) {
            if (actual.pelicula.getCodigo().equalsIgnoreCase(codigo)) {
                anterior.siguiente = actual.siguiente; // lo "salta"
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        return false; // no se encontró
    }

    // Muestra todas las películas con disponibilidad > 0
    public void mostrarDisponibles() {
        Nodo aux = cabeza;
        System.out.println("\nPelículas disponibles para renta:");
        boolean encontro = false;
        while (aux != null) {
            if (aux.pelicula.getCantidadDisponible() > 0) {
                System.out.println(aux.pelicula);
                encontro = true;
            }
            aux = aux.siguiente;
        }
        if (!encontro) {
            System.out.println("No hay películas disponibles en este momento.");
        }
    }

    // Muestra todas las películas de un género específico
    public void mostrarPorGenero(String genero) {
        Nodo aux = cabeza;
        System.out.println("\nPelículas del género: " + genero);
        boolean encontro = false;
        while (aux != null) {
            if (aux.pelicula.getGenero().equalsIgnoreCase(genero)) {
                System.out.println(aux.pelicula);
                encontro = true;
            }
            aux = aux.siguiente;
        }
        if (!encontro) {
            System.out.println("No se encontraron películas del género indicado.");
        }
    }

    // Muestra todo el catálogo
    public void mostrarTodas() {
        Nodo aux = cabeza;
        System.out.println("\nCatálogo completo de películas:");
        if (aux == null) {
            System.out.println("El catálogo está vacío.");
            return;
        }
        while (aux != null) {
            System.out.println(aux.pelicula);
            aux = aux.siguiente;
        }
    }

    // Muestra la película (única) con más rentas acumuladas
    public void reporteMasRentadas() {
        if (cabeza == null) {
            System.out.println("No hay películas en el catálogo.");
            return;
        }
        Nodo mas = cabeza;
        Nodo aux = cabeza.siguiente;
        while (aux != null) {
            if (aux.pelicula.getTotalRentas() > mas.pelicula.getTotalRentas()) {
                mas = aux;
            }
            aux = aux.siguiente;
        }
        System.out.println("\nPelícula más rentada:\n" + mas.pelicula);
    }

    // Muestra la película (única) con menos rentas acumuladas
    public void reporteMenosRentadas() {
        if (cabeza == null) {
            System.out.println("No hay películas en el catálogo.");
            return;
        }
        Nodo menos = cabeza;
        Nodo aux = cabeza.siguiente;
        while (aux != null) {
            if (aux.pelicula.getTotalRentas() < menos.pelicula.getTotalRentas()) {
                menos = aux;
            }
            aux = aux.siguiente;
        }
        System.out.println("\nPelícula menos rentada:\n" + menos.pelicula);
    }
}
