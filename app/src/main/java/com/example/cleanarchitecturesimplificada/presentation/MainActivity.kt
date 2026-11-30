package com.example.cleanarchitecturesimplificada.presentation

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.cleanarchitecturesimplificada.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: HuertoViewModel by viewModels {
        HuertoViewModelFactory()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        observeUiState()

        setupListeners()
    }

    private fun setupListeners() {

        binding.btnRegar.setOnClickListener {
            val estado = viewModel.uiState.value
            if (estado != null && !estado.puedeRegar) {
                val mensaje = if (estado.litros == 0) "🪣 No queda agua en el depósito"
                else "💧 ${estado.nombre} no necesita agua ahora"
                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
            } else {
                viewModel.onRegar()
            }
        }

        binding.btnPasarDia.setOnClickListener {
            viewModel.onPasarDia()
        }

        binding.btnTomarSol.setOnClickListener {
            viewModel.onTomarSol()
        }
    }

    private fun observeUiState() {

        viewModel.uiState.observe(this) { state ->

            binding.tvNombre.text =
                "Nombre: ${state.nombre}"

            binding.tvSalud.text =
                "Salud: ${state.salud}"
            binding.pbSalud.progress = state.salud

            binding.tvSed.text =
                "Sed: ${state.sed}"
            binding.pbSed.progress = state.sed

            binding.tvAltura.text =
                "Altura: ${state.altura}"
            binding.pbAltura.progress = state.altura

            binding.tvLitros.text =
                "Litros: ${state.litros}"

            binding.tvDia.text =
                "Dia: ${state.dia}"

            binding.tvPlantaSeca.visibility =
                if (state.plantaSeca) {
                    View.VISIBLE
                } else {
                    View.GONE
                }
            binding.tvCosecha.visibility =
                if (state.listaParaCosechar) {
                    View.VISIBLE
                } else {
                    View.GONE
                }
        }
    }
}
