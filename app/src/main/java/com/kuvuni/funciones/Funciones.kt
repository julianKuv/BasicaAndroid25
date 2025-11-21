package com.kuvuni.funciones

// =================================================================================
// KOTLIN FUNCTIONS MASTERCLASS
// Un recurso completo sobre las funciones en Kotlin
// =================================================================================

// ---------------------------------------------------------------------------------
// SECCIÓN 1: SINTAXIS BÁSICA Y TIPOS DE RETORNO
// ---------------------------------------------------------------------------------

// 1.1. Función con tipo de retorno explícito
fun sumar(a: Int, b: Int): Int {
    return a + b
}

// 1.2. Función con tipo de retorno implícito (Unit)
// Unit es el equivalente a 'void' en otros lenguajes. Se puede omitir.
fun saludar(nombre: String): Unit {
    println("Hola, $nombre. Bienvenido a Kotlin.")
}

// 1.3. Función de una sola expresión (Single-Expression Function)
// Si la función devuelve un valor de una sola expresión, se puede usar el operador '='.
// El tipo de retorno (Int) se puede inferir, pero se incluye por claridad.
fun multiplicar(a: Int, b: Int) = a * b

// ---------------------------------------------------------------------------------
// SECCIÓN 2: ARGUMENTOS Y PARÁMETROS
// ---------------------------------------------------------------------------------

// 2.1. Parámetros con Valores por Defecto (Default Arguments)
// Permite que los parámetros tengan un valor predefinido.
fun configurarVentana(ancho: Int = 800, alto: Int = 600, titulo: String = "Ventana Kotlin") {
    println("Ventana: $titulo, Ancho: $ancho, Alto: $alto")
}
/*
    // Uso normal
    configurarVentana(1024, 768, "Mi App")
    // Omitiendo el último argumento por defecto
    configurarVentana(1280, 900)
    // Usando argumentos nombrados (se puede cambiar el orden)
    configurarVentana(titulo = "Reporte", alto = 500)
 */

// 2.2. Argumentos Nombrados (Named Arguments)
// Permite pasar argumentos especificando su nombre, mejorando la legibilidad
// y permitiendo omitir parámetros por defecto.

// ---------------------------------------------------------------------------------
// SECCIÓN 3: FUNCIONES DE EXTENSIÓN (Extension Functions)
// ---------------------------------------------------------------------------------

// Permite añadir nuevas funcionalidades a una clase existente sin heredar de ella.

// 3.1. Extensión a la clase String
fun String.esPalindromo(): Boolean {
    // 'this' se refiere al objeto String sobre el que se llama la función
    val textoLimpio = this.replace(" ", "").lowercase()
    return textoLimpio == textoLimpio.reversed()
}

/*
    val texto1 = "reconocer"
    val texto2 = "kotlin"
    println("'$texto1' es palíndromo: ${texto1.esPalindromo()}")
    println("'$texto2' es palíndromo: ${texto2.esPalindromo()}")
 */

// 3.2. Extensión a la clase List<Int>
fun List<Int>.promedio(): Double {
    if (this.isEmpty()) return 0.0
    return this.sum().toDouble() / this.size
}

// ---------------------------------------------------------------------------------
// SECCIÓN 4: FUNCIONES GENÉRICAS
// ---------------------------------------------------------------------------------

// Permite escribir funciones que operan con cualquier tipo de dato, manteniendo la seguridad de tipos.

// 4.1. Función genérica simple con <T>
fun <T> intercambiar(a: T, b: T): Pair<T, T> {
    // T es un marcador de posición para el tipo real (Int, String, etc.)
    return Pair(b, a)
}
/*
fun <T> → Indica que la función es genérica.
T es un parámetro de tipo (type parameter), un marcador de posición que se sustituirá por el tipo real cuando se invoque la función (ej. Int, String, Double, etc.).
Parámetros a: T, b: T → La función recibe dos valores del mismo tipo T.
Pair<T, T> → El tipo de retorno es un par de valores del mismo tipo T.
return Pair(b, a) → Se crea un Pair con los valores invertidos: el primero será b y el segundo será a.
 */

/*
    val (b, a) = intercambiar(10, 20)
    println("Intercambio de Int: a=$a, b=$b")
    val (nombre2, nombre1) = intercambiar("Alice", "Bob")
    println("Intercambio de String: nombre1=$nombre1, nombre2=$nombre2")
 */

/*data class Pair<out A, out B>(
    val first: A,
    val second: B
) : Serializable
*/

fun dividir(dividendo: Int, divisor: Int): Pair<Int, Int> {
    val cociente = dividendo / divisor
    val resto = dividendo % divisor
    return Pair(cociente, resto)
}

//val resultado = dividir(10, 3)
//println("Cociente: ${resultado.first}, Resto: ${resultado.second}")

//val (nombre, edad) = Pair("Patito", 13)
//println("$nombre tiene $edad años")


/* Regla rápida:
Usa Any cuando realmente quieras decir "acepto cualquier cosa, pero no me importa su tipo específico".
Usa <T> cuando quieras que el tipo sea flexible y seguro, preservando la información de tipo para evitar casts. Inferencia
 */


// ---------------------------------------------------------------------------------
// SECCIÓN 5: FUNCIONES DE ORDEN SUPERIOR (Higher-Order Functions)
// ---------------------------------------------------------------------------------

// Funciones que toman otras funciones como parámetros o devuelven una función.

