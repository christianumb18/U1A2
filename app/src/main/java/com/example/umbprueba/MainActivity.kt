package com.example.umbprueba

import android.content.Context
import android.content.Intent
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.navigation.findNavController

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Handler(Looper.getMainLooper()).postDelayed({
            redirect(this);
        }, 3000)
    }

    private fun redirect(context: Context) {
        val intent = Intent(context, MainMenu::class.java)
        startActivity(intent);
    }
}