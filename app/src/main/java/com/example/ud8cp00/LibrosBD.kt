package com.example.ud8cp00

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class LibrosBD(context: Context) : SQLiteOpenHelper(context, "libros.db", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""CREATE TABLE libros (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            titulo TEXT NOT NULL, autor TEXT NOT NULL, anio INTEGER,
            genero TEXT, isbn TEXT, sinopsis TEXT, portada TEXT)""")

        val datos = listOf(
            Libro(0, "1984", "George Orwell", 1949, "Novela distópica", "9780451524935",
                "Una sociedad vigilada donde el pensamiento es un delito.", "a1984.jpg"),
            Libro(0, "Cien años de soledad", "Gabriel García Márquez", 1967, "Realismo mágico", "9780307474728",
                "La saga de la familia Buendía en el mítico Macondo.", "cien_anos_de_soledad.jpg"),
            Libro(0, "El código Da Vinci", "Dan Brown", 2003, "Thriller", "9780385504201",
                "Un enigma oculto en las obras de Leonardo da Vinci.", "codigo_da_vinci.jpg"),
            Libro(0, "Crónica del pájaro que da vuelta al mundo", "Antonio Orlando Rodríguez", 2006, "Novela", "",
                "Una historia sobre la memoria y los desencuentros familiares.", "cronica_del_pajaro.jpg"),
            Libro(0, "Crónica de una muerte anunciada", "Gabriel García Márquez", 1981, "Novela", "9781400034724",
                "Un asesinato que todo el pueblo sabía que iba a ocurrir.", "cronica_muerte_anunciada.jpg"),
            Libro(0, "Cumbres borrascosas", "Emily Brontë", 1847, "Novela gótica", "9780141439556",
                "Una historia de amor y venganza en los páramos de Yorkshire.", "cumbres_borrascosas.jpg"),
            Libro(0, "Don Quijote de la Mancha", "Miguel de Cervantes", 1605, "Novela", "9788420412146",
                "Las aventuras del hidalgo que pierde la cordura por leer libros de caballería.", "don_quijote_de_la_mancha.jpg"),
            Libro(0, "El hobbit", "J. R. R. Tolkien", 1937, "Fantasía", "9780618260300",
                "Bilbo Bolsón emprende un viaje inesperado hacia la Montaña Solitaria.", "el_hobbit.jpg"),
            Libro(0, "El nombre del viento", "Patrick Rothfuss", 2007, "Fantasía", "9780756404741",
                "La historia de Kvothe, el mago que se convirtió en leyenda.", "el_nombre_del_viento.jpg"),
            Libro(0, "El principito", "Antoine de Saint-Exupéry", 1943, "Fábula", "9780156012195",
                "Un viaje por los astros que revela lo esencial de la vida.", "el_principito.jpg"),
            Libro(0, "Fahrenheit 451", "Ray Bradbury", 1953, "Novela distópica", "9781451673319",
                "Un bombero que quema libros empieza a cuestionar su mundo.", "fahrenheit_451.jpg"),
            Libro(0, "El gran Gatsby", "F. Scott Fitzgerald", 1925, "Novela", "9780743273565",
                "El sueño americano y la ilusión de una vida perfecta.", "gran_gatsby.jpg"),
            Libro(0, "Harry Potter y la piedra filosofal", "J. K. Rowling", 1997, "Fantasía", "9780439708180",
                "Un niño descubre que es un mago y entra en Hogwarts.", "harry_potter.jpg"),
            Libro(0, "La ladrona de libros", "Markus Zusak", 2005, "Novela histórica", "9780375831003",
                "Una niña roba libros en la Alemania nazi y los comparte.", "la_ladrona_de_libros.jpg"),
            Libro(0, "La sombra del viento", "Carlos Ruiz Zafón", 2001, "Novela", "9788408008677",
                "Un joven descubre un libro maldito en la Barcelona de posguerra.", "la_sombra_del_viento.jpg"),
            Libro(0, "Los juegos del hambre", "Suzanne Collins", 2008, "Novela distópica", "9780439023481",
                "Katniss Everdeen participa en un torneo televisado por la supervivencia.", "los_juegos_del_hambre.jpg"),
            Libro(0, "Matar a un ruiseñor", "Harper Lee", 1960, "Novela", "9780061120084",
                "Una infancia marcada por el racismo en el sur de Estados Unidos.", "matar_ruisenor.jpg"),
            Libro(0, "Orgullo y prejuicio", "Jane Austen", 1813, "Novela romántica", "9780141439518",
                "Elizabeth Bennet y el señor Darcy entre el orgullo y el amor.", "orgullo_y_prejuicio.jpg"),
            Libro(0, "Rebelión en la granja", "George Orwell", 1945, "Fábula política", "9780451526342",
                "Los animales toman el poder y la igualdad se corrompe.", "rebelion_granja.jpg"),
            Libro(0, "Siddhartha", "Hermann Hesse", 1922, "Novela filosófica", "9781573221567",
                "El camino espiritual de un joven en busca de la iluminación.", "siddhartha.jpg")
        )
        datos.forEach {
            val v = ContentValues().apply {
                put("titulo", it.titulo); put("autor", it.autor); put("anio", it.anio)
                put("genero", it.genero); put("isbn", it.isbn)
                put("sinopsis", it.sinopsis); put("portada", it.portada)
            }
            db.insert("libros", null, v)
        }
    }



    override fun onUpgrade(db: SQLiteDatabase, o: Int, n: Int) {
        db.execSQL("DROP TABLE IF EXISTS libros"); onCreate(db)
    }

    fun getAll(): List<Libro> {
        val lista = mutableListOf<Libro>()
        readableDatabase.rawQuery("SELECT * FROM libros ORDER BY id", null).use { c ->
            while (c.moveToNext()) lista.add(c.toLibro())
        }
        return lista
    }

    fun getById(id: Long): Libro? =
        readableDatabase.rawQuery("SELECT * FROM libros WHERE id = ?", arrayOf(id.toString())).use {
            if (it.moveToFirst()) it.toLibro() else null
        }

    fun updateTitulo(id: Long, titulo: String) {
        val v = ContentValues().apply { put("titulo", titulo) }
        writableDatabase.update("libros", v, "id = ?", arrayOf(id.toString()))
    }

    fun delete(id: Long) {
        writableDatabase.delete("libros", "id = ?", arrayOf(id.toString()))
    }

    private fun Cursor.toLibro() = Libro(
        getLong(getColumnIndexOrThrow("id")),
        getString(getColumnIndexOrThrow("titulo")),
        getString(getColumnIndexOrThrow("autor")),
        getInt(getColumnIndexOrThrow("anio")),
        getString(getColumnIndexOrThrow("genero")) ?: "",
        getString(getColumnIndexOrThrow("isbn")) ?: "",
        getString(getColumnIndexOrThrow("sinopsis")) ?: "",
        getString(getColumnIndexOrThrow("portada")) ?: ""
    )
}