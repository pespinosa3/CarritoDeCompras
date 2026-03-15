package trabajo_entornos;
import java.util.Objects;

/**
 * Representa un artículo individual en el sistema de compras.
 * Gestiona la información del producto y garantiza que su estado (precio) sea válido.
 */
public class Item {
    
    // Hiperparámetros (Constantes)
    public static final double PRECIO_MINIMO = 0.0;
    public static final double PRECIO_MAXIMO = 5000.0; // Supongamos un límite realista para el negocio
    
    private String nombre;
    private double precio;

    /**
     * Constructor de la clase Item.
     * @param nombre El nombre del artículo.
     * @param precio El precio del artículo.
     * @throws IllegalArgumentException si el precio es inválido.
     */
    public Item(String nombre, double precio) {
        this.nombre = nombre;
        setPrecio(precio); // Reutilizamos la validación del setter
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio del artículo validando los límites de negocio.
     * @param precio El nuevo precio.
     * @throws IllegalArgumentException si el precio es negativo o excesivo.
     */
    public void setPrecio(double precio) {
        if (precio < PRECIO_MINIMO || precio > PRECIO_MAXIMO) {
            throw new IllegalArgumentException("Error: El precio " + precio + " está fuera de los límites permitidos (" + PRECIO_MINIMO + " - " + PRECIO_MAXIMO + ").");
        }
        this.precio = precio;
    }

    @Override
    public String toString() {
        return nombre + " - " + precio;
    }

    // Necesarios para usar la clase Item como llave (key) en un HashMap
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return Double.compare(item.precio, precio) == 0 && Objects.equals(nombre, item.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, precio);
    }
}