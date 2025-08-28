package com.example.everyentry_on_edittext_saved_as_dropdown

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var autoCompleteTextView: AutoCompleteTextView
    private val textEntries = mutableListOf<String>()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        autoCompleteTextView = findViewById(R.id.autoCompleteTextView)

        // Initialize the adapter with the list of entries
        adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, textEntries)
        autoCompleteTextView.setAdapter(adapter)

        // Add a TextWatcher to listen for text changes
        autoCompleteTextView.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // No action needed here
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // Add the current text to the list if it's not empty
                if (!s.isNullOrEmpty()) {
                    textEntries.add(s.toString())
                    adapter.notifyDataSetChanged()
                    autoCompleteTextView.setText("")  // Clear the AutoCompleteTextView after adding
                }
            }

            override fun afterTextChanged(s: Editable?) {
                // No action needed here
            }
        })


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}