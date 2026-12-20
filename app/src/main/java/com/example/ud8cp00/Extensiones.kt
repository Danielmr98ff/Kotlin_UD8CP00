package com.example.ud8cp00

import android.widget.ImageView

fun ImageView.cargarPortada(portada: String) {
    val nombre = portada.substringBeforeLast('.')
    val id = resources.getIdentifier(nombre, "drawable", context.packageName)
    setImageResource(if (id != 0) id else android.R.drawable.ic_menu_gallery)
}
