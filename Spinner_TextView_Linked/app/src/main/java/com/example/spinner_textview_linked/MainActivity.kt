package com.example.spinner_textview_linked

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var spinner: Spinner
    private lateinit var textView: TextView
    private val brandData = hashMapOf(
        "Real Ltr" to BrandInfo("15%", "12%"),
        "Real 180ml" to BrandInfo("15%", "12%"),
        "Koolerz Drink " to BrandInfo("10%", "12%"),

        )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinner = findViewById(R.id.brandName)
        textView = findViewById(R.id.brandnameView)

        // Populate spinner with brand names
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, brandData.keys.toList())
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        // Set item selected listener for the spinner
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedBrand = parent?.getItemAtPosition(position) as String
                updateTextView(selectedBrand)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // Do nothing
            }
        }
    }

    private fun updateTextView(brandName: String) {
        val brandInfo = brandData[brandName]

        if (brandInfo != null) {
            val text = "Retailer Margin: ${brandInfo.retailerMargin}\nGST: ${brandInfo.gst}"
            textView.text = text
        } else {
            textView.text = "Brand information not available."
        }
    }
}

