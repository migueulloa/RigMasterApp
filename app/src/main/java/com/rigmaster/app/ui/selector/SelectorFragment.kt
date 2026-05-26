package com.rigmaster.app.ui.selector

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.rigmaster.app.R
import com.rigmaster.app.adapters.ComponenteAdapter
import com.rigmaster.app.data.ComponenteRepository
import com.rigmaster.app.databinding.FragmentSelectorBinding

class SelectorFragment : Fragment() {

    private var _binding: FragmentSelectorBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: ComponenteAdapter
    private var categoriaActiva = "all"
    private var totalCarrito = 0.0
    private var cantidadCarrito = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSelectorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Adapter (Unidad II - 2.7 RecyclerView)
        adapter = ComponenteAdapter(ComponenteRepository.getAll()) { comp ->
            cantidadCarrito++
            totalCarrito += comp.precio
            actualizarCarrito()
            Toast.makeText(
                requireContext(),
                "${comp.nombre.split(" ").take(3).joinToString(" ")} agregado ✓",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.rvComponentes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvComponentes.adapter = adapter

        // Chips de categoría
        val chips = listOf(
            binding.chipTodos to "all",
            binding.chipCpu to "cpu",
            binding.chipGpu to "gpu",
            binding.chipRam to "ram",
            binding.chipMobo to "mobo",
            binding.chipSsd to "ssd",
            binding.chipPsu to "psu",
            binding.chipCase to "case",
            binding.chipCool to "cool"
        )

        chips.forEach { (chip, cat) ->
            chip.setOnClickListener {
                // Reset todos
                chips.forEach { (c, _) ->
                    c.setBackgroundResource(R.drawable.bg_chip_inactive)
                    c.setTextColor(Color.parseColor("#555555"))
                }
                // Activar seleccionado
                chip.setBackgroundResource(R.drawable.bg_chip_active)
                chip.setTextColor(Color.parseColor("#000000"))
                categoriaActiva = cat
                filtrar()
            }
        }

        // Búsqueda (Unidad I - 2.3 Controles de texto)
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filtrar()
            }
        })

        // Ver resumen button
        binding.tvVerResumen.setOnClickListener {
            findNavController().navigate(R.id.action_selector_to_resumen)
        }
    }

    private fun filtrar() {
        val query = binding.etSearch.text?.toString() ?: ""
        val resultado = ComponenteRepository.buscar(query, categoriaActiva)
        adapter.actualizarLista(resultado)
    }

    private fun actualizarCarrito() {
        if (cantidadCarrito > 0) {
            binding.llCartBar.visibility = View.VISIBLE
            binding.tvCartInfo.text = "$cantidadCarrito componentes · ${"$%.0f".format(totalCarrito)}"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
