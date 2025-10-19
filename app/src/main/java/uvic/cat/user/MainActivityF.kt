package uvic.cat.user

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivityF : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_f)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        Log.i("MainActivityF", "onCreate: Iniciando la pantalla F")
        val extras = intent.extras
        if (extras != null) {
            Log.i("MainActivityF", "Extras recibidos. Intentando extraer el objeto Persona.")
            val personaRecibida: Persona? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                // Forma moderna y segura para Android 13+
                extras.getSerializable("PERSONA_KEY", Persona::class.java)
            } else {
                // Forma antigua para versiones anteriores (con supresión de advertencia)
                @Suppress("DEPRECATION")
                extras.getSerializable("PERSONA_KEY") as? Persona
            }

            if (personaRecibida != null) {
                // 3. Extrae los datos del objeto
                val usuario = personaRecibida.nombre
                val password = personaRecibida.password

                Log.i("MainActivityF", "¡Éxito! Persona recibida -> Usuario: $usuario, Contraseña: $password")

                val vistaTextoUsuario: TextView = findViewById(R.id.etUsuario)
                val vistaTextoPassword: TextView = findViewById(R.id.etPassword)
                vistaTextoUsuario.text = "Usuario: $usuario"
                vistaTextoPassword.text = "Contraseña: $password"

            } else {
                Log.e("MainActivityF", "Error: El objeto 'Persona' es nulo. Revisa la clave 'PERSONA_KEY'.")
            }

        }

    }
}