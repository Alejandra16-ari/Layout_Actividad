package com.example.aplicacion

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class Inicio : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio)

        // Después de 3 segundos pasa a Sesion
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, Sesion::class.java)
            startActivity(intent)
            finish()
        }, 3000)
    }
}