// ModificadoresFunciones.kt

package com.ejemplo.kotlinmodificadores

import kotlinx.coroutines.*

/**
 * Ejemplo de modificadores de funciones en Kotlin, relevantes para el desarrollo en Android.
 *
 * Los modificadores de funciones controlan la visibilidad, el comportamiento en tiempo de ejecución
 * y la concurrencia de las funciones.
 */

// 1. Modificadores de Visibilidad (Visibility Modifiers)
// Por defecto, las funciones son 'public' (accesibles desde cualquier lugar).

// public: Accesible desde cualquier lugar (es el valor por defecto, se omite a menudo)
fun funcionPublica() {
    println("1. Función Pública: Accesible desde cualquier módulo.")
}

// internal: Accesible solo dentro del mismo módulo (por ejemplo, el módulo 'app' de Android)
internal fun funcionInterna() {
    println("2. Función Interna: Accesible solo dentro del mismo módulo.")
}

// protected: Accesible solo dentro de la clase y sus subclases (no aplica a funciones de nivel superior)
// private: Accesible solo dentro del archivo o la clase que la contiene
private fun funcionPrivada() {
    println("3. Función Privada: Accesible solo dentro de este archivo (ModificadoresFunciones.kt).")
}

// 2. Modificador 'inline'
// Sugiere al compilador que copie el cuerpo de la función en el lugar de la llamada.
// Esto reduce la sobrecarga de la llamada a función, útil para funciones pequeñas y lambdas.
inline fun ejecutarConLog(accion: () -> Unit) {
    println("4. Inline: Iniciando acción...")
    accion()
    println("4. Inline: Acción finalizada.")
}

// 3. Modificador 'infix'
// Permite llamar a la función usando la notación infija (sin punto ni paréntesis) con un solo parámetro.
// Debe ser una función miembro o de extensión.
infix fun Int.multiplicadoPor(otro: Int): Int {
    return this * otro
}

// 4. Modificador 'tailrec'
// Optimiza las funciones recursivas para evitar desbordamiento de pila (StackOverflowError).
// La última operación debe ser la llamada recursiva a sí misma.
tailrec fun factorial(n: Int, acumulador: Long = 1): Long {
    return if (n == 0) {
        acumulador
    } else {
        factorial(n - 1, acumulador * n)
    }
}

// 5. Modificador 'suspend' (Coroutines)
// Indica que la función es una "función de suspensión" que puede pausar y reanudar su ejecución.
// Es fundamental para el desarrollo asíncrono en Android (Coroutines).
suspend fun obtenerDatosDeRed(): String {
    // Simula una operación de red que toma tiempo
    delay(1000L) // 'delay' es una función de suspensión
    return "5. Suspend: Datos de red obtenidos después de 1 segundo."
}

// 6. Modificador 'operator'
// Sobrecarga un operador (como +, -, *, /, etc.) para una clase.
data class Punto(val x: Int, val y: Int) {
    operator fun plus(otro: Punto): Punto {
        return Punto(x + otro.x, y + otro.y)
    }
}

// Función principal para demostrar los ejemplos
fun main() = runBlocking {
    // Demostración de Visibilidad
    funcionPublica()
    funcionInterna()
    funcionPrivada() // Accesible porque estamos en el mismo archivo

    println("\n--- Demostración de 'inline' ---")
    ejecutarConLog {
        println("   -> Ejecutando la lambda dentro de la función inline.")
    }

    println("\n--- Demostración de 'infix' ---")
    val resultadoInfix = 5 multiplicadoPor 3
    println("6. Infix: 5 multiplicadoPor 3 = $resultadoInfix")

    println("\n--- Demostración de 'tailrec' ---")
    val resultadoFactorial = factorial(5)
    println("7. Tailrec: Factorial de 5 = $resultadoFactorial")

    println("\n--- Demostración de 'suspend' ---")
    // Lanzamos una coroutine para llamar a la función suspendida
    val job = launch {
        val datos = obtenerDatosDeRed()
        println(datos)
    }
    job.join() // Espera a que la coroutine termine

    println("\n--- Demostración de 'operator' ---")
    val p1 = Punto(1, 2)
    val p2 = Punto(3, 4)
    val p3 = p1 + p2 // Llama a la función 'operator fun plus'
    println("8. Operator: Punto(1, 2) + Punto(3, 4) = $p3")
}
