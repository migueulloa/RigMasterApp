package com.rigmaster.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.rigmaster.app.databinding.ItemParteBinding
import com.rigmaster.app.models.Parte

class ParteAdapter(private val partes: List<Parte>) :
    RecyclerView.Adapter<ParteAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemParteBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemParteBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = partes.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val parte = partes[position]
        with(holder.binding) {
            tvParteTipo.text = parte.tipo
            tvParteNombre.text = parte.nombre
            tvPartePrecio.text = "${"$%.0f".format(parte.precio)}"
            ivParteIcon.setImageResource(parte.iconRes)
        }
    }
}
