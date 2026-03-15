# Refactorización: Carrito de Compras

Este proyecto es el resultado de refactorizar un código inicial de un carrito de compras en Java, aplicando principios de **Clean Code** y buenas prácticas de Programación Orientada a Objetos.

## Mejoras Implementadas

1. **Separación de Responsabilidades y Entidades:** Se separó la clase de ejecución principal (`Main`) de la lógica del negocio (`CarritoDeCompras` e `Item`).
2. **Encapsulamiento y Validaciones:** Los atributos de la clase `Item` ahora son privados. Se incluyeron reglas de negocio en el constructor y setters para evitar precios negativos o exorbitantes mediante excepciones.
3. **Escalabilidad y Manejo de Cantidades:** Se sustituyó el `ArrayList` por un `LinkedHashMap<Item, Integer>`. Esto permite asociar cada producto con su cantidad, evita la duplicidad en el listado y mejora la eficiencia de búsqueda.
4. **Desacoplamiento:** Se redujo la dependencia utilizando el método sobrescrito `toString()` de la clase `Item` para el formato de impresión.
5. **Eliminación de *Magic Strings*:** Textos como el símbolo de la moneda ("€") y límites de precio se definieron como constantes (`public static final`).
6. **Manejo de Excepciones:** Se lanzan `IllegalArgumentException` al intentar introducir valores de precio erróneos, ingresar cantidades en 0, o al intentar eliminar un artículo que no existe en el carrito.
7. **Documentación:** Todo el código fuente está documentado siguiendo el estándar *Javadoc*.

## Estructura de Clases
- `Item`: Maneja la identidad y el precio validado de un producto individual.
- `CarritoDeCompras`: Gestiona la colección (`Map`) de artículos, calcula los totales de forma independiente a la impresión, y controla las cantidades.
- `Main`: Punto de entrada que inicializa las clases de negocio y simula las transacciones.

## Consideraciones IA
*Este proyecto fue apoyado mediante inteligencia artificial para guiar el proceso de refactorización estructural, optimización de tipos de datos, e ideación de documentación, y posteriormente revisado para la entrega final.*