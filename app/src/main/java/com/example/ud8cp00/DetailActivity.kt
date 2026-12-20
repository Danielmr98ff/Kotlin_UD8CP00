package com.example.ud8cp00

import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import com.example.ud8cp00.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val b = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(b.root)

        val libro = LibrosBD(this).getById(intent.getLongExtra("id", -1)) ?: run {
            finish(); return
        }
        b.tvTitulo.text = libro.titulo
        b.tvSinopsis.text = libro.sinopsis
        b.tvAnio.text = "Año: ${libro.anio}"
        b.tvGenero.text = libro.genero
        b.tvAutor.text = "Autor: ${libro.autor}"
        b.imgPortada.cargarPortada(libro.portada)
    }
}

