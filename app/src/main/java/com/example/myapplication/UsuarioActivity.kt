package com.example.myapplication

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class UsuarioActivity : AppCompatActivity(R.layout.activity_usuario) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val txvtitulo = findViewById<TextView>(R.id.txv_titulo)
        val txvautor = findViewById<TextView>(R.id.txv_autor)
        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_volta)
        val Titulo = intent.getStringExtra("titulo")
            txvtitulo.setText("Títuto: $Titulo")
        val Autor = intent.getStringExtra("autor")
        txvautor.setText("Autor: $Autor")
        fabVolta.setOnClickListener {
            finish()
        }
    }
}