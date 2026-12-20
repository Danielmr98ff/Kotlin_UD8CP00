package com.example.ud8cp00

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ud8cp00.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: LibrosBD
    private lateinit var adapter: LibrosAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = LibrosBD(this)

        adapter = LibrosAdapter(
            onClick = { libro ->
                startActivity(Intent(this, DetailActivity::class.java).putExtra("id", libro.id))
            },
            onMenu = { libro, anchor -> mostrarMenu(libro, anchor) }
        )
        binding.recycler.layoutManager = LinearLayoutManager(this)
        binding.recycler.adapter = adapter

        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = false
            override fun onQueryTextChange(newText: String?): Boolean {
                adapter.filtrar(newText.orEmpty())
                return true
            }
        })

        binding.swipeRefresh.setOnRefreshListener {
            cargarLibros()
            binding.swipeRefresh.isRefreshing = false
        }

        cargarLibros()
    }

    override fun onResume() {
        super.onResume()
        cargarLibros()
    }

    private fun cargarLibros() {
        adapter.setData(db.getAll())
    }

    private fun mostrarMenu(libro: Libro, anchor: View) {
        PopupMenu(this, anchor).apply {
            menu.add(libro.titulo).isEnabled = false
            val eliminar = menu.add("Eliminar")
            val editar = menu.add("Editar")
            setOnMenuItemClickListener { item ->
                when (item) {
                    eliminar -> confirmarBorrado(libro)
                    editar -> startActivity(
                        Intent(this@MainActivity, EditActivity::class.java).putExtra("id", libro.id)
                    )
                }
                true
            }
            show()
        }
    }

    private fun confirmarBorrado(libro: Libro) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar ${libro.titulo}")
            .setMessage("¿Estás seguro de que quieres eliminar ${libro.titulo}?")
            .setNegativeButton("CERRAR", null)
            .setPositiveButton("ACEPTAR") { _, _ ->
                db.delete(libro.id)
                cargarLibros()
                Snackbar.make(binding.root, "Eliminado ${libro.titulo}", Snackbar.LENGTH_SHORT).show()
            }
            .show()
    }
}
