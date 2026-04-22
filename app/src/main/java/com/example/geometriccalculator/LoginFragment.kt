package com.example.geometriccalculator

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class LoginFragment : AppCompatActivity() {
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fragment_login)

        val prefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        var login = findViewById<EditText>(R.id.etLogin)
        var password = findViewById<EditText>(R.id.etPassword)

        findViewById<Button>(R.id.btnRegister).setOnClickListener {
            val l = login.text.toString().trim()
            val p = password.text.toString().trim()
            val sl = prefs.getString("login", "")
            val sp = prefs.getString("password", "")

            if(sl=="")
            {
                if(l.isNotEmpty() && p.isNotEmpty())
                {
                    prefs.edit().putString("login", l).putString("password", p).apply()
                    startActivity(Intent(this, ShapeSelectionFragment::class.java))
                }
                else {
                    Toast.makeText(this, "ВВедите даненые", Toast.LENGTH_SHORT).show()
                }
            }

            else{
                if(l==sl && p==sp)
                {
                    startActivity(Intent(this, ShapeSelectionFragment::class.java))
                }
                else Toast.makeText(this, "Ошибка", Toast.LENGTH_LONG).show()
            }
        }




    }
}