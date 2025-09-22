package com.example.usocontrolesv1

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat

class MainActivity : AppCompatActivity() {

    // Controles de la interfaz
    private lateinit var etMontoCuenta: EditText
    private lateinit var spinnerPropina: Spinner
    private lateinit var etNumeroPersonas: EditText
    private lateinit var btnCalcular: Button
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvTotalPagar: TextView
    private lateinit var tvPorPersona: TextView

    // Formato de moneda
    private val formatoMoneda = DecimalFormat("S/ #,##0.00")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inicializarControles()
        configurarSpinner()
        configurarEventos()
    }

    private fun inicializarControles() {
        etMontoCuenta = findViewById(R.id.etMontoCuenta)
        spinnerPropina = findViewById(R.id.spinnerPropina)
        etNumeroPersonas = findViewById(R.id.etNumeroPersonas)
        btnCalcular = findViewById(R.id.btnCalcular)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvTotalPagar = findViewById(R.id.tvTotalPagar)
        tvPorPersona = findViewById(R.id.tvPorPersona)
    }

    private fun configurarSpinner() {
        val porcentajes = arrayOf("5%", "10%", "15%", "20%", "25%")

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            porcentajes
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerPropina.adapter = adapter

        // Seleccionar 15% por defecto
        spinnerPropina.setSelection(2)
    }

    private fun configurarEventos() {
        btnCalcular.setOnClickListener {
            calcular()
        }
    }

    private fun calcular() {
        try {
            // Validar monto
            val montoTexto = etMontoCuenta.text.toString().trim()
            if (montoTexto.isEmpty()) {
                mostrarMensaje("Ingrese el monto de la cuenta")
                return
            }

            val monto = montoTexto.toDoubleOrNull()
            if (monto == null || monto <= 0) {
                mostrarMensaje("El monto debe ser mayor a 0")
                return
            }

            // Validar personas
            val personasTexto = etNumeroPersonas.text.toString().trim()
            if (personasTexto.isEmpty()) {
                mostrarMensaje("Ingrese el número de personas")
                return
            }

            val personas = personasTexto.toIntOrNull()
            if (personas == null || personas <= 0) {
                mostrarMensaje("El número de personas debe ser mayor a 0")
                return
            }

            // Obtener porcentaje
            val porcentajeTexto = spinnerPropina.selectedItem.toString()
            val porcentaje = porcentajeTexto.replace("%", "").toDouble() / 100

            // Calcular
            val propina = monto * porcentaje
            val total = monto + propina
            val porPersona = total / personas

            // Mostrar resultados
            tvMontoPropina.text = formatoMoneda.format(propina)
            tvTotalPagar.text = formatoMoneda.format(total)
            tvPorPersona.text = formatoMoneda.format(porPersona)

            mostrarMensaje("Cálculo realizado exitosamente")

        } catch (e: Exception) {
            mostrarMensaje("Error en el cálculo")
            limpiarResultados()
        }
    }

    private fun mostrarMensaje(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    private fun limpiarResultados() {
        tvMontoPropina.text = "S/ 0.00"
        tvTotalPagar.text = "S/ 0.00"
        tvPorPersona.text = "S/ 0.00"
    }
}