package com.example.acteval1pmdm

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnGoToPresentation: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar vistas
        btnGoToPresentation = findViewById(R.id.btnGoToPresentation)

        // Configurar listener del botón
        btnGoToPresentation.setOnClickListener {
            // Intento explícito para navegar a PresentationActivity
            val intent = Intent(this, PresentationActivity::class.java)
            startActivity(intent)
        }
    }
}