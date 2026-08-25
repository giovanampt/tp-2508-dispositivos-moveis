package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtTitulo = findViewById<EditText>(R.id.edt_tituto)
        val edtAutor = findViewById<EditText>(R.id.edt_autor)
        val btnSalvar = findViewById<Button>(R.id.btn_salvar)
        val fabAvanca = findViewById<FloatingActionButton>(R.id.fab_avanca)
        var titulo :String =""
        var autor :String =""
        btnSalvar.setOnClickListener {
            titulo = edtTitulo.text.toString()
            edtTitulo.text.clear()
            autor = edtAutor.text.toString()
            edtAutor.text.clear()
            Toast.makeText(this, "Livro Cadastrado!", Toast.LENGTH_SHORT).show()
        }
        fabAvanca.setOnClickListener {
            val intent = Intent(this, UsuarioActivity::class.java)
            intent.putExtra("titulo", titulo)
            intent.putExtra("autor", autor)
            startActivity(intent) }
        }
    }
