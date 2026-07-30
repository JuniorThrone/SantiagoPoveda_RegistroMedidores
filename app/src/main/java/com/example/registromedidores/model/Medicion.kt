package com.example.registromedidores.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mediciones")
data class Medicion(

    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,

    var tipoServicio: String,

    var lecturaAnterior: Double,

    var lecturaActual: Double,

    var fecha: String

)
