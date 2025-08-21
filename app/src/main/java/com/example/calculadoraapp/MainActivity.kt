package com.example.calculadoraapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val edtNum1 = findViewById<EditText>(R.id.edt_num1)
        val edtNum2 = findViewById<EditText>(R.id.edt_num2)
        val btnSomar = findViewById<Button>(R.id.btnSomar)
        val btnSubtrair = findViewById<Button>(R.id.btnSubtrair)
        val btnMultiplicar = findViewById<Button>(R.id.btnMultiplicar)
        val btnDividir = findViewById<Button>(R.id.btnDividir)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        btnSomar.setOnClickListener {
            val valor1 = edtNum1.text.toString().toInt()
            val valor2 = edtNum2.text.toString().toInt()
            val resultadoSoma: Int = valor1 + valor2
            txtResultado.text = "O resultado é $resultadoSoma"
        }

        btnSubtrair.setOnClickListener {
            val valor1 = edtNum1.text.toString().toInt()
            val valor2 = edtNum2.text.toString().toInt()
            val resultadoSubtrair: Int = valor1 - valor2
            txtResultado.text = "O resultado é $resultadoSubtrair"
        }

        btnMultiplicar.setOnClickListener {
            val valor1 = edtNum1.text.toString().toInt()
            val valor2 = edtNum2.text.toString().toInt()
            val resultadoMultiplicar: Int = valor1 * valor2
            txtResultado.text = "O resultado é $resultadoMultiplicar"
        }

        btnDividir.setOnClickListener {
            val valor1 = edtNum1.text.toString().toInt()
            val valor2 = edtNum2.text.toString().toInt()
            val resultadoDividir: Int = valor1 / valor2
            txtResultado.text = "O resultado é $resultadoDividir"
        }

    }
}