package com.venancio.ferre.parquespabloferreirim

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mainView = findViewById<View>(R.id.main)
        val toolbar = findViewById<View>(R.id.materialToolbar)

        ViewCompat.setOnApplyWindowInsetsListener(mainView) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            
            // Aplicar la altura de la barra de estado (donde está la hora) como padding superior del Toolbar
            toolbar.setPadding(
                toolbar.paddingLeft,
                systemBars.top,
                toolbar.paddingRight,
                toolbar.paddingBottom
            )

            // El contenedor principal solo aplica padding para los lados y la barra de navegación inferior
            mainView.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom)

            insets
        }
    }
}