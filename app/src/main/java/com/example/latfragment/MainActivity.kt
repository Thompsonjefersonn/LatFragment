package com.example.latfragment

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.leftFragmentContainer, SwitcherFragment())
                .replace(R.id.rightFragmentContainer, ResultFragment())
                .commit()
        }

        val etA = findViewById<EditText>(R.id.etA)
        val etB = findViewById<EditText>(R.id.etB)
        val btnPlus = findViewById<Button>(R.id.btnPlus)

        btnPlus.setOnClickListener {
            val a = etA.text.toString().toDoubleOrNull() ?: 0.0
            val b = etB.text.toString().toDoubleOrNull() ?: 0.0
            val result = a + b


            val frag = supportFragmentManager.findFragmentById(R.id.rightFragmentContainer) as? ResultFragment
            frag?.setResult(result)
        }
    }



}
