package com.example.dispositivos

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val adaptador = DispositivoAdapter(this, Catalogo.dispositivos)
        val lv = findViewById<ListView>(R.id.lvDispositivos)
        lv.adapter = adaptador
        lv.setOnItemClickListener { _, _, position, _ ->
            val d = adaptador.getItem(position)
            val intent = Intent(this, DetalleActivity::class.java).apply {
                putExtra(DetalleActivity.EXTRA_NOMBRE, d.nombre)
                putExtra(DetalleActivity.EXTRA_DESCRIPCION, d.descripcion)
                putExtra(DetalleActivity.EXTRA_ICONO, d.icono)
            }
            startActivity(intent)
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}