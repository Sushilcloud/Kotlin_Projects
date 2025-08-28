package com.example.arrayadapter_list_set_textitem

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val enteredTextList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val editText1 = findViewById<AutoCompleteTextView>(R.id.editText1)
        val editText = findViewById<AutoCompleteTextView>(R.id.editText)
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, enteredTextList)
        editText.setAdapter(adapter)

        editText.setOnEditorActionListener { v, actionId, event ->
            val text = editText.text.toString()
            if (text.isNotEmpty() && !enteredTextList.contains(text)) {
                enteredTextList.add(text)
                adapter.notifyDataSetChanged()
            }
            false
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}