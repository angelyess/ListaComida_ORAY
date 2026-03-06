package com.example.listacomida.data

import com.example.listacomida.R
import com.example.listacomida.model.Platillo

class DataSource {
    fun LoadPlatillos(): List<Platillo> {
        return listOf<Platillo>(
            Platillo(R.string.desayuno, R.drawable.desayuno, R.string.precio1, R.string.oferta1),
            Platillo(R.string.hamburguer, R.drawable.hamburger, R.string.precio2, R.string.oferta2),
            Platillo(R.string.pizza, R.drawable.pizza, R.string.precio3, R.string.oferta3),
            Platillo(R.string.postre, R.drawable.postre, R.string.precio4, R.string.oferta4),
            Platillo(R.string.pozole, R.drawable.pozole, R.string.precio5, R.string.oferta5),
            Platillo(R.string.tacos, R.drawable.tacos, R.string.precio6, R.string.oferta6)
        )
    }
}
