package com.example.ud8cp00

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ud8cp00.databinding.ActivityEditBinding

class EditActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val b = ActivityEditBinding.inflate(layoutInflater)
        setContentView(b.root)

        val db = LibrosBD(this)
        val id = intent.getLongExtra("id", -1)
        val libro = db.getById(id) ?: run { finish(); return }

        b.imgPortada.cargarPortada(libro.portada)
        b.etTitulo.setText(libro.titulo)

        b.btnCambiar.setOnClickListener {
            val nuevo = b.etTitulo.text.toString().trim()
            if (nuevo.isEmpty()) b.etTitulo.error = "El título no puede estar vacío"
            else { db.updateTitulo(id, nuevo); finish() }
        }
        b.btnCancelar.setOnClickListener { finish() }
    }
}