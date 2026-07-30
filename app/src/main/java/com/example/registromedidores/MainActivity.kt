package com.example.registromedidores

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.recyclerview.widget.RecyclerView
import android.widget.ArrayAdapter
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.registromedidores.adapter.MedicionAdapter
import com.example.registromedidores.database.AppDatabase
import com.example.registromedidores.model.Medicion
import com.example.registromedidores.repository.MedicionRepository
import com.example.registromedidores.viewmodel.MedicionViewModel
import android.widget.Toast
import android.content.Intent
class MainActivity : AppCompatActivity() {

    private lateinit var btnNuevaMedicion: Button
    private lateinit var rvMediciones: RecyclerView
    private lateinit var adapter: MedicionAdapter
    private lateinit var viewModel: MedicionViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnNuevaMedicion = findViewById(R.id.btnNuevaMedicion)
        rvMediciones = findViewById(R.id.rvMediciones)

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

        adapter = MedicionAdapter(emptyList())

        rvMediciones.layoutManager = LinearLayoutManager(this)
        rvMediciones.adapter = adapter

        viewModel.todasLasMediciones.observe(this) { lista ->
            adapter.actualizarLista(lista)
        }

        btnNuevaMedicion.setOnClickListener {
            startActivity(
                Intent(this, RegistrarMedicionActivity::class.java)
            )
        }

    }
}