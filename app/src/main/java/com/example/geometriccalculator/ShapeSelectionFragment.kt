package com.example.geometriccalculator

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class ShapeSelectionFragment : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fragment_shape_selection)
        val button = findViewById<Button>(R.id.btnGoToThird)
        button.setOnClickListener {
            val intent = Intent(this, ResultFragment::class.java)
            startActivity(intent)
        }

        val button2 = findViewById<Button>(R.id.btnBack)
        button2.setOnClickListener {
            val intent2 = Intent(this, LoginFragment::class.java)
            startActivity(intent2)
        }
    }
}