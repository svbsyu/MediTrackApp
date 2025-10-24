package com.svbsyucorp.meditrack

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.svbsyucorp.meditrack.data.DetalleRegistroDAO

class MainActivity : AppCompatActivity() {

    private lateinit var rvRegistro: RecyclerView
    private lateinit var adapter: RegistroAdapter
    private lateinit var dao: DetalleRegistroDAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dao = DetalleRegistroDAO(this)
        rvRegistro = findViewById(R.id.rvRegistro)
        rvRegistro.layoutManager = LinearLayoutManager(this)
        
        cargarRegistros()

        val btnAgregar = findViewById<TextView>(R.id.btnAgregar)
        btnAgregar.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, RegistroFragment())
                .addToBackStack(null)
                .commit()
        }

        supportFragmentManager.setFragmentResultListener("registro_guardado", this) { _, bundle ->
            if (bundle.getBoolean("actualizar")) {
                cargarRegistros()
            }
        }

        supportFragmentManager.setFragmentResultListener("registro_eliminado", this) { _, bundle ->
            if (bundle.getBoolean("actualizar")) {
                cargarRegistros()
            }
        }
    }

    private fun cargarRegistros() {
        val listaRegistros = dao.listar()
        adapter = RegistroAdapter(listaRegistros)
        rvRegistro.adapter = adapter
    }
}