package com.example.tost

import android.content.Context
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ImageButton





class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun buttonClicked(view: View) {
        when (view.id) {
            R.id.kot -> Toast.makeText(this, "Вы нажали на первого котика", Toast.LENGTH_SHORT).show()
            R.id.kot2 -> Toast.makeText(this, "вы нажали на второго котика", Toast.LENGTH_SHORT).show()
            R.id.kot3 -> Toast.makeText(this, "вы нажали на третьего котика", Toast.LENGTH_SHORT).show()
        }
    }
}
