
package com.example.miaplicacion

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvRecuperar = findViewById<TextView>(R.id.tvRecuperar)
        val tvRegistrar = findViewById<TextView>(R.id.tvRegistrar)

        btnLogin.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Login Exitoso")
                .setMessage("¡Bienvenido!")
                .setPositiveButton("Aceptar", null)
                .show()
        }

        tvRecuperar.setOnClickListener {
            val intent = Intent(this, RecuperarClaveActivity::class.java)
            startActivity(intent)
        }

        tvRegistrar.setOnClickListener {
            val intent = Intent(this, RegistrarCuentaActivity::class.java)
            startActivity(intent)
        }
    }
}
