package es.etg.dam.pmdm.rap.examenmovilra2

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import es.etg.dam.pmdm.rap.examenmovilra2.LoginActivity.Constantes.CONTRA
import es.etg.dam.pmdm.rap.examenmovilra2.LoginActivity.Constantes.NOMBRE

class LoginActivity : AppCompatActivity() {
    object Constantes {
        const val NOMBRE : String = "Nombre"
        const val CONTRA : String = "Contrasena"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val nombre = leer()
        val contra = leer()

        if(nombre != null && nombre.isNotEmpty()){
            findViewById<EditText>(R.id.ettNombre).setText(nombre)
            findViewById<EditText>(R.id.ettpPassword).setText(contra)
        }
    }

    fun navegar(view : View) {
        val nombre = findViewById<EditText>(R.id.ettNombre).text.toString()
        val sharedPref = getPreferences(MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.putString(NOMBRE, nombre)
        editor.apply()

        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra(NOMBRE, nombre)
        startActivity(intent)
    }

    private fun leer(): String? {
        val sharedPref = getPreferences(MODE_PRIVATE)
        val nombre = sharedPref.getString(NOMBRE,"")
        return nombre
    }
}