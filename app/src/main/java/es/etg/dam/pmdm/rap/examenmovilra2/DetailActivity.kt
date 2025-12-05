package es.etg.dam.pmdm.rap.examenmovilra2

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import es.etg.dam.pmdm.rap.examenmovilra2.DetailActivity.Constantes.NOMBRE

class DetailActivity : AppCompatActivity() {
    object Constantes {
        const val NOMBRE : String = "Nombre"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        val nombreTxt = findViewById<TextView>(R.id.txtNombre)
        val extras = intent.extras

        if(extras != null){
            val nombre = extras.getString(NOMBRE,"")
            nombreTxt.text = nombre
        }

        //cargarLista()
    }

//    private fun cargarLista(){
//        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
//        val data = ArrayList<ItemViewModel>()
//
//        for(i in 1..5){
//            val asignatura = "Ingles"
//            data.add(ItemViewModel(asignatura))
//        }
//
//        val adapter = DataAdapter(data)
//        adapter.setOnClickListener(object : DataAdapter.OnClickListener{
//            override fun onClick(position: Int, model: ItemViewModel) {
//                val msg : String = "Has seleccionado la Asignatura ${model.asignatura}"
//                Toast.makeText(this@DetailActivity, msg, Toast.LENGTH_SHORT).show()
//            }
//        })
//        recyclerView.layoutManager = LinearLayoutManager(this)
//        recyclerView.adapter = adapter
//    }
}