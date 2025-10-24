package com.svbsyucorp.meditrack

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.svbsyucorp.meditrack.entity.DetalleRegistro

class RegistroAdapter(private val registros: List<DetalleRegistro>) :
    RecyclerView.Adapter<RegistroAdapter.RegistroViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RegistroViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_historial, parent, false)
        return RegistroViewHolder(view)
    }

    override fun onBindViewHolder(holder: RegistroViewHolder, position: Int) {
        val registro = registros[position]
        holder.bind(registro)
    }

    override fun getItemCount(): Int {
        return registros.size
    }

    class RegistroViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvPaciente: TextView = itemView.findViewById(R.id.tvPaciente)
        private val tvFechaRegistro: TextView = itemView.findViewById(R.id.tvFechaRegistro)
        private val tvHoraRegistro: TextView = itemView.findViewById(R.id.tvHoraRegistro)
        private val tvEdad: TextView = itemView.findViewById(R.id.tvEdad)
        private val tvAltura: TextView = itemView.findViewById(R.id.tvAltura)
        private val tvPresion: TextView = itemView.findViewById(R.id.tvPresion)
        private val tvComentarios: TextView = itemView.findViewById(R.id.tvComentarios)

        fun bind(registro: DetalleRegistro) {
            tvPaciente.text = registro.nomApe
            val fechaHora = registro.fecha.split(" ")
            tvFechaRegistro.text = "Fecha Registro: ${fechaHora[0]}"
            tvHoraRegistro.text = "Hora Registro: ${fechaHora[1]}"
            tvEdad.text = registro.edad.toString()
            tvAltura.text = "${registro.altura} m"
            tvPresion.text = "Presión Arterial: ${registro.presion} mm Hg"
            tvComentarios.text = registro.comentario

            itemView.setOnClickListener {
                val activity = itemView.context as AppCompatActivity
                activity.supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, DetalleRegistroFragment.newInstance(registro))
                    .addToBackStack(null)
                    .commit()
            }
        }
    }
}