// 5.1. Función que toma otra función como parámetro
// (operacion: (Int, Int) -> Int) define un tipo de función que toma dos Int y devuelve un Int.
fun ejecutarOperacion(a: Int, b: Int, operacion: (Int, Int) -> Int): Int {
    return operacion(a, b)
}

/*
    val resultadoResta = ejecutarOperacion(10, 5) { x, y -> x - y }
    println("Resultado de la resta (lambda): $resultadoResta")
 */


// 5.2. Función que devuelve otra función
fun obtenerOperacion(tipo: String): (Int, Int) -> Int {
    return when (tipo) {
        "SUMA" -> { x, y -> x + y }
        "RESTA" -> { x, y -> x - y }
        else -> { x, y -> x * y }
    }
}

/*
    val operacionMultiplicar = obtenerOperacion("MULTIPLICAR")
    val resultadoMultiplicar = operacionMultiplicar(6, 7)
    println("Resultado de la multiplicación (función devuelta): $resultadoMultiplicar")

 */


// ---------------------------------------------------------------------------------
// SECCIÓN 6: FUNCIONES INLINE
// ---------------------------------------------------------------------------------

// La palabra clave 'inline' le pide al compilador que reemplace la llamada a la función
// con el cuerpo de la función en el sitio de la llamada. Esto reduce el overhead
// de las funciones de orden superior (lambdas) al evitar la creación de objetos de función.

inline fun medirTiempo(bloque: () -> Unit) {
    val inicio = System.currentTimeMillis()
    bloque() // Ejecuta la lambda
    val fin = System.currentTimeMillis()
    println("Tiempo de ejecución: ${fin - inicio} ms")
}

/*
   println("\n--- 6. FUNCIONES INLINE ---")
    medirTiempo {
        var suma = 0
        for (i in 1..100000) {
            suma += i
        }
        println("Suma de 1 a 100000 completada.")
    }

 */

// ---------------------------------------------------------------------------------
// SECCIÓN 7: FUNCIONES LOCALES
// ---------------------------------------------------------------------------------

// Funciones declaradas dentro de otra función. Solo son visibles dentro de la función contenedora.
fun calcularComplejo(base: Int, exponente: Int): Int {
    // Función local: solo existe dentro de calcularComplejo
    fun potencia(b: Int, e: Int): Int {
        var resultado = 1
        for (i in 1..e) {
            resultado *= b
        }
        return resultado
    }

    val resultadoPotencia = potencia(base, exponente)
    return resultadoPotencia + base
}

/*
    println("\n--- 7. FUNCIONES LOCALES ---")
    println("Cálculo complejo (2^3 + 2): ${calcularComplejo(2, 3)}") // 8 + 2 = 10

 */

// =================================================================================
// FUNCIÓN PRINCIPAL (main) - DEMOSTRACIÓN
// =================================================================================

fun main() {
    println("=====================================================================")
    println("  DEMOSTRACIÓN DE FUNCIONES EN KOTLIN")
    println("=====================================================================")

    // --- 1. SINTAXIS BÁSICA ---
    println("\n--- 1. SINTAXIS BÁSICA ---")
    println("Suma (normal): ${sumar(5, 3)}")
    saludar("Manu")
    println("Multiplicación (single-expression): ${multiplicar(4, 2)}")

    // --- 2. ARGUMENTOS ---
    println("\n--- 2. ARGUMENTOS ---")
    // Uso normal
    configurarVentana(1024, 768, "Mi App")
    // Omitiendo el último argumento por defecto
    configurarVentana(1280, 900)
    // Usando argumentos nombrados (se puede cambiar el orden)
    configurarVentana(titulo = "Reporte", alto = 500)

    // --- 3. FUNCIONES DE EXTENSIÓN ---
    println("\n--- 3. FUNCIONES DE EXTENSIÓN ---")
    val texto1 = "reconocer"
    val texto2 = "kotlin"
    println("'$texto1' es palíndromo: ${texto1.esPalindromo()}")
    println("'$texto2' es palíndromo: ${texto2.esPalindromo()}")

    val notas = listOf(8, 9, 7, 10)
    println("Promedio de notas: ${notas.promedio()}")

    // --- 4. FUNCIONES GENÉRICAS ---
    println("\n--- 4. FUNCIONES GENÉRICAS ---")
    val (b, a) = intercambiar(10, 20)
    println("Intercambio de Int: a=$a, b=$b")
    val (nombre2, nombre1) = intercambiar("Alice", "Bob")
    println("Intercambio de String: nombre1=$nombre1, nombre2=$nombre2")

    // --- 5. FUNCIONES DE ORDEN SUPERIOR ---
    println("\n--- 5. FUNCIONES DE ORDEN SUPERIOR ---")
    // Pasando una lambda directamente
    val resultadoResta = ejecutarOperacion(10, 5) { x, y -> x - y }
    println("Resultado de la resta (lambda): $resultadoResta")

    // Obteniendo y usando una función
    val operacionMultiplicar = obtenerOperacion("MULTIPLICAR")
    val resultadoMultiplicar = operacionMultiplicar(6, 7)
    println("Resultado de la multiplicación (función devuelta): $resultadoMultiplicar")

    // --- 6. FUNCIONES INLINE ---
    println("\n--- 6. FUNCIONES INLINE ---")
    medirTiempo {
        var suma = 0
        for (i in 1..100000) {
            suma += i
        }
        println("Suma de 1 a 100000 completada.")
    }

    // --- 7. FUNCIONES LOCALES ---
    println("\n--- 7. FUNCIONES LOCALES ---")
    println("Cálculo complejo (2^3 + 2): ${calcularComplejo(2, 3)}") // 8 + 2 = 10
}
