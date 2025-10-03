package com.example.umbprueba

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText


class Messages: AppCompatActivity()  {

    private lateinit var name_input: EditText;
    private lateinit var lastname_input: EditText;
    private lateinit var age_input: EditText;

    private lateinit var submitBtn: Button;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_messages_one)

        name_input = findViewById(R.id.nameInput);
        lastname_input = findViewById(R.id.lastnameInput);
        age_input = findViewById(R.id.ageInput);

        submitBtn = findViewById(R.id.btnSend);
        submitBtn.setOnClickListener {
            onClickSubmit(this)
        }
    }

    private fun onClickSubmit(context: Context) {
        val name :String = name_input.text.toString()
        val lastname :String = lastname_input.text.toString()
        val age :String = age_input.text.toString()

        if (name.isEmpty() || lastname.isEmpty() || age.isEmpty()) {
            showAlertDialog(context)
        } else {
            val i: Intent = Intent(context, ViewData::class.java)
            i.putExtra("paramName",name);
            i.putExtra("paramLastname",lastname);
            i.putExtra("paramAge",age);
            startActivity(i);
        }
    }

    private fun showAlertDialog(context: Context) {
        val builder = android.app.AlertDialog.Builder(context)
        builder.setTitle("Falta información.")
        builder.setMessage("Por favor llene todos los campos antes de continuar.")
        builder.setPositiveButton("OK") { dialog, _ ->
            dialog.dismiss()
        }
        val dialog = builder.create()
        dialog.show()
    }
}