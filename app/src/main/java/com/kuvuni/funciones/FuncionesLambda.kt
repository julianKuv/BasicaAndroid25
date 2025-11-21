package Ejemplos

/*
    Una expresión lambda es una función que no tiene nombre. La tratas como un valor, lo que significa que puedes:

    Guardarla en una variable.
    Pasarla como argumento a otra función.
    Hacer que una función la devuelva.

    La sintaxis básica es: { parámetros -> cuerpo }
 */

// 1. Guardar una lambda en una variable
// -----------------------------------------------------------------
// Esta lambda toma dos enteros (a, b) y devuelve su suma.
// El tipo de la variable es (Int, Int) -> Int, que significa:
// "una función que recibe dos Int y devuelve un Int".
val sumar: (Int, Int) -> Int = { a, b -> a + b }

// Esta lambda toma un String y devuelve su longitud.
// Usa 'it' porque solo tiene un parámetro.
val obtenerLongitud: (String) -> Int = { it.length }


// 2. Pasar una lambda como argumento a una función
// -----------------------------------------------------------------
// 'operar' es una función de orden superior porque recibe otra función como parámetro.
// El parámetro 'operacion' es una lambda del tipo (Int, Int) -> Int.
fun operar(x: Int, y: Int, operacion: (Int, Int) -> Int): Int {
    return operacion(x, y)
}


// 3. Uso de lambdas con colecciones (el caso más común)
// -----------------------------------------------------------------
val numeros = listOf(1, 2, 3, 4, 5, 6)


fun main() {
    println("--- 1. Usando lambdas guardadas en variables ---")
    // Llamamos a la lambda 'sumar' como si fuera una función normal.
    val resultadoSuma = sumar(10, 5)
    println("Resultado de la lambda 'sumar': $resultadoSuma") // Imprime 15

    val longitud = obtenerLongitud("Hola Kotlin")
    println("Longitud de la cadena: $longitud") // Imprime 11

    println("\n--- 2. Pasando lambdas a una función de orden superior ---")
    // Pasamos la lambda 'sumar' a la función 'operar'.
    val resultado1 = operar(20, 10, sumar)
    println("Usando 'operar' con la lambda 'sumar': $resultado1") // Imprime 30

    // También podemos definir la lambda directamente en la llamada a la función.
    // Esta lambda multiplica los dos números.
    val resultado2 = operar(20, 10, { a, b -> a * b })
    println("Usando 'operar' con una lambda de multiplicación: $resultado2") // Imprime 200

    // Si la lambda es el último argumento, se puede poner fuera de los paréntesis (trailing lambda).
    val resultado3 = operar(20, 10) { a, b -> a - b }
    println("Usando 'operar' con una trailing lambda de resta: $resultado3") // Imprime 10

    println("\n--- 3. Lambdas con funciones de colecciones ---")
    // a) .forEach: Ejecuta una acción para cada elemento.
    print("forEach: ")
    numeros.forEach { print("$it ") } // 'it' es cada elemento de la lista
    println() // Salto de línea

    // b) .map: Transforma cada elemento en un nuevo valor.
    val cuadrados = numeros.map { it * it }
    println("map (cuadrados): $cuadrados") // Imprime [1, 4, 9, 16, 25, 36]

    // c) .filter: Crea una nueva lista con los elementos que cumplen una condición.
    val pares = numeros.filter { it % 2 == 0 }
    println("filter (pares): $pares") // Imprime [2, 4, 6]

    // d) .count: Cuenta cuántos elementos cumplen la condición.
    val mayoresQueTres = numeros.count { it > 3 }
    println("count (mayores que 3): $mayoresQueTres") // Imprime 3

    // Combinando operaciones: Obtener el cuadrado de los números impares.
    val cuadradosDeImpares = numeros
        .filter { it % 2 != 0 } // Primero filtramos: [1, 3, 5]
        .map { it * it }       // Luego transformamos: [1, 9, 25]
    println("Cuadrados de los números impares: $cuadradosDeImpares")
}


