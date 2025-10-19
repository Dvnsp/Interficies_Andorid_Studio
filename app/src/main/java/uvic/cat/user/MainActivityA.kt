package uvic.cat.user

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivityA : AppCompatActivity() {

    private lateinit var usuarioEditex: EditText
    private lateinit var passwordEditex: EditText
    private lateinit var btnCrear: Button
    private lateinit var btnB: Button
    private lateinit var btnH: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_a)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        usuarioEditex = findViewById(R.id.etUsuario)
        passwordEditex = findViewById(R.id.etPassword)
        btnCrear = findViewById(R.id.btnCrear)
        btnB = findViewById(R.id.btnB)
        btnH = findViewById(R.id.btnH)

        btnCrear.setOnClickListener {
        Log.i("MainActivityA", "los campos de usuario y contraseña activados")
            if (usuarioEditex.text.toString().isNotEmpty() && passwordEditex.text.toString().isNotEmpty()) {
                btnB.visibility = View.VISIBLE
                btnH.visibility = View.VISIBLE
            }else{
                btnB.visibility = View.GONE
                btnH.visibility = View.GONE
            }
        }
    }
    fun goToB(view: View) {
        Log.i("MainActivityA", "onClick: goToB")
        val usuario = usuarioEditex.text.toString()
        val password = passwordEditex.text.toString()

        val persona = Persona(usuario, password)

        val i = Intent(this@MainActivityA, MainActivityB::class.java)
        i.putExtra("PERSONA_KEY", persona)
        startActivity(i)

    }
    fun goToH(view: View) {
        Log.i("MainActivityA", "onClick: goToH")
        val usuario = usuarioEditex.text.toString()
        val password = passwordEditex.text.toString()

        val persona = Persona(usuario, password)

        val i = Intent(this@MainActivityA, MainActivityH::class.java)
        i.putExtra("PERSONA_KEY", persona)
        startActivity(i)


    }


}


