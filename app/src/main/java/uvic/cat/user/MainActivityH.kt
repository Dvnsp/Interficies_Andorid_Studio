package uvic.cat.user

import android.os.Build // Importa Build para la comprobación de versión
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivityH : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_h)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.i("MainActivityH", "onCreate: Iniciando la pantalla H")

        val extras = intent.extras
        if (extras != null) {
            Log.i("MainActivityH", "Extras recibidos. Intentando extraer el objeto Persona.")

            val personaRecibida: Persona? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                extras.getSerializable("PERSONA_KEY", Persona::class.java)
            } else {
                @Suppress("DEPRECATION")
                extras.getSerializable("PERSONA_KEY") as? Persona
            }
            if (personaRecibida != null) {
                val usuario = personaRecibida.nombre
                val password = personaRecibida.password

                Log.i("MainActivityH", "¡Éxito! Persona recibida -> Usuario: $usuario, Contraseña: $password")
                val vistaTextoUsuario: TextView = findViewById(R.id.etUsuario)
                val vistaTextoPassword: TextView = findViewById(R.id.etPassword)
                vistaTextoUsuario.text = "Usuario: $usuario"
                vistaTextoPassword.text = "Contraseña: $password"

            } else {
                Log.e("MainActivityH", "Error: El objeto 'Persona' es nulo. Revisa la clave 'PERSONA_KEY'.")
            }


        } else {
            Log.w("MainActivityH", "No se recibieron extras en el Intent.")
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
