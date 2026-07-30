package com.example.registromedidores.repository

import com.example.registromedidores.dao.MedicionDao

import androidx.lifecycle.LiveData
import com.example.registromedidores.model.Medicion

class MedicionRepository(private val medicionDao: MedicionDao) {

    val todasLasMediciones: LiveData<List<Medicion>> =
        medicionDao.obtenerMediciones()

    suspend fun insertarMedicion(medicion: Medicion) {
        medicionDao.insertarMedicion(medicion)
    }

    suspend fun actualizarMedicion(medicion: Medicion) {
        medicionDao.actualizarMedicion(medicion)
    }

    suspend fun eliminarMedicion(medicion: Medicion) {
        medicionDao.eliminarMedicion(medicion)
    }
}