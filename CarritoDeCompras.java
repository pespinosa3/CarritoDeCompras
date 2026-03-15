package trabajo_entornos;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Representa un carrito de compras.
 * Su responsabilidad principal es gestionar la colección de items y sus cantidades, 
 * así como calcular el valor total.
 */
public class CarritoDeCompras {

    // Constantes
    public static final String CABECERA_DETALLE = "Detalles del carrito de compras:";
    public static final String SIMBOLO_MONEDA = "€";

    // Utilizamos un Map para mejorar la escalabilidad y manejar cantidades (Item -> Cantidad)
    private Map<Item, Integer> items;

    /**
     * Inicializa un nuevo carrito de compras vacío.
     */
    public CarritoDeCompras() {
        // LinkedHashMap mantiene el orden en el que se insertaron los elementos
        this.items = new LinkedHashMap<>();
    }

    /**
     * Agrega un ítem al carrito con una cantidad específica.
     * @param item El artículo a agregar.
     * @param cantidad La cantidad de ese artículo.
     */
    public void agregarItem(Item item, int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a agregar debe ser mayor a cero.");
        }
        // Si el item ya existe, sumamos la cantidad, si no, lo insertamos
        items.put(item, items.getOrDefault(item, 0) + cantidad);
    }

    /**
     * Elimina un ítem completamente del carrito.
     * @param item El artículo a remover.
     * @throws IllegalArgumentException si el artículo no se encuentra en el carrito.
     */
    public void removerItem(Item item) {
        if (!items.containsKey(item)) {
            throw new IllegalArgumentException("Error: Se intentó eliminar un artículo que no existe en el carrito.");
        }
        items.remove(item);
    }

    /**
     * Calcula el costo total del carrito basándose en los precios y cantidades.
     * @return El costo total.
     */
    public double calcularTotal() {
        double total = 0;
        for (Map.Entry<Item, Integer> entrada : items.entrySet()) {
            total += entrada.getKey().getPrecio() * entrada.getValue();
        }
        return total;
    }

    /**
     * Imprime en consola los detalles actuales del carrito.
     */
    public void imprimirDetalle() {
        System.out.println(CABECERA_DETALLE);
        for (Map.Entry<Item, Integer> entrada : items.entrySet()) {
            Item item = entrada.getKey();
            int cantidad = entrada.getValue();
            // Delegamos en el toString() de la clase Item y añadimos la lógica de cantidad
            System.out.println(item.toString() + SIMBOLO_MONEDA + " (x" + cantidad + ")");
        }
        System.out.println("Total: " + calcularTotal() + SIMBOLO_MONEDA);
    }
}