package com.uteq.software.interfazdeusuario

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultadoActivity : AppCompatActivity() {

    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_resultado)

        txtResultado = findViewById(R.id.txtResultado)

        val datos = """
            Nombres: ${intent.getStringExtra("nombres")}
            
            Apellidos: ${intent.getStringExtra("apellidos")}
            
            Correo: ${intent.getStringExtra("correo")}
            
            Teléfono: ${intent.getStringExtra("telefono")}
            
            Fecha de nacimiento: ${intent.getStringExtra("fecha")}
            
            Documento: ${intent.getStringExtra("documento")}
            
            Género: ${intent.getStringExtra("genero")}
        """.trimIndent()

        txtResultado.text = datos
    }
}