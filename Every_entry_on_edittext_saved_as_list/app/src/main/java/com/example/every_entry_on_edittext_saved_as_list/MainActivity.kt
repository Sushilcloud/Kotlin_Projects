package com.example.every_entry_on_edittext_saved_as_list

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var editText: EditText
    private lateinit var listView: ListView
    private val textEntries = mutableListOf<String>()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        editText = findViewById(R.id.editText)
        listView = findViewById(R.id.listView)

        // Initialize the adapter and set it to the ListView
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, textEntries)
        listView.adapter = adapter

        // Set a TextWatcher to listen for text changes
        editText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // No action needed here
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // Add the current text to the list
                if (!s.isNullOrEmpty()) {
                    textEntries.add(s.toString())
                    adapter.notifyDataSetChanged()
                    editText.setText("")  // Clear the EditText after adding
                }
            }

            override fun afterTextChanged(s: Editable?) {
                // No action needed here
            }
        })
0


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}