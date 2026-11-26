package com.example.dispositivos

import android.os.Bundle
import android.widget.GridView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LibrosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_libros)
        val libros = listOf(
            Libro("Orgullo y prejuicio", "Jane Austen", R.drawable.portada_orgullo),
            Libro("Bajo la misma estrella", "John Green", R.drawable.portada_estrella),
            Libro("Los juegos del hambre", "Suzanne Collins", R.drawable.portada_juegos_hambre),
            Libro("Percy Jackson y el ladrón del rayo", "Rick Riordan", R.drawable.portada_percy),
            Libro("Guía del autoestopista galáctico", "Douglas Adams", R.drawable.portada_autoestopista),
            Libro("Diario de Greg", "Jeff Kinney", R.drawable.portada_greg)
        )
        findViewById<GridView>(R.id.gvLibros).adapter = LibroAdapter(this, libros)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}