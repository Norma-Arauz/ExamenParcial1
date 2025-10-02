package com.example.calculadorsalario

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var name: EditText //lateinit es una propiedad para una varibale no nula
    private lateinit var salary: EditText
    private lateinit var btnCalcul: Button
    private lateinit var btnlimpiar: Button
    private lateinit var btnExit: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //Asigno los id de los elementos del xml
        name = findViewById(R.id.name)
        salary = findViewById(R.id.salary)
        btnCalcul = findViewById(R.id.btnCalcul)
        btnlimpiar = findViewById(R.id.btnlimpiar)
        btnExit = findViewById(R.id.btnExit)

        //Calculo de los valores solicitados
        btnCalcul.setOnClickListener {
            val nombre = name.text.toString()
            val salarioC = salary.text.toString().trim()

            //Validacion de que los textviews no esten vacios
            if(nombre.isEmpty() || salarioC.isEmpty()){
                Toast.makeText(this, "Por FAvor, ingrese todos los datos ", Toast.LENGTH_SHORT).show()
            }else{
                val salario = salarioC.toDouble()
                val inss = salario * 0.03 //considerando que el inss toma el 3% del salario
                val ir = salario * 0.07 //considerando que el ir sea del 7%
                val totalD = inss + ir
                val salNeto = salario - totalD //Salario neto

                //Los datos los presento en la pantalla de resultAvtivity
                val intent = Intent(this, ResultActivity::class.java).apply {
                    putExtra("nombre", nombre)
                    putExtra("salario", salario)
                    putExtra("inss", inss)
                    putExtra("ir", ir)
                    putExtra("total", totalD)
                    putExtra("neto", salNeto)
                }
            }

            //Evento del boton de Limpiar para calcular un nuevo salario
            btnlimpiar.setOnClickListener {
                name.text.clear()
                salary.text.clear()
            }

            //Evento del boton salir
            btnExit.setOnClickListener {
                finishAffinity()
            }
        }
    }
}