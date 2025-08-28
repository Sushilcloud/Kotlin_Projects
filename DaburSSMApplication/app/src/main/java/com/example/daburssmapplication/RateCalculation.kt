package com.example.daburssmapplication

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RateCalculation : AppCompatActivity() {

    private lateinit var spinner: Spinner
    private lateinit var retMargin: TextView
    private lateinit var gst: TextView
    private lateinit var upc: TextView
    private lateinit var textView: TextView

    private val brandData= hashMapOf(
        "Real Ltr" to BrandInfo("13%","12%","12"),
        "Active Ltr" to BrandInfo("13%","12%","12"),
        "Real 200ml" to BrandInfo("13%","12%","30"),
        "Real 200ml " to BrandInfo("13%","12%","30"),
        "Coconut Water Pet" to BrandInfo("10%","12%","60"),
        "Coconut Water Tetra 200 ml" to BrandInfo("10%","12%","30"),
        "Coconut Water Aloevera & Lemon 200 ml" to BrandInfo("10%","12%","60"),
        "Coconut Water Tetra 1 Ltr " to BrandInfo("10%","12%","12"),
        "MilkShake" to BrandInfo("10%","12%","30"),
        "Real 125ml " to BrandInfo("10%","12%","40"),
        "Real Koolerz Rs. 10 pet" to BrandInfo("10%","12%","24"),
        "Real Koolerz Pet 250ml" to BrandInfo("10%","12%","24"),
        "Real Koolerz Pet 600ml" to BrandInfo("10%","12%","24"),
        "Real Koolerz Pet 1200ml" to BrandInfo("10%","12%","12"),
        "Real Koolerz Pet 2 Ltr" to BrandInfo("10%","12%","9"),
        "Real Koolerz 150ml-Tetra" to BrandInfo("10%","12%","40"),
        "Real RS 15 Pet" to BrandInfo("10%","12%","30"),
        "Pet 200ml" to BrandInfo("10%","12%","24"),
        "Pet 500ml" to BrandInfo("10%","12%","24"),
        "Real Fizzin 150ml" to BrandInfo("10%","40%","30"),
        "Real Fizzin 250ml" to BrandInfo("10%","40%","30"),
        "Real Fizzin 600ml" to BrandInfo("10%","40%","24"),
        "Real Aloe Power 1 ltr" to BrandInfo("13%","12%","12"),
        "Real Aloe Power 250ml" to BrandInfo("13%","12%","24"),
        "Real Lemon Pet 150ml" to BrandInfo("10%","12%","30"),
        "Real Lemon Pet 250ml" to BrandInfo("10%","12%","24"),
        "Real  Pet 2L" to BrandInfo("10%","12%","6"),
        "Real CAN/Bites" to BrandInfo("13%","12%","24"),
        "Hommade Paste  100gm " to BrandInfo("15%","12%","120"),
        "Hommade Paste  200gm " to BrandInfo("15%","12%","60"),
        "Hommade Paste 25gm " to BrandInfo("15%","12%","300"),
        "Hommade Tomato Puree" to BrandInfo("10%","12%","30"),
        "Capsico" to BrandInfo("15%","12%","48"),
        "Lemoneez 250ml" to BrandInfo("15%","12%","30"),
        "Coconut Milk 200ml" to BrandInfo("12%","12%","30"),
        "Hommade Chutneys  ( All variants)" to BrandInfo("10%","12%","48"),
        "IMLI- CHUTNEY" to BrandInfo("10%","12%","72"),
        "Pickle" to BrandInfo("15%","12%","24"),
        "Tasty Masala" to BrandInfo("10%","12%","864"),
        "Cow Ghee" to BrandInfo("10%","12%","12"),
        "Book Pack" to BrandInfo("13%","12%","4"),
        "Bucket Pack" to BrandInfo("13%","12%","3"),
        "Jute Bag 3L" to BrandInfo("13%","12%","4"),
        "Gift Bag 3L" to BrandInfo("13%","12%","4"),
        "Gift Bag 2L" to BrandInfo("13%","12%","6"),
        "Box Pack" to BrandInfo("13%","12%","12"),
        "Handle Pack" to BrandInfo("13%","12%","8"),
        "Real Koolers Gift Pack" to BrandInfo("10%","12%","6"),
        "Real Mini Pack" to BrandInfo("10%","12%","6"),
        "Real Bites PO6" to BrandInfo("13%","12%","8"),


    )


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_rate_calculation)

        spinner=findViewById(R.id.brandName)
        retMargin=findViewById(R.id.retailerMarginView)
        gst=findViewById(R.id.gstView)
        upc=findViewById(R.id.upcView)



        // Populate spinner with brand names
        val adapter= ArrayAdapter(this,android.R.layout.simple_spinner_item,brandData.keys.toList())
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter=adapter

        // Set item selected listener for the spinner

        spinner.onItemSelectedListener=object:AdapterView.OnItemSelectedListener{
        override fun onItemSelected(parent: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
            val selectedBrand=parent?.getItemAtPosition(p2).toString()
            updateTextView(selectedBrand)
        }

            override fun onNothingSelected(p0: AdapterView<*>?) {
                TODO("Not yet implemented")
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    }

    private fun updateTextView(brandName: String) {
        val brandInfo = brandData[brandName]

        if (brandInfo != null) {


            val gstText = "GST: ${brandInfo.gst}"
            val upcText = "UPC: ${brandInfo.upc}"
            val retM = "Retailer Margin: ${brandInfo.retailerMargin}"

            retMargin.text = retM
            gst.text = gstText
            upc.text = upcText
        } else {
            textView.text = "Brand information not available."
        }
}
}