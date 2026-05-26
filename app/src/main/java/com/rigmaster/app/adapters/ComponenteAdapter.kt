package com.rigmaster.app.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.rigmaster.app.R
import com.rigmaster.app.databinding.ItemComponenteBinding
import com.rigmaster.app.models.Componente

class ComponenteAdapter(
    private var lista: List<Componente>,
    private val onAgregar: (Componente) -> Unit
) : RecyclerView.Adapter<ComponenteAdapter.ViewHolder>() {

    private val agregados = mutableSetOf<Int>()

    // Colores por categoría
    private val categoriaColor = mapOf(
        "cpu" to "#00D4FF",
        "gpu" to "#A855F7",
        "ram" to "#F59E0B",
        "mobo" to "#22C55E",
        "ssd" to "#00D4FF",
        "psu" to "#F59E0B",
        "case" to "#888888",
        "cool" to "#00D4FF"
    )

    inner class ViewHolder(val binding: ItemComponenteBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemComponenteBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = lista.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val comp = lista[position]
        with(holder.binding) {

            tvCompNombre.text = comp.nombre
            tvCompPrecio.text = "${"$%.2f".format(comp.precio)}"
            tvCompSpecs.text = comp.especificaciones.joinToString("  ·  ")

            // Color del ícono según categoría
            val color = Color.parseColor(categoriaColor[comp.categoria] ?: "#00D4FF")
            ivCompIcon.setColorFilter(color)

            // Badge de compatibilidad
            if (comp.compatible) {
                tvCompatibilidad.text = "✓  Compatible"
                tvCompatibilidad.setTextColor(Color.parseColor("#22C55E"))
                tvCompatibilidad.setBackgroundResource(R.drawable.bg_chip_compatible)
            } else {
                tvCompatibilidad.text = comp.mensajeCompatibilidad
                tvCompatibilidad.setTextColor(Color.parseColor("#F59E0B"))
                tvCompatibilidad.setBackgroundResource(R.drawable.bg_chip_warning)
            }

            // Estado del botón agregar
            val yaAgregado = agregados.contains(comp.id)
            if (yaAgregado) {
                btnAgregar.setBackgroundResource(R.drawable.bg_add_btn_added)
                ivAddIcon.setImageResource(R.drawable.ic_check)
            } else {
                btnAgregar.setBackgroundResource(R.drawable.bg_add_btn)
                ivAddIcon.setImageResource(R.drawable.ic_add)
            }

            btnAgregar.setOnClickListener {
                if (!yaAgregado && comp.compatible) {
                    agregados.add(comp.id)
                    notifyItemChanged(position)
                    onAgregar(comp)
                }
            }

            root.alpha = if (comp.compatible) 1f else 0.7f
        }
    }

    fun actualizarLista(nuevaLista: List<Componente>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }

    fun getAgregados(): Set<Int> = agregados.toSet()
}
