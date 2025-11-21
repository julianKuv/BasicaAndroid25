package com.kuvuni.funciones

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * La actividad principal de la aplicación.
 */
class MainActivity : AppCompatActivity() {
    /**
     * Se llama cuando se crea la actividad.
     *
     * @param savedInstanceState Si la actividad se reinicia después de haber sido cerrada,
     * este Bundle contiene los datos que suministró más recientemente en
     * onSaveInstanceState(Bundle). De lo contrario, es nulo.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Habilita la visualización de borde a borde para una experiencia de usuario inmersiva.
        enableEdgeToEdge()
        // Establece el diseño de la interfaz de usuario para esta actividad.
        setContentView(R.layout.activity_main)
        // Agrega un detector para manejar las inserciones de la ventana del sistema (como las barras de estado y de navegación).
        /* ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
             // Obtiene las inserciones de las barras del sistema.
             val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
             // Aplica el relleno a la vista para evitar que el contenido se superponga con las barras del sistema.
             v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
             // Devuelve las inserciones para que las consuman otras vistas.
             insets
         }*/

        val textLabel = findViewById<TextView>(R.id.textLabel)
        textLabel.text = "FUNCIONES"
        val inputText = findViewById<EditText>(R.id.editText)
        val miBoton = findViewById<Button>(R.id.button)
        val resultado = findViewById<TextView>(R.id.textResultado)
        miBoton.setOnClickListener {
            resultado.text = calcularSuma(5.0, 5.0).toString() ?: "Error"
            resultado.text = retornarTexto()
            resultado.text = retornarAleatorio(inputText.text.toString().toInt())
            main()
        }
  }

    fun calcularSuma(numero: Double, numero2: Double): Double {
        return 5.0
    }

    fun retornarAleatorio(cantidad : Int): String {
        val list = List(cantidad){(1..1000).random()}
        return list.joinToString("\n")


    }
}

fun retornarTexto(): String {
    return "El patito está aprendiendo Kotlin"
}

