package com.uteq.software.interfazdeusuario

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    private lateinit var txtNombres: TextInputEditText
    private lateinit var txtApellidos: TextInputEditText
    private lateinit var txtCorreo: TextInputEditText
    private lateinit var txtTelefono: TextInputEditText
    private lateinit var txtFecha: TextInputEditText
    private lateinit var txtDocumento: TextInputEditText

    private lateinit var radioGenero: RadioGroup

    private lateinit var btnGuardar: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        txtNombres = findViewById(R.id.txtNombres)
        txtApellidos = findViewById(R.id.txtApellidos)
        txtCorreo = findViewById(R.id.txtCorreo)
        txtTelefono = findViewById(R.id.txtTelefono)
        txtFecha = findViewById(R.id.txtFecha)
        txtDocumento = findViewById(R.id.txtDocumento)

        radioGenero = findViewById(R.id.radioGenero)

        btnGuardar = findViewById(R.id.btnGuardar)

        // FECHA
        txtFecha.setOnClickListener {

            val calendario = Calendar.getInstance()

            val year = calendario.get(Calendar.YEAR)
            val month = calendario.get(Calendar.MONTH)
            val day = calendario.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->

                    val fecha =
                        "$selectedDay/${selectedMonth + 1}/$selectedYear"

                    txtFecha.setText(fecha)

                },
                year,
                month,
                day
            )

            datePickerDialog.show()
        }

        // BOTON
        btnGuardar.setOnClickListener {

            guardarDatos()
        }
    }

    private fun guardarDatos() {

        val nombres = txtNombres.text.toString().trim()
        val apellidos = txtApellidos.text.toString().trim()
        val correo = txtCorreo.text.toString().trim()
        val telefono = txtTelefono.text.toString().trim()
        val fecha = txtFecha.text.toString().trim()
        val documento = txtDocumento.text.toString().trim()

        if (
            nombres.isEmpty() ||
            apellidos.isEmpty() ||
            correo.isEmpty() ||
            telefono.isEmpty() ||
            fecha.isEmpty() ||
            documento.isEmpty()
        ) {

            Toast.makeText(
                this,
                "Complete todos los campos",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {

            txtCorreo.error = "Correo inválido"

            return
        }

        var genero = ""

        when (radioGenero.checkedRadioButtonId) {

            R.id.rbMasculino -> {
                genero = "Masculino"
            }

            R.id.rbFemenino -> {
                genero = "Femenino"
            }

            R.id.rbOtro -> {
                genero = "Otro"
            }
        }

        val intent = Intent(
            this,
            ResultadoActivity::class.java
        )

        intent.putExtra("nombres", nombres)
        intent.putExtra("apellidos", apellidos)
        intent.putExtra("correo", correo)
        intent.putExtra("telefono", telefono)
        intent.putExtra("fecha", fecha)
        intent.putExtra("documento", documento)
        intent.putExtra("genero", genero)

        startActivity(intent)
    }
}