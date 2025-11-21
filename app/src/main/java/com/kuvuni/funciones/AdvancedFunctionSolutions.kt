// Clase de datos para el ejercicio 1
data class Producto(val nombre: String, val precio: Double, val categoria: String)

fun main() {
    println("=====================================================================")
    println("  5 EJERCICIOS AVANZADOS DE FUNCIONES Y COLECCIONES (SOLUCIONES)")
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

    // Solución: Función de Extensión
    fun List<Producto>.obtenerPrecioPromedioPorCategoria(): Map<String, Double> {
        return this
            .groupBy { it.categoria } // Agrupa por categoría: Map<String, List<Producto>>
            .mapValues { (_, productos) -> productos.map { it.precio }.average() } // Calcula el promedio de precios
    }

    println("\n--- EJERCICIO 1 (Extensión y Map) ---")
    val promedios = inventario.obtenerPrecioPromedioPorCategoria()
    println("Precios Promedio: $promedios")
    // Salida: {Electrónica=612.5, Ropa=47.5}

    // -----------------------------------------------------------------------------
    // EJERCICIO 2: Función de Orden Superior y Set
    // -----------------------------------------------------------------------------
    val palabras = listOf("Kotlin", "Java", "Python", "kotlin", "java")

    // Solución: Función de Orden Superior
    fun filtrarUnicos(lista: List<String>, transformacion: (String) -> String): Set<String> {
        return lista.map(transformacion).toSet()
    }

    println("\n--- EJERCICIO 2 (Orden Superior y Set) ---")
    // Uso: Aplicamos la transformación toLowerCase() antes de convertir a Set
    val unicosIgnorandoCase = filtrarUnicos(palabras) { it.lowercase() }
    println("Palabras únicas (ignorando case): $unicosIgnorandoCase")
    // Salida: [kotlin, java, python]

    // -----------------------------------------------------------------------------
    // EJERCICIO 3: Función Genérica con Predicado (List)
    // -----------------------------------------------------------------------------
    val numeros = listOf(1, 3, 5, 8, 9)

    // Solución: Función Genérica
    fun <T> encontrarPrimerElemento(lista: List<T>, predicado: (T) -> Boolean): T? {
        return lista.find(predicado)
    }

    println("\n--- EJERCICIO 3 (Genérica con Predicado) ---")
    val primerPar = encontrarPrimerElemento(numeros) { it % 2 == 0 }
    val primerNegativo = encontrarPrimerElemento(numeros) { it < 0 }
    println("Primer número par: $primerPar") // 8
    println("Primer número negativo: $primerNegativo") // null

    // -----------------------------------------------------------------------------
    // EJERCICIO 4: Función de Extensión para Map
    // -----------------------------------------------------------------------------
    val datosUsuario = mapOf("nombre" to "Ana", "edad" to "28", "ciudad" to "Madrid")

    // Solución: Función de Extensión para Map
    fun Map<String, String>.obtenerValorComoInt(clave: String): Int? {
        return this[clave]?.toIntOrNull()
    }

    println("\n--- EJERCICIO 4 (Extensión para Map) ---")
    val edadInt = datosUsuario.obtenerValorComoInt("edad")
    val nombreInt = datosUsuario.obtenerValorComoInt("nombre") // Falla la conversión
    val claveInexistente = datosUsuario.obtenerValorComoInt("pais") // Clave no existe

    println("Edad como Int: $edadInt") // 28
    println("Nombre como Int: $nombreInt") // null
    println("Clave inexistente: $claveInexistente") // null

    // -----------------------------------------------------------------------------
    // EJERCICIO 5: Combinación de Funciones (Map y Filter)
    // -----------------------------------------------------------------------------
    val calificaciones = mapOf("Juan" to 95, "Maria" to 68, "Pedro" to 82, "Luisa" to 70)

    println("\n--- EJERCICIO 5 (Map y Filter) ---")
    // Solución:
    val aprobados = calificaciones
        .filter { (_, calificacion) -> calificacion >= 70 } // Filtra los pares que cumplen la condición
        .keys // Obtiene el Set de las claves (nombres)
        .toList() // Convierte el Set a List

    println("Estudiantes aprobados: $aprobados")
    // Salida: [Juan, Pedro, Luisa]
}
