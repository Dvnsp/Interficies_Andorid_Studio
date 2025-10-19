package uvic.cat.user

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivityE : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_e)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }
    fun goToA(view: View) {
        Log.i("MainActivityE", "onClick: goToA")
        var i = Intent(this@MainActivityE, MainActivityA::class.java)
        startActivity(i)
    }
    fun goToG(view: View) {
        Log.i("MainActivityE", "onClick: goToG")
        var i = Intent(this@MainActivityE, MainActivityG::class.java)
        startActivity(i)
    }
}