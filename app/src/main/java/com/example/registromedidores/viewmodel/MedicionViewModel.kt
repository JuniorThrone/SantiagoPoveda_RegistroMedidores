package com.example.registromedidores.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.registromedidores.model.Medicion
import kotlinx.coroutines.launch
import com.example.registromedidores.repository.MedicionRepository
class MedicionViewModel(
    private val repository: MedicionRepository
) : ViewModel() {

    val todasLasMediciones: LiveData<List<Medicion>> =
        repository.todasLasMediciones
    fun insertarMedicion(medicion: Medicion) {
        viewModelScope.launch {
            repository.insertarMedicion(medicion)
        }
    }

    fun actualizarMedicion(medicion: Medicion) {
        viewModelScope.launch {
            repository.actualizarMedicion(medicion)
        }
    }

    fun eliminarMedicion(medicion: Medicion) {
        viewModelScope.launch {
            repository.eliminarMedicion(medicion)
        }
    }
}