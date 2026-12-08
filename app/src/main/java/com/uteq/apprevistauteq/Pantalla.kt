package com.uteq.apprevistauteq

import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

fun AppCompatActivity.configurarLista(
    titulo: String,
    adaptador: RecyclerView.Adapter<*>,
    textoRegresar: String? = null,
    recargar: () -> Unit
) {
    setContentView(R.layout.activity_lista)
    findViewById<TextView>(R.id.encabezado).text = titulo
    findViewById<TextView>(R.id.btnRegresar).apply {
        if (textoRegresar != null) {
            visibility = View.VISIBLE
            text = textoRegresar
            setOnClickListener { finish() }
        } else {
            visibility = View.GONE
        }
    }
    findViewById<TextView>(R.id.estado).setOnClickListener { recargar() }
    findViewById<RecyclerView>(R.id.lista).apply {
        layoutManager = LinearLayoutManager(this@configurarLista)
        adapter = adaptador
    }
    // La cabecera verde se extiende detrás de la barra de estado.
    val cabecera = findViewById<View>(R.id.cabecera)
    val margenSuperior = cabecera.paddingTop
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
        val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(i.left, 0, i.right, i.bottom)
        cabecera.setPadding(
            cabecera.paddingLeft, margenSuperior + i.top,
            cabecera.paddingRight, cabecera.paddingBottom
        )
        w
    }
}
