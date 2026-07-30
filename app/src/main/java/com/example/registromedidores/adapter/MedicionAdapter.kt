package com.example.registromedidores.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.registromedidores.R
import com.example.registromedidores.model.Medicion
import android.widget.ImageView

class MedicionAdapter(
    private var listaMediciones: List<Medicion>
) : RecyclerView.Adapter<MedicionAdapter.MedicionViewHolder>() {

    class MedicionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val tvTipoServicio: TextView = itemView.findViewById(R.id.tvTipoServicio)
        val tvLecturaAnterior: TextView = itemView.findViewById(R.id.tvLecturaAnterior)
        val tvLecturaActual: TextView = itemView.findViewById(R.id.tvLecturaActual)
        val tvFecha: TextView = itemView.findViewById(R.id.tvFecha)

        val imgServicio: ImageView = itemView.findViewById(R.id.imgServicio)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MedicionViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_medicion, parent, false)

        return MedicionViewHolder(view)
    }

    override fun onBindViewHolder(holder: MedicionViewHolder, position: Int) {

        val medicion = listaMediciones[position]

        when (medicion.tipoServicio.lowercase()) {

            "agua", "water" ->
                holder.imgServicio.setImageResource(R.drawable.ic_water)

            "luz", "electricity" ->
                holder.imgServicio.setImageResource(R.drawable.ic_light)

            "gas" ->
                holder.imgServicio.setImageResource(R.drawable.ic_gas)

            else ->
                holder.imgServicio.setImageResource(R.drawable.ic_water)
        }

        holder.tvLecturaAnterior.text = holder.itemView.context.getString(
            R.string.previous_reading_label,
            medicion.lecturaAnterior.toString()
        )

        holder.tvLecturaActual.text = holder.itemView.context.getString(
            R.string.current_reading_label,
            medicion.lecturaActual.toString()
        )

        holder.tvFecha.text = holder.itemView.context.getString(
            R.string.date_label,
            medicion.fecha
        )
    }

    override fun getItemCount(): Int = listaMediciones.size

    fun actualizarLista(nuevaLista: List<Medicion>) {
        listaMediciones = nuevaLista
        notifyDataSetChanged()
    }
}