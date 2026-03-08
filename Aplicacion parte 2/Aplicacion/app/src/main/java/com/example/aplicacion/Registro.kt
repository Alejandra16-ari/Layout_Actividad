package com.example.aplicacion

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class Registro : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val btnvolver = findViewById<ImageView>(R.id.btnvolver)

        btnvolver.setOnClickListener {
            finish()
        }
    }
}