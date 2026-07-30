package com.example.registromedidores.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.registromedidores.model.Medicion

@Dao
interface MedicionDao {

    @Insert
    suspend fun insertarMedicion(medicion: Medicion)

    @Update
    suspend fun actualizarMedicion(medicion: Medicion)

    @Delete
    suspend fun eliminarMedicion(medicion: Medicion)

    @Query("SELECT * FROM mediciones ORDER BY id DESC")
    fun obtenerMediciones(): LiveData<List<Medicion>>
}