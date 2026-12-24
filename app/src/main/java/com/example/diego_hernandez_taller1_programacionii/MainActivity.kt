package com.example.diego_hernandez_taller1_programacionii
import modelosMesa.*

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.widget.EditText
import android.widget.Switch
import androidx.core.widget.doAfterTextChanged
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    val item1 = ItemMenu("Pastel de Choclo", 12000)
    val item2 = ItemMenu("Cazuela", 10000)
    lateinit var switchPropina: Switch

    var mesa = CuentaMesa(1)

    lateinit var etItem1Cant: EditText
    lateinit var etItem2Cant: EditText

    lateinit var tvItem1Subtotal: TextView
    lateinit var tvItem2Subtotal: TextView
    lateinit var tvComidaValue: TextView
    lateinit var tvPropinaValue: TextView
    lateinit var tvTotalValue: TextView

    val formatoMoneda: NumberFormat = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"))


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        switchPropina = findViewById(R.id.sPropina)
        etItem1Cant = findViewById(R.id.etItem1CantValue)
        etItem2Cant = findViewById(R.id.etItem2CantValue)
        tvItem1Subtotal = findViewById(R.id.tvItem1Subtotal)
        tvItem2Subtotal = findViewById(R.id.tvItem2Subtotal)
        tvComidaValue = findViewById(R.id.tvComidaValue)
        tvPropinaValue = findViewById(R.id.tvPropinaValue)
        tvTotalValue = findViewById(R.id.tvTotalValue)

        mesa.apply {
            agregarItem(item1, 0)
            agregarItem(item2, 0)
            aceptaPropina = switchPropina.isChecked
        }

        etItem1Cant.doAfterTextChanged { actualizarPedido() }
        etItem2Cant.doAfterTextChanged { actualizarPedido() }

        switchPropina.setOnCheckedChangeListener {
            _, aceptaPropina ->
            mesa.aceptaPropina = aceptaPropina

            actualizarTotales()
        }
    }

    fun actualizarPedido() {
        val cantidadItem1 = etItem1Cant.text.toString().toIntOrNull() ?: 0
        val cantidadItem2 = etItem2Cant.text.toString().toIntOrNull() ?: 0

        mesa.actualizarCantidad(item1, cantidadItem1)
        mesa.actualizarCantidad(item2, cantidadItem2)

        tvItem1Subtotal.text = formatoMoneda.format(mesa.calcularSubtotal(item1))
        tvItem2Subtotal.text = formatoMoneda.format(mesa.calcularSubtotal(item2))

        actualizarTotales()
    }

    fun actualizarTotales() {
        val totalComida = mesa.calcularTotalSinPropina()
        val propina = mesa.calcularPropina()
        val totalFinal = mesa.calcularTotalConPropina()

        tvComidaValue.text = formatoMoneda.format(totalComida)
        tvPropinaValue.text = formatoMoneda.format(propina)
        tvTotalValue.text = formatoMoneda.format(totalFinal)
    }
}