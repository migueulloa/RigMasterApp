package com.rigmaster.app.ui.resumen

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.rigmaster.app.R
import com.rigmaster.app.adapters.ParteAdapter
import com.rigmaster.app.databinding.FragmentResumenBinding
import com.rigmaster.app.models.Parte

class ResumenFragment : Fragment() {

    private var _binding: FragmentResumenBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResumenBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Partes del ensamble
        val partes = listOf(
            Parte("Procesador (CPU)", "AMD Ryzen 9 7950X3D", 699.0, R.drawable.ic_desktop),
            Parte("Tarjeta Gráfica (GPU)", "NVIDIA RTX 4080 Super", 999.0, R.drawable.ic_desktop),
            Parte("Placa Base (Mobo)", "ASUS ROG Strix X670E-E", 450.0, R.drawable.ic_desktop),
            Parte("Memoria RAM", "G.Skill Trident Z5 NEO 64GB DDR5", 189.0, R.drawable.ic_desktop),
            Parte("Almacenamiento", "Samsung 990 Pro 2TB NVMe", 149.0, R.drawable.ic_desktop),
            Parte("Fuente de Poder", "Corsair RM850x 80+ Gold", 129.0, R.drawable.ic_desktop),
            Parte("Enfriamiento", "Corsair H150i Elite LCD 360mm", 219.0, R.drawable.ic_desktop)
        )

        val total = partes.sumOf { it.precio }
        binding.tvTotal.text = "${"$%.2f".format(total)}"

        // RecyclerView de partes (Unidad II - 2.7)
        binding.rvPartes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvPartes.adapter = ParteAdapter(partes)
        binding.rvPartes.isNestedScrollingEnabled = false

        // Botón atrás (Intent implícito con navegación - Unidad I - 1.11)
        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        // Toast al guardar (Unidad III - 3.1)
        binding.btnGuardar.setOnClickListener {
            Toast.makeText(requireContext(), "¡Ensamble guardado exitosamente! ✓", Toast.LENGTH_SHORT).show()
        }

        // Compartir (Intent implícito - Unidad I - 1.12)
        binding.btnCompartir.setOnClickListener {
            val intent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(android.content.Intent.EXTRA_TEXT,
                    "Mi ensamble Project Nexus: ${partes.map { it.nombre }.joinToString(", ")} | Total: ${"$%.2f".format(total)}")
                putExtra(android.content.Intent.EXTRA_SUBJECT, "Mi Build PC - RigMaster")
            }
            startActivity(android.content.Intent.createChooser(intent, "Compartir ensamble"))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
