package com.svbsyucorp.meditrack

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.svbsyucorp.meditrack.data.DetalleRegistroDAO
import com.svbsyucorp.meditrack.entity.DetalleRegistro
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class RegistroFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_registro, container, false)

        val ivAtras = view.findViewById<ImageView>(R.id.ivAtras)
        ivAtras.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        val etNombresApellidos = view.findViewById<EditText>(R.id.etNombresApellidos)
        val etEdad = view.findViewById<EditText>(R.id.etEdad)
        val etPeso = view.findViewById<EditText>(R.id.etPeso)
        val etAltura = view.findViewById<EditText>(R.id.etAltura)
        val etPresionArterial = view.findViewById<EditText>(R.id.etPresionArterial)
        val etComentario = view.findViewById<EditText>(R.id.etComentario)
        val btnGuardar = view.findViewById<Button>(R.id.btnGuardar)

        btnGuardar.setOnClickListener {
            val nombresApellidos = etNombresApellidos.text.toString()
            val edad = etEdad.text.toString().toIntOrNull()
            val peso = etPeso.text.toString().toDoubleOrNull()
            val altura = etAltura.text.toString().toDoubleOrNull()
            val presionArterial = etPresionArterial.text.toString()
            val comentario = etComentario.text.toString()

            if (nombresApellidos.isNotEmpty() && edad != null && peso != null && altura != null && presionArterial.isNotEmpty()) {
                val imc = peso / (altura * altura)
                val fecha = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())

                val detalleRegistro = DetalleRegistro(
                    id = 0, // Autoincremental
                    nomApe = nombresApellidos,
                    edad = edad,
                    peso = peso,
                    altura = altura,
                    presion = presionArterial,
                    comentario = comentario,
                    imc = imc,
                    fecha = fecha
                )

                val dao = DetalleRegistroDAO(requireContext())
                val resultado = dao.insertar(detalleRegistro)

                if (resultado != -1L) {
                    showSuccessDialog()
                } else {
                    Toast.makeText(requireContext(), "Error al guardar el registro", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(requireContext(), "Por favor, complete todos los campos obligatorios", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }

    private fun showSuccessDialog() {
        val builder = AlertDialog.Builder(requireContext())
        val view = layoutInflater.inflate(R.layout.dialog_registro_correcto, null)
        builder.setView(view)
        val dialog = builder.create()

        val btnEntendido = view.findViewById<Button>(R.id.btnEntendido)
        btnEntendido.setOnClickListener {
            parentFragmentManager.setFragmentResult("registro_guardado", bundleOf("actualizar" to true))
            dialog.dismiss()
            parentFragmentManager.popBackStack()
        }
        dialog.show()
    }
}