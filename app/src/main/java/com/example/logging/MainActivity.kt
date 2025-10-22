package com.example.logging

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import timber.log.Timber

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Timber.plant(Timber.DebugTree())

        val edit = findViewById<EditText>(R.id.edit_text)
        val btnLog = findViewById<Button>(R.id.button_log)
        val btnTimber = findViewById<Button>(R.id.button_timber)

        btnLog.setOnClickListener {
            val text = edit.text.toString()
            Log.v("From EditText", text)
        }

        btnTimber.setOnClickListener {
            val text = edit.text.toString()
            Timber.v(text)
        }
    }
}
