package com.example.a2026_ii_ejercicio5_viewmodel.view

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.example.a2026_ii_ejercicio5_viewmodel.databinding.ActivityMainBinding
import com.example.a2026_ii_ejercicio5_viewmodel.viewmodel.ContadorViewModel

class MainActivity : AppCompatActivity() {

    // ViewBinding: acceso a las vistas sin findViewById
    lateinit var binding: ActivityMainBinding

    // ViewModel: guarda el estado de las vistas
    val viewModel: ContadorViewModel by viewModels<ContadorViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val contadorObserver = Observer<Int> { nuevoValor ->
            binding.tvContador.text = nuevoValor.toString()
        }

        viewModel.contador.observe(this, contadorObserver)

        binding.btnSumar.setOnClickListener {
            viewModel.sumar()
        }

        binding.btnRestar.setOnClickListener {
            viewModel.restar()
        }
    }
}
