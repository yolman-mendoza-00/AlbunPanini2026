package com.unac.albumpanini2026

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LaminaAdapter(
    private val laminas: List<Lamina>
) : RecyclerView.Adapter<LaminaAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val tvNumero: TextView =
            itemView.findViewById(R.id.tvNumero)

        val tvNombre: TextView =
            itemView.findViewById(R.id.tvNombre)

        val tvRepetidas: TextView =
            itemView.findViewById(R.id.tvRepetidas)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater
            .from(parent.context)
            .inflate(
                R.layout.item_lamina,
                parent,
                false
            )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val lamina = laminas[position]

        holder.tvNumero.text =
            "#${lamina.numero}"

        holder.tvNombre.text =
            lamina.nombre

        holder.tvRepetidas.text =
            "Repetidas: ${lamina.repetidas}"
    }

    override fun getItemCount(): Int {
        return laminas.size
    }
}