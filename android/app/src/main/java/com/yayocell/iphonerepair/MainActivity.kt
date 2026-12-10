package com.yayocell.iphonerepair

import android.app.Activity
import android.os.Bundle
import android.text.InputFilter
import android.text.InputType
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = 22
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            setBackgroundColor(0xFF101827.toInt())
        }
        fun label(text: String, size: Float, color: Int = 0xFFFFFFFF.toInt()): TextView =
            TextView(this).apply { this.text = text; textSize = size; setTextColor(color); setPadding(0, 10, 0, 10) }

        layout.addView(label("iPhone Repair Tool", 25f))
        layout.addView(label("Asistente de diagnóstico para técnicos", 14f, 0xFFB8C5D8.toInt()))
        layout.addView(label("Restore Nearby de Apple", 18f))
        layout.addView(label("Introduce aquí el código de 6 dígitos para anotarlo durante el procedimiento. Esta app NO se conecta al protocolo privado de Apple ni puede sustituir un iPhone/iPad compatible.", 14f, 0xFFE5E7EB.toInt()))

        val code = EditText(this).apply {
            hint = "Código de 6 dígitos"
            inputType = InputType.TYPE_CLASS_NUMBER
            filters = arrayOf(InputFilter.LengthFilter(6))
            textSize = 20f
            gravity = Gravity.CENTER
            setSingleLine(true)
        }
        layout.addView(code)
        val result = label("", 14f, 0xFF93C5FD.toInt())
        layout.addView(result)
        layout.addView(Button(this).apply {
            text = "Validar formato del código"
            setOnClickListener {
                result.text = if (code.text.length == 6) "Formato correcto. Recuerda: el código solo comparte Wi-Fi con el segundo dispositivo Apple." else "El código debe tener exactamente 6 dígitos."
            }
        })
        layout.addView(label("Funciones incluidas", 18f))
        layout.addView(label("• Guía de Recovery y DFU\n• Lista de comprobación antes de restaurar\n• Registro manual de códigos y notas\n• Guía de errores comunes\n\nPara restaurar por USB utiliza la aplicación Windows del paquete.", 14f, 0xFFE5E7EB.toInt()))
        layout.addView(label("No elimina Bloqueo de activación, PIN ni cuentas. Usa estas herramientas solo con autorización del propietario.", 12f, 0xFFFBBF24.toInt()))
        setContentView(ScrollView(this).apply { addView(layout) })
    }
}
