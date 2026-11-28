package com.example.a2026_ii_ejercicio5_viewmodel.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

// El ViewModel guarda el estado de la vista k es el contador.
// Sobrevive a los cambios de configuración, como rotar la pantalla.
class ContadorViewModel : ViewModel() {
    private val _contador = MutableLiveData<Int>(0)
    val contador: LiveData<Int> get() = _contador

    fun sumar() {
        _contador.value = (_contador.value ?: 0) + 1
    }

    fun restar() {
        _contador.value = (_contador.value ?: 0) - 1
    }
}
