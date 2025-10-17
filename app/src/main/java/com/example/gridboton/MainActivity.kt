package com.example.gridboton


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val botones = listOf(
            findViewById<Button>(R.id.btn1),
            findViewById<Button>(R.id.btn2),
            findViewById<Button>(R.id.btn3),
            findViewById<Button>(R.id.btn4),
            findViewById<Button>(R.id.btn5),
            findViewById<Button>(R.id.btn6),
            findViewById<Button>(R.id.btn7),
            findViewById<Button>(R.id.btn8),
            findViewById<Button>(R.id.btn9),
            findViewById<Button>(R.id.btn10),
            findViewById<Button>(R.id.btn11),
            findViewById<Button>(R.id.btn12)
        )

        // Recorremos todos los botones y obtenemos su posición (index) y el botón mismo (boton)
        for ((index, boton) in botones.withIndex()) {
            boton.setOnClickListener {
        // Asignamos una acción que se ejecutará cuando el botón sea presionado

                Toast.makeText(this, " Clic al Botón ${index + 1}", Toast.LENGTH_SHORT)
                    .show()
  // Mostramos un mensaje Toast indicando qué botón fue presionado
// ${index + 1} muestra el número del botón (ya que el índice inicia en 0 como en un array)

            }
             }
             }
             }




