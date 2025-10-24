package com.svbsyucorp.meditrack

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.svbsyucorp.meditrack.data.DetalleRegistroDAO
import com.svbsyucorp.meditrack.entity.DetalleRegistro
import java.io.Serializable

class DetalleRegistroFragment : Fragment() {

    private lateinit var registro: DetalleRegistro

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            registro = it.getSerializable("registro") as DetalleRegistro
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_detalle_registro, container, false)

        val ivAtras: ImageView = view.findViewById(R.id.ivAtras)
        val tvFecha: TextView = view.findViewById(R.id.tvFecha)
        val tvHora: TextView = view.findViewById(R.id.tvHora)
        val tvPaciente: TextView = view.findViewById(R.id.tvPaciente)
        val tvEdad: TextView = view.findViewById(R.id.tvEdad)
        val tvAltura: TextView = view.findViewById(R.id.tvAltura)
        val tvPresion: TextView = view.findViewById(R.id.tvPresion)
        val tvComentarios: TextView = view.findViewById(R.id.tvComentarios)
        val tvImc: TextView = view.findViewById(R.id.tvImc)
        val btnEliminar: Button = view.findViewById(R.id.btnEliminar)

        val fechaHora = registro.fecha.split(" ")
        tvFecha.text = "Fecha: ${fechaHora[0]}"
        tvHora.text = "Hora: ${fechaHora[1]}"
        tvPaciente.text = registro.nomApe
        tvEdad.text = registro.edad.toString()
        tvAltura.text = "${registro.altura} m"
        tvPresion.text = "${registro.presion} mm Hg"
        tvComentarios.text = registro.comentario
        tvImc.text = getCategoriaImc(registro.imc)

        ivAtras.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        btnEliminar.setOnClickListener {
            showConfirmationDialog()
        }

        return view
    }

    private fun showConfirmationDialog() {
        val builder = AlertDialog.Builder(requireContext())
        val view = layoutInflater.inflate(R.layout.dialog_confirmar_eliminacion, null)
        builder.setView(view)
        val dialog = builder.create()

        val btnCancelar: Button = view.findViewById(R.id.btnCancelar)
        val btnEliminarDialog: Button = view.findViewById(R.id.btnEliminarDialog)

        btnCancelar.setOnClickListener {
            dialog.dismiss()
        }

        btnEliminarDialog.setOnClickListener {
            val dao = DetalleRegistroDAO(requireContext())
            dao.eliminar(registro.id)
            parentFragmentManager.setFragmentResult("registro_eliminado", bundleOf("actualizar" to true))
            dialog.dismiss()
            parentFragmentManager.popBackStack()
        }

        dialog.show()
    }

    private fun getCategoriaImc(imc: Double): String {
        return when {
            imc < 18.5 -> "Bajo peso"
            imc < 25 -> "Normal"
            imc < 30 -> "Sobrepeso"
            else -> "Obesidad"
        }
    }

    companion object {
        fun newInstance(registro: DetalleRegistro) =
            DetalleRegistroFragment().apply {
                arguments = Bundle().apply {
                    putSerializable("registro", registro)
                }
            }
    }
}