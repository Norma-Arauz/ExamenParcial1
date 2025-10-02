package com.example.calculadorsalario

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

//La presente clase se encarga de mostrar en
//otra pantalla los resultados calculos en el main
class ResultActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.result_activity)

        //Asignacion de los id de los Textviews que mostraran la info
        val vName: TextView = findViewById(R.id.vName)
        val vSalario: TextView = findViewById(R.id.vSal)
        val vInss: TextView = findViewById(R.id.vInss)
        val vIr: TextView = findViewById(R.id.vIr)
        val vTotal: TextView = findViewById(R.id.vTotal)
        val vNeto: TextView = findViewById(R.id.vNet)
        val btnVolver: Button = findViewById(R.id.btnBack )

        //Recepcion de los resultados
        val nombre =  intent.getStringExtra("nombre")
        val salario = intent.getDoubleExtra("salario",0.0)
        val inss = intent.getDoubleExtra("inss",0.0)
        val ir = intent.getDoubleExtra("ir",0.0)
        val total = intent.getDoubleExtra("total",0.0)
        val neto = intent.getDoubleExtra("neto",0.0)

        //Mostrar datos
        vName.text = "$nombre"
        vSalario.text = "$salario"
        vInss.text = "$inss"
        vIr.text = "$ir"
        vTotal.text = "$total"
        vNeto.text ="$neto"

        //Boton de retorno
        btnVolver.setOnClickListener {
            finish()
        }
    }
}