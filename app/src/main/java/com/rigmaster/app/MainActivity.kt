package com.rigmaster.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.rigmaster.app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        // Conecta BottomNav con Navigation Component (Unidad II - 2.10)
        binding.bottomNav.setupWithNavController(navController)

        // Ocultar/mostrar bottom nav según fragmento
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.resumenFragment -> binding.bottomNav.visibility = android.view.View.GONE
                else -> binding.bottomNav.visibility = android.view.View.VISIBLE
            }
        }
    }
}
