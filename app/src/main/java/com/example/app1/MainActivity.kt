package com.example.app1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val greetingTextView = findViewById<TextView>(R.id.tvHello);
        val inputFieldView = findViewById<EditText>(R.id.tvName);
        val submitButton = findViewById<Button>(R.id.submitBtn);
        submitButton.setOnClickListener{
            val enteredName = inputFieldView.text.toString();
            val message = "Welcome $enteredName"
            greetingTextView.text = message
        }

    }
}