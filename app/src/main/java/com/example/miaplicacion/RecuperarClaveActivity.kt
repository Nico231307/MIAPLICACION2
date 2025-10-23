
package com.example.miaplicacion

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog

class RecuperarClaveActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activityrecuperarclave)

        val btnRecuperar = findViewById<Button>(R.id.btnRecuperar)

        btnRecuperar.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Correo Enviado")
                .setMessage("Se ha enviado un correo para recuperar su clave.")
                .setPositiveButton("Aceptar") { _, _ ->
                    finish()
                }
                .show()
        }
    }
}
