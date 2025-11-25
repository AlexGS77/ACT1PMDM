package com.example.acteval1pmdm

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class PresentationActivity : AppCompatActivity() {

    private lateinit var btnGoToForm: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_presentacion)

        // Inicializar vistas
        btnGoToForm = findViewById(R.id.btnGoToForm)

        // Configurar listener del botón
        btnGoToForm.setOnClickListener {
            // Intent explícito para navegar a FormularioActivity
            val intent = Intent(this, FormularioActivity::class.java)
            startActivity(intent)
        }
    }
}