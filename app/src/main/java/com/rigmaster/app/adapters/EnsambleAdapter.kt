package com.rigmaster.app.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.rigmaster.app.R
import com.rigmaster.app.databinding.ItemEnsambleBinding
import com.rigmaster.app.databinding.ItemNewEnsambleBinding
import com.rigmaster.app.models.Ensamble

class EnsambleAdapter(
    private val lista: List<Ensamble>,
    private val onClick: (Ensamble) -> Unit,
    private val onNuevo: () -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val TYPE_ENSAMBLE = 0
    private val TYPE_NEW = 1

    inner class EnsambleVH(val binding: ItemEnsambleBinding) : RecyclerView.ViewHolder(binding.root)
    inner class NewVH(val binding: ItemNewEnsambleBinding) : RecyclerView.ViewHolder(binding.root)

    override fun getItemViewType(position: Int) =
        if (position < lista.size) TYPE_ENSAMBLE else TYPE_NEW

    override fun getItemCount() = lista.size + 1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_ENSAMBLE) {
            EnsambleVH(ItemEnsambleBinding.inflate(LayoutInflater.from(parent.context), parent, false))
        } else {
            NewVH(ItemNewEnsambleBinding.inflate(LayoutInflater.from(parent.context), parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is EnsambleVH) {
            val ensamble = lista[position]
            with(holder.binding) {
                tvRigName.text = ensamble.nombre
                tvRigName.setTextColor(Color.parseColor(ensamble.colorHex))

                // Specs chips
                llSpecs.removeAllViews()
                ensamble.subtitulo.split("·").forEach { spec ->
                    val chip = TextView(llSpecs.context).apply {
                        text = spec.trim()
                        textSize = 11f
                        setTextColor(Color.parseColor("#AAAAAA"))
                        setPadding(0, 0, 16, 0)
                    }
                    llSpecs.addView(chip)
                }

                tvBudget.text = "Presupuesto est. ${"$%.2f".format(ensamble.presupuesto)}"

                // Hero background color
                flHero.setBackgroundColor(Color.parseColor("#0D0D14"))
                ivRigIcon.setColorFilter(Color.parseColor(ensamble.colorHex))

                root.setOnClickListener { onClick(ensamble) }
            }
        } else if (holder is NewVH) {
            holder.binding.root.setOnClickListener { onNuevo() }
        }
    }
}
