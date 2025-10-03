package com.example.umbprueba

import android.content.Intent
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.widget.Button

class MainMenu: AppCompatActivity() {

    private lateinit var btn_umb_page: Button;
    private lateinit var btn_search_pages: Button;
    private lateinit var btn_messages: Button;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_menu)

        btn_umb_page = findViewById<Button>(R.id.btn_umb);
        btn_search_pages = findViewById<Button>(R.id.btn_search_pages);
        btn_messages = findViewById<Button>(R.id.btn_messages);
        btn_umb_page.setOnClickListener {
            val myIntent = Intent(this, PageUMB::class.java)
            startActivity(myIntent)
        }
        btn_search_pages.setOnClickListener {
            val myIntent = Intent(this, SearchPages::class.java)
            startActivity(myIntent)
        }
        btn_messages.setOnClickListener {
            val myIntent = Intent(this, Messages::class.java)
            startActivity(myIntent)
        }
    }
}