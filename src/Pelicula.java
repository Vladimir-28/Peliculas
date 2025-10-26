/**
 * Clase que representa una película dentro del sistema.
 */
public class Pelicula {
    private String codigo;
    private String titulo;
    private int duracion;
    private String genero;
    private int cantidadDisponible;
    private int totalRentas;

    // Constructor: inicializa los atributos de la película
    public Pelicula(String codigo, String titulo, int duracion, String genero, int cantidadDisponible) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.duracion = duracion;
        this.genero = genero;
        this.cantidadDisponible = cantidadDisponible;
        this.totalRentas = 0;
    }

    // Getters (accesores)
    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public int getDuracion() { return duracion; }
    public String getGenero() { return genero; }
    public int getCantidadDisponible() { return cantidadDisponible; }
    public int getTotalRentas() { return totalRentas; }

    /**
     * Intenta rentar la película.
     * Solo reduce la disponibilidad y aumenta el contador si hay copias.
     * @return true si la renta fue exitosa, false si no había copias disponibles.
     */
    public boolean rentar() {
        if (cantidadDisponible > 0) {
            cantidadDisponible--;    // Reduce la cantidad disponible
            totalRentas++;            // Aumenta el contador de rentas
            return true;
        } else {
            return false;
        }
    }

     //Devuelve una copia (aumenta la cantidad disponible).

    public void devolver() {
        cantidadDisponible++;
    }

    // Representación textual de la película
    @Override
    public String toString() {
        return "Código: " + codigo + " | Título: " + titulo +
                " | Duración: " + duracion + " min | Género: " + genero +
                " | Disponibles: " + cantidadDisponible +
                " | Total rentas: " + totalRentas;
    }
}
