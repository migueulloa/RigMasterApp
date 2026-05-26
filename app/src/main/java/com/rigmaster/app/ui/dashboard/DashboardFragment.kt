package com.rigmaster.app.ui.dashboard

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.rigmaster.app.R
import com.rigmaster.app.adapters.EnsambleAdapter
import com.rigmaster.app.databinding.FragmentDashboardBinding
import com.rigmaster.app.models.Ensamble

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val ensambles = listOf(
            Ensamble(1, "Bestia Gamer 2024", "i9-14900K  ·  RTX 4090  ·  32GB DDR5", 4250.0, "#00D4FF"),
            Ensamble(2, "Estación de Trabajo", "Ryzen 9 7950X  ·  RX 7900 XTX  ·  128GB DDR5", 3800.0, "#A855F7"),
            Ensamble(3, "Budget Build 2025", "Ryzen 5 7600X  ·  RX 7600  ·  16GB DDR5", 850.0, "#22C55E")
        )

        val adapter = EnsambleAdapter(ensambles,
            onClick = { ensamble ->
                if (ensamble.id == 2) {
                    findNavController().navigate(R.id.action_dashboard_to_selector)
                } else {
                    findNavController().navigate(R.id.action_dashboard_to_selector)
                }
            },
            onNuevo = {
                findNavController().navigate(R.id.action_dashboard_to_selector)
            }
        )

        binding.rvEnsambles.layoutManager = LinearLayoutManager(requireContext())
        binding.rvEnsambles.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
