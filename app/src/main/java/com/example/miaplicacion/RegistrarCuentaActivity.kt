
package com.example.miaplicacion

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog

class RegistrarCuentaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activityregistrarcuenta)

        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        btnRegistrar.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Registro Exitoso")
                .setMessage("¡Su cuenta ha sido creada!")
                .setPositiveButton("Aceptar") { _, _ ->
                    finish()
                }
                .show()
        }
    }
}
