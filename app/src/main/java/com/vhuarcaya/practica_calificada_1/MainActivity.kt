package com.vhuarcaya.practica_calificada_1
// import java.util.GregorianCalendar;//
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnVerificador = findViewById<Button>(R.id.btnVerificador)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnVerificador.setOnClickListener {

            val calendario = Calendar.getInstance()
            val anio = calendario.get(Calendar.YEAR)

            val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val fechaTexto = formato.format(calendario.time)




            //fun esAnioBisiesto(anio: Int): Boolean { return (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0) }//
            //Guiandome //

            val esBisiesto = (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)

            var mensajeBisiesto = "Hola, el año $anio NO es un año bisiesto."
            if (esBisiesto) {
                mensajeBisiesto = "Hola, el año $anio SÍ es un año bisiesto."
            }

            tvResultado.text = "Fecha actual: $fechaTexto\n$mensajeBisiesto"
        }
    }
}