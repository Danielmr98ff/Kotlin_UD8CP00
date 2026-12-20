package com.example.ud8cp00

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.ud8cp00.databinding.ItemLibroBinding

class LibrosAdapter(
    private val onClick: (Libro) -> Unit,
    private val onMenu: (Libro, View) -> Unit
) : ListAdapter<Libro, LibrosAdapter.VH>(Diff) {

    private var completa: List<Libro> = emptyList()
    private var consulta = ""

    fun setData(libros: List<Libro>) {
        completa = libros
        filtrar(consulta)
    }

    fun filtrar(texto: String) {
        consulta = texto.trim()
        super.submitList(
            if (consulta.isEmpty()) completa
            else completa.filter {
                it.titulo.contains(consulta, true) || it.autor.contains(consulta, true)
            }
        )
    }

    inner class VH(val b: ItemLibroBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemLibroBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val libro = getItem(position)
        with(holder.b) {
            tvTitulo.text = libro.titulo
            tvAutor.text = libro.autor
            tvAnio.text = libro.anio.toString()
            imgPortada.cargarPortada(libro.portada)
            root.setOnClickListener { onClick(libro) }
            root.setOnLongClickListener { onMenu(libro, root); true }
            btnMenu.setOnClickListener { onMenu(libro, btnMenu) }
        }
    }

    object Diff : DiffUtil.ItemCallback<Libro>() {
        override fun areItemsTheSame(a: Libro, b: Libro) = a.id == b.id
        override fun areContentsTheSame(a: Libro, b: Libro) = a == b
    }
}
