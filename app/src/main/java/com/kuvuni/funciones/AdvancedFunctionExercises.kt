// Clase de datos para el ejercicio 1
data class Producto(val nombre: String, val precio: Double, val categoria: String)

fun main() {
    println("=====================================================================")
    println("  5 EJERCICIOS AVANZADOS DE FUNCIONES Y COLECCIONES (ENUNCIADOS)")
    println("=====================================================================")

    // -----------------------------------------------------------------------------
    // EJERCICIO 1: Función de Extensión y Map
    // -----------------------------------------------------------------------------
    val inventario = listOf(
        Producto("Laptop", 1200.0, "Electrónica"),
        Producto("Camisa", 35.0, "Ropa"),
        Producto("Mouse", 25.0, "Electrónica"),
        Producto("Pantalón", 60.0, "Ropa")
    )
    // Tarea: Define una función de extensión para List<Producto> llamada 'obtenerPrecioPromedioPorCategoria'.
    // Debe devolver un Map<String, Double> donde la clave sea la categoría y el valor sea el precio promedio de los productos en esa categoría.
    println("\n--- EJERCICIO 1 (Extensión y Map) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 2: Función de Orden Superior y Set
    // -----------------------------------------------------------------------------
    val palabras = listOf("Kotlin", "Java", "Python", "kotlin", "java")
    // Tarea: Define una función de orden superior 'filtrarUnicos' que tome una List<String> y una lambda (String) -> String.
    // La función debe aplicar la lambda a cada elemento y devolver un Set<String> de los resultados únicos.
    // Usa la función para obtener un Set de las palabras únicas ignorando mayúsculas/minúsculas.
    println("\n--- EJERCICIO 2 (Orden Superior y Set) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 3: Función Genérica con Predicado (List)
    // -----------------------------------------------------------------------------
    // Tarea: Define una función genérica '<T> encontrarPrimerElemento' que tome una List<T> y una lambda de predicado (T) -> Boolean.
    // La función debe devolver el primer elemento que cumpla el predicado o null si no lo encuentra.
    // Prueba la función buscando el primer número par en la lista [1, 3, 5, 8, 9].
    println("\n--- EJERCICIO 3 (Genérica con Predicado) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 4: Función de Extensión para Map
    // -----------------------------------------------------------------------------
    val datosUsuario = mapOf("nombre" to "Ana", "edad" to "28", "ciudad" to "Madrid")
    // Tarea: Define una función de extensión para Map<String, String> llamada 'obtenerValorComoInt'.
    // Debe tomar una clave (String) y devolver el valor asociado como Int, o null si la clave no existe o la conversión falla.
    // Prueba la función con la clave "edad" y con la clave "nombre".
    println("\n--- EJERCICIO 4 (Extensión para Map) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 5: Combinación de Funciones (Map y Filter)
    // -----------------------------------------------------------------------------
    val calificaciones = mapOf("Juan" to 95, "Maria" to 68, "Pedro" to 82, "Luisa" to 70)
    // Tarea: Usa las funciones de orden superior 'filter' y 'map' para obtener una List<String> con los nombres de los estudiantes que aprobaron (>= 70).
    println("\n--- EJERCICIO 5 (Map y Filter) ---")
    // Tu código aquí:
}
