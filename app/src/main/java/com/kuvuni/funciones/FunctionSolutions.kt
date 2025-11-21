import kotlin.math.PI

// -----------------------------------------------------------------------------
// EJERCICIO 1: Función Básica con Retorno
// -----------------------------------------------------------------------------
fun calcularAreaCirculo(radio: Double): Double {
    return PI * radio * radio
}

// -----------------------------------------------------------------------------
// EJERCICIO 2: Función de una Sola Expresión
// -----------------------------------------------------------------------------
fun esPar(numero: Int): Boolean = numero % 2 == 0

// -----------------------------------------------------------------------------
// EJERCICIO 3: Argumentos por Defecto
// -----------------------------------------------------------------------------
fun saludar(nombre: String, mensaje: String = "Hola") {
    println("$mensaje, $nombre!")
}

// -----------------------------------------------------------------------------
// EJERCICIO 5: Función de Extensión
// -----------------------------------------------------------------------------
fun String.contarVocales(): Int {
    val vocales = "aeiouAEIOU"
    return this.count { it in vocales }
}

// -----------------------------------------------------------------------------
// EJERCICIO 6: Función Genérica
// -----------------------------------------------------------------------------
fun <T> obtenerUltimoElemento(lista: List<T>): T {
    return lista.last()
}

// -----------------------------------------------------------------------------
// EJERCICIO 7: Función de Orden Superior (Pasar Lambda)
// -----------------------------------------------------------------------------
fun procesarLista(lista: List<Int>, operacion: (Int) -> Int): List<Int> {
    return lista.map(operacion)
}

// -----------------------------------------------------------------------------
// EJERCICIO 8: Función de Orden Superior (Retornar Función)
// -----------------------------------------------------------------------------
fun crearOperacion(tipo: String): (Int, Int) -> Int {
    return when (tipo) {
        "SUMA" -> { a, b -> a + b }
        "RESTA" -> { a, b -> a - b }
        else -> { _, _ -> 0 }
    }
}

// -----------------------------------------------------------------------------
// EJERCICIO 10: Función de Extensión y Null Safety
// -----------------------------------------------------------------------------
fun String?.longitudSegura(): Int {
    return this?.length ?: 0
}

fun main() {
    println("=====================================================================")
    println("  10 EJERCICIOS DE FUNCIONES EN KOTLIN (SOLUCIONES)")
    println("=====================================================================")

    // -----------------------------------------------------------------------------
    // EJERCICIO 1: Función Básica con Retorno
    // -----------------------------------------------------------------------------
    println("\n--- EJERCICIO 1 (Básica) ---")
    val area = calcularAreaCirculo(5.0)
    println("Área del círculo: $area")

    // -----------------------------------------------------------------------------
    // EJERCICIO 2: Función de una Sola Expresión
    // -----------------------------------------------------------------------------
    println("\n--- EJERCICIO 2 (Una Expresión) ---")
    println("¿10 es par? ${esPar(10)}")

    // -----------------------------------------------------------------------------
    // EJERCICIO 3: Argumentos por Defecto
    // -----------------------------------------------------------------------------
    println("\n--- EJERCICIO 3 (Argumentos por Defecto) ---")
    saludar("Ana")

    // -----------------------------------------------------------------------------
    // EJERCICIO 4: Argumentos Nombrados
    // -----------------------------------------------------------------------------
    println("\n--- EJERCICIO 4 (Argumentos Nombrados) ---")
    saludar(mensaje = "Adiós", nombre = "Luis")

    // -----------------------------------------------------------------------------
    // EJERCICIO 5: Función de Extensión
    // -----------------------------------------------------------------------------
    println("\n--- EJERCICIO 5 (Función de Extensión) ---")
    val palabra = "programacion"
    println("El String '$palabra' tiene ${palabra.contarVocales()} vocales.")

    // -----------------------------------------------------------------------------
    // EJERCICIO 6: Función Genérica
    // -----------------------------------------------------------------------------
    println("\n--- EJERCICIO 6 (Función Genérica) ---")
    val listaStrings = listOf("Kotlin", "Java", "Python")
    println("Último elemento: ${obtenerUltimoElemento(listaStrings)}")

    // -----------------------------------------------------------------------------
    // EJERCICIO 7: Función de Orden Superior (Pasar Lambda)
    // -----------------------------------------------------------------------------
    println("\n--- EJERCICIO 7 (Orden Superior - Lambda) ---")
    val numeros = listOf(1, 2, 3)
    val duplicados = procesarLista(numeros) { it * 2 }
    println("Lista original: $numeros")
    println("Lista duplicada: $duplicados")

    // -----------------------------------------------------------------------------
    // EJERCICIO 8: Función de Orden Superior (Retornar Función)
    // -----------------------------------------------------------------------------
    println("\n--- EJERCICIO 8 (Orden Superior - Retorno) ---")
    val operacionSuma = crearOperacion("SUMA")
    val resultado = operacionSuma(5, 3)
    println("Resultado de la suma: $resultado")

    // -----------------------------------------------------------------------------
    // EJERCICIO 9: Función Local
    // -----------------------------------------------------------------------------
    println("\n--- EJERCICIO 9 (Función Local) ---")
    fun validarUsuario(nombre: String) {
        fun esValido(texto: String): Boolean = texto.isNotEmpty()

        if (esValido(nombre)) {
            println("Nombre '$nombre' es válido.")
        } else {
            println("Nombre no es válido.")
        }
    }
    validarUsuario("Manu")
    validarUsuario("")

    // -----------------------------------------------------------------------------
    // EJERCICIO 10: Función de Extensión y Null Safety
    // -----------------------------------------------------------------------------
    println("\n--- EJERCICIO 10 (Extensión y Null Safety) ---")
    val textoNulo: String? = null
    println("Longitud de texto nulo: ${textoNulo.longitudSegura()}")
}
