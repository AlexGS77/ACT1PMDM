package com.example.acteval1pmdm

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FormularioActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etMessage: EditText
    private lateinit var btnSend: Button
    private lateinit var tvConfirmation: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario)

        // Inicializar vistas
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etMessage = findViewById(R.id.etMessage)
        btnSend = findViewById(R.id.btnSend)
        tvConfirmation = findViewById(R.id.tvConfirmation)

        // Configurar listener del botón
        btnSend.setOnClickListener {
            enviarFormulario()
        }
    }

    private fun enviarFormulario() {
        // Obtener valores de los campos
        val nombre = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val mensaje = etMessage.text.toString().trim()

        // Validar campos
        if (!validarFormulario(nombre, email, mensaje)) {
            return
        }

        // Si todas las validaciones son correctas, mostrar confirmación
        mostrarConfirmacion(nombre, email, mensaje)
    }

    private fun validarFormulario(nombre: String, email: String, mensaje: String): Boolean {
        // Validar nombre no vacío
        if (nombre.isEmpty()) {
            etName.error = "El nombre es obligatorio"
            etName.requestFocus()
            Toast.makeText(this, "Por favor, ingresa tu nombre", Toast.LENGTH_SHORT).show()
            return false
        }

        // Validar email no vacío
        if (email.isEmpty()) {
            etEmail.error = "El correo es obligatorio"
            etEmail.requestFocus()
            Toast.makeText(this, "Por favor, ingresa tu correo", Toast.LENGTH_SHORT).show()
            return false
        }

        // Validar formato de email
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Formato de correo inválido"
            etEmail.requestFocus()
            Toast.makeText(this, "Por favor, ingresa un correo válido", Toast.LENGTH_SHORT).show()
            return false
        }

        // Validar mensaje no vacío
        if (mensaje.isEmpty()) {
            etMessage.error = "El mensaje es obligatorio"
            etMessage.requestFocus()
            Toast.makeText(this, "Por favor, escribe un mensaje", Toast.LENGTH_SHORT).show()
            return false
        }

        // Validar longitud mínima del mensaje
        if (mensaje.length < 10) {
            etMessage.error = "El mensaje debe tener al menos 10 caracteres"
            etMessage.requestFocus()
            Toast.makeText(this, "El mensaje es demasiado corto", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }

    private fun mostrarConfirmacion(nombre: String, email: String, mensaje: String) {
        // Limpiar campos
        etName.text.clear()
        etEmail.text.clear()
        etMessage.text.clear()

        // Mostrar mensaje de confirmación en TextView
        val confirmacionTexto = """
            ✓ Mensaje enviado correctamente
            
            Nombre: $nombre
            Email: $email
            Mensaje: $mensaje
        """.trimIndent()

        tvConfirmation.text = confirmacionTexto
        tvConfirmation.visibility = TextView.VISIBLE

        // También mostrar Toast
        Toast.makeText(
            this,
            "¡Gracias $nombre! Tu mensaje ha sido enviado",
            Toast.LENGTH_LONG
        ).show()
    }
}