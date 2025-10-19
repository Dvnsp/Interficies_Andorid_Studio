package uvic.cat.user

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivityB : AppCompatActivity() {
    private var personaRecibida: Persona? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_b)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.i("MainActivityB", "onCreate: Pantalla B iniciada.")


        val extras = intent.extras
        if (extras != null) {
            personaRecibida = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                extras.getSerializable("PERSONA_KEY", Persona::class.java)
            } else {
                @Suppress("DEPRECATION")
                extras.getSerializable("PERSONA_KEY") as? Persona
            }

            if (personaRecibida != null) {
                Log.i("MainActivityB", "Objeto Persona recibido y guardado en B.")
            } else {
                Log.e("MainActivityB", "Error: No se pudo recibir el objeto Persona desde A.")
            }
        }
    }

    fun goToC(view: View) {
        Log.i("MainActivityB", "onClick: goToC")
        val i = Intent(this@MainActivityB, MainActivityC::class.java)
        startActivity(i)

    }
    fun goToD(view: View) {
        Log.i("MainActivityB", "onClick: goToD")
        if (personaRecibida != null) {
            val i = Intent(this, MainActivityD::class.java)
            i.putExtra("PERSONA_KEY", personaRecibida)
            startActivity(i)

        } else {
            Log.e(
                "MainActivityB",
                "No se puede ir a D porque no hay datos de Persona para reenviar."
            )

        }
    }
    fun goToA(view: View) {
        Log.i("MainActivityB", "onClick: goToA")
        val i = Intent(this@MainActivityB, MainActivityA::class.java)
        startActivity(i)

    }
    fun goToE(view: View) {
        Log.i("MainActivityB", "onClick: goToE")
        val i = Intent(this@MainActivityB, MainActivityE::class.java)
        startActivity(i)

    }
}
