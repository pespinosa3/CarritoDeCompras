package trabajo_entornos;

/**
 * Clase principal que ejecuta el programa del carrito de compras.
 */
public class Main {
    public static void main(String[] args) {
        CarritoDeCompras carrito = new CarritoDeCompras();

        try {
            Item item1 = new Item("Camiseta", 20.99);
            Item item2 = new Item("Pantalones", 34.99);
            // Probando el manejo de excepciones (descomenta para probar el límite de negocio)
            // Item itemError = new Item("Reloj de Lujo", 100000.00); 

            // Agregamos con cantidades
            carrito.agregarItem(item1, 2);
            carrito.agregarItem(item2, 1);
            
            // Re-agregamos la camiseta para ver cómo se suma la cantidad
            carrito.agregarItem(item1, 1);

            carrito.imprimirDetalle();

            System.out.println("\n-- Removiendo Pantalones --");
            carrito.removerItem(item2);
            carrito.imprimirDetalle();

            // Probando eliminar un item que ya no está
            System.out.println("\n-- Intentando remover Pantalones nuevamente --");
            carrito.removerItem(item2);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}