package com.example.umbprueba

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class ViewData: AppCompatActivity() {

    private lateinit var backBtn: Button;
    private lateinit var name_txtView: TextView;
    private lateinit var lastname_txtView: TextView;
    private lateinit var age_txtView: TextView;

    private lateinit var nameTxt: String;
    private lateinit var lastnameTxt: String;
    private lateinit var ageTxt: String;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_messages_two)

        val extras = intent.extras
        if (extras != null) {
            nameTxt = extras.getString("paramName").toString()
            lastnameTxt = extras.getString("paramLastname").toString()
            ageTxt = extras.getString("paramAge").toString()
        }

        name_txtView = findViewById(R.id.txtViewName);
        lastname_txtView = findViewById(R.id.txtViewlastname);
        age_txtView = findViewById(R.id.txtViewAge);

        name_txtView.text = nameTxt;
        lastname_txtView.text = lastnameTxt;
        age_txtView.text = ageTxt;

        backBtn = findViewById(R.id.btnBack);
        backBtn.setOnClickListener {
            onClickBack(this)
        }
    }

    private fun onClickBack(context: Context) {
        val i: Intent = Intent(context, ViewData::class.java)
        startActivity(i);
    }
}