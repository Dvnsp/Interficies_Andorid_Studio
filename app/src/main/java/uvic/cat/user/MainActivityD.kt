package uvic.cat.user

import android.content.Intent
import android.os.Build // Necesitas importar Build
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivityD : AppCompatActivity() {

    private var personaRecibida: Persona? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // enableEdgeToEdge() no es necesario si usas setOnApplyWindowInsetsListener
        setContentView(R.layout.activity_main_d)
        supportActionBar?.setDisplayHomeAsUpEnabled(true) // Buena práctica: añade la flecha de "Atrás"

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.i("MainActivityD", "onCreate: Pantalla D iniciada. Intentando recibir datos.")
        val extras = intent.extras
        if (extras != null) {
            personaRecibida = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                extras.getSerializable("PERSONA_KEY", Persona::class.java)
            } else {
                @Suppress("DEPRECATION")
                extras.getSerializable("PERSONA_KEY") as? Persona
            }

            if (personaRecibida != null) {
                Log.i("MainActivityD", "¡Éxito! Objeto Persona recibido y guardado en D.")
            } else {
                Log.e("MainActivityD", "Error: No se pudo recibir el objeto Persona. Revisa la pantalla anterior.")
            }
        } else {
            Log.w("MainActivityD", "No se recibieron extras en el Intent.")
        }
    }


    fun goToF(view: View) {
        Log.i("MainActivityD", "onClick: goToF")
        if (personaRecibida != null) {
            val i = Intent(this, MainActivityF::class.java)
            i.putExtra("PERSONA_KEY", personaRecibida)
            startActivity(i)
        } else {
            Log.e("MainActivityD", "No se puede ir a F porque no hay datos de Persona para reenviar.")
            startActivity(Intent(this, MainActivityF::class.java))
        }
    }

    fun goToB(view: View) {
        Log.i("MainActivityD", "onClick: goToB")
        val i = Intent(this@MainActivityD, MainActivityB::class.java)
         i.putExtra("PERSONA_KEY", personaRecibida)
        startActivity(i)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
