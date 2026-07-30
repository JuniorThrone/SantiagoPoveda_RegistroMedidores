package com.example.registromedidores

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.registromedidores.database.AppDatabase
import com.example.registromedidores.model.Medicion
import com.example.registromedidores.repository.MedicionRepository
import com.example.registromedidores.viewmodel.MedicionViewModel

class RegistrarMedicionActivity : AppCompatActivity() {

    private lateinit var spTipoServicio: Spinner
    private lateinit var etLecturaAnterior: EditText
    private lateinit var etLecturaActual: EditText
    private lateinit var etFecha: EditText
    private lateinit var btnGuardar: Button

    private lateinit var viewModel: MedicionViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registrar_medicion)

        spTipoServicio = findViewById(R.id.spTipoServicio)
        etLecturaAnterior = findViewById(R.id.etLecturaAnterior)
        etLecturaActual = findViewById(R.id.etLecturaActual)
        etFecha = findViewById(R.id.etFecha)
        btnGuardar = findViewById(R.id.btnGuardar)

        val database = AppDatabase.getDatabase(applicationContext)
        val repository = MedicionRepository(database.medicionDao())

        viewModel = ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                    @Suppress("UNCHECKED_CAST")
                    return MedicionViewModel(repository) as T
                }
            }
        )[MedicionViewModel::class.java]

        val servicios = arrayOf(
            getString(R.string.water),
            getString(R.string.electricity),
            getString(R.string.gas)
        )

        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            servicios
        )

        spinnerAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spTipoServicio.adapter = spinnerAdapter

        btnGuardar.setOnClickListener {

            val medicion = Medicion(
                tipoServicio = spTipoServicio.selectedItem.toString(),
                lecturaAnterior = etLecturaAnterior.text.toString().toDoubleOrNull() ?: 0.0,
                lecturaActual = etLecturaActual.text.toString().toDoubleOrNull() ?: 0.0,
                fecha = etFecha.text.toString()
            )

            viewModel.insertarMedicion(medicion)

            Toast.makeText(
                this,
                getString(R.string.measurement_saved),
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }
}