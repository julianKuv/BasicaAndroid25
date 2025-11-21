fun EjerciciosFunciones() {
    println("=====================================================================")
    println("  10 EJERCICIOS DE FUNCIONES EN KOTLIN (ENUNCIADOS)")
    println("=====================================================================")

    // -----------------------------------------------------------------------------
    // EJERCICIO 1: Función Básica con Retorno
    // -----------------------------------------------------------------------------
    // Tarea: Define una función llamada 'calcularAreaCirculo' que tome un Double (radio) y devuelva el área (Double).
    // Usa la función para calcular el área de un círculo con radio 5.0.
    println("\n--- EJERCICIO 1 (Básica) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 2: Función de una Sola Expresión
    // -----------------------------------------------------------------------------
    // Tarea: Define una función de una sola expresión llamada 'esPar' que tome un Int y devuelva un Boolean.
    // Prueba la función con el número 10.
    println("\n--- EJERCICIO 2 (Una Expresión) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 3: Argumentos por Defecto
    // -----------------------------------------------------------------------------
    // Tarea: Define una función 'saludar' que tome 'nombre' (String) y 'mensaje' (String) con un valor por defecto de "Hola".
    // Llama a la función solo con el nombre "Ana".
    println("\n--- EJERCICIO 3 (Argumentos por Defecto) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 4: Argumentos Nombrados
    // -----------------------------------------------------------------------------
    // Tarea: Llama a la función 'saludar' del Ejercicio 3, pero invierte el orden de los argumentos usando argumentos nombrados:
    // Pasa el mensaje "Adiós" y el nombre "Luis".
    println("\n--- EJERCICIO 4 (Argumentos Nombrados) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 5: Función de Extensión
    // -----------------------------------------------------------------------------
    // Tarea: Define una función de extensión para String llamada 'contarVocales' que devuelva el número de vocales (Int) en el String.
    // Prueba la función con el String "programacion".
    println("\n--- EJERCICIO 5 (Función de Extensión) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 6: Función Genérica
    // -----------------------------------------------------------------------------
    // Tarea: Define una función genérica '<T> obtenerUltimoElemento' que tome una List<T> y devuelva el último elemento de tipo T.
    // Prueba la función con una lista de Strings.
    println("\n--- EJERCICIO 6 (Función Genérica) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 7: Función de Orden Superior (Pasar Lambda)
    // -----------------------------------------------------------------------------
    // Tarea: Define una función 'procesarLista' que tome una List<Int> y una lambda (Int) -> Int.
    // La función debe aplicar la lambda a cada elemento y devolver una nueva lista.
    // Usa la función para duplicar los números de la lista [1, 2, 3].
    println("\n--- EJERCICIO 7 (Orden Superior - Lambda) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 8: Función de Orden Superior (Retornar Función)
    // -----------------------------------------------------------------------------
    // Tarea: Define una función 'crearOperacion' que tome un String ("SUMA" o "RESTA") y devuelva una lambda (Int, Int) -> Int.
    // Usa la función para obtener la operación de suma y aplicarla a 5 y 3.
    println("\n--- EJERCICIO 8 (Orden Superior - Retorno) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 9: Función Local
    // -----------------------------------------------------------------------------
    // Tarea: Define una función 'validarUsuario' que contenga una función local 'esValido' para verificar si un String no está vacío.
    // 'validarUsuario' debe tomar un nombre y usar 'esValido' para imprimir si el nombre es válido.
    println("\n--- EJERCICIO 9 (Función Local) ---")
    // Tu código aquí:

    // -----------------------------------------------------------------------------
    // EJERCICIO 10: Función de Extensión y Null Safety
    // -----------------------------------------------------------------------------
    // Tarea: Define una función de extensión anulable para String? llamada 'longitudSegura' que devuelva la longitud (Int) o 0 si es nulo.
    // Prueba la función con un String nulo.
    println("\n--- EJERCICIO 10 (Extensión y Null Safety) ---")
    // Tu código aquí:
}
