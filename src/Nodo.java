// Clase que representa un nodo de la lista enlazada
public class Nodo {
    Pelicula pelicula;  // Dato almacenado: un objeto Pelicula
    Nodo siguiente;     // Referencia al siguiente nodo

    public Nodo(Pelicula pelicula) {
        this.pelicula = pelicula;
        this.siguiente = null;
    }
}
