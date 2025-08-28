package com.example.daburssmapplication

import android.app.DatePickerDialog
import android.icu.util.Calendar
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import java.text.SimpleDateFormat
import java.util.Locale

class MarketExpiry_Create : AppCompatActivity() {

  lateinit var stockiestName:EditText
  lateinit var ssmName:EditText
  lateinit var townName:EditText
  lateinit var beatName:EditText
  lateinit var retailerName:EditText
  lateinit var itemName:EditText
  lateinit var batchName:EditText
  lateinit var mfg:EditText
  lateinit var expDate:EditText
  lateinit var mrpProduct:EditText
  lateinit var qtyProduct:EditText
  lateinit var totalValue:TextView

 private lateinit var savetoDrive:Button
 private lateinit var mfgButton:Button
 private lateinit var expButton:Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_market_expiry_create)

        stockiestName=findViewById(R.id.editStockiestName)
        ssmName=findViewById(R.id.editSsmName)
        townName=findViewById(R.id.editTownName)
        beatName=findViewById(R.id.editBeatName)
        retailerName=findViewById(R.id.editRetailerName)
        itemName=findViewById(R.id.editItemName)
        batchName=findViewById(R.id.editBatchNo)

        mfgButton=findViewById(R.id.mfgButton)
        expButton=findViewById(R.id.expButton)

        mfg=findViewById(R.id.editMfg)
        expDate=findViewById(R.id.editExp)

        mrpProduct=findViewById(R.id.editItemMRP)
        qtyProduct=findViewById(R.id.editItemQty)
        totalValue=findViewById(R.id.totalValue)
        savetoDrive=findViewById(R.id.btnSavetoDrive)

        val myCalendar = Calendar.getInstance()
        val datePicker= DatePickerDialog.OnDateSetListener { view, year, month, dayofmonth ->
            myCalendar.set(Calendar.YEAR, year)
            myCalendar.set(Calendar.MONTH, month)
            myCalendar.set(Calendar.DAY_OF_MONTH, dayofmonth)
            updateMFg(myCalendar)
        }
        val datePickerexp=DatePickerDialog.OnDateSetListener { view, year, month, dayofmonth ->
            myCalendar.set(Calendar.YEAR, year)
            myCalendar.set(Calendar.MONTH, month)
            myCalendar.set(Calendar.DAY_OF_MONTH, dayofmonth)
            updateExp(myCalendar)
        }

       mfgButton.setOnClickListener {
            DatePickerDialog(
                this, datePicker, myCalendar.get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                myCalendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        expButton.setOnClickListener {
            DatePickerDialog(
                this, datePickerexp, myCalendar.get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                myCalendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }


        savetoDrive.setOnClickListener {
            if(stockiestName.text.toString().isEmpty()
                or ssmName.text.toString().isEmpty()
                or townName.text.toString().isEmpty()
                or beatName.text.toString().isEmpty()
                or retailerName.text.toString().isEmpty()
                or itemName.text.toString().isEmpty()
                or batchName.text.toString().isEmpty()
                or mfg.text.toString().isEmpty()
                or expDate.text.toString().isEmpty()

                or mfg.text.toString().isEmpty()
                or expDate.text.toString().isEmpty()
                or mrpProduct.text.toString().isEmpty()
                or qtyProduct.text.toString().isEmpty()

               )
            {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()}
        else{
            val url="https://script.google.com/macros/s/AKfycbzC9wcM_91nuEQ2PRujPM9op2dZxOg6ekSSGsH1FAa3eANdVvI1ZhJEGZXuR8diIQ5BCg/exec"
            val stringRequest=object : StringRequest(
                Request.Method.POST,url
                , Response.Listener {
                    Toast.makeText(this@MarketExpiry_Create,it.toString(),Toast.LENGTH_SHORT).show()
                },
                Response.ErrorListener {
                    Toast.makeText(this@MarketExpiry_Create,it.toString(),Toast.LENGTH_SHORT).show()
                }){

                override fun getParams(): MutableMap<String, String> {
                    val params=HashMap<String,String>()
                    params["stockiestName"]=stockiestName.text.toString()
                    params["townName"]=townName.text.toString()
                    params["ssmName"]=ssmName.text.toString()
                    params["beatName"]=beatName.text.toString()
                    params["retailerName"]=retailerName.text.toString()
                    params["itemName"]=itemName.text.toString()
                    params["batchName"]=batchName.text.toString()
                    params["mfg"]=mfg.text.toString()
                    params["expDate"]=expDate.text.toString()
                    params["mrpProduct"]=mrpProduct.text.toString()
                    params["qtyProduct"]=qtyProduct.text.toString()
                    params["totalValue"]=totalValue.text.toString()




                    return params



                }
            }
                val requestQueue= Volley.newRequestQueue(this)
                requestQueue.add(stringRequest)

                val alertDialogBuilder= AlertDialog.Builder(this@MarketExpiry_Create)
                alertDialogBuilder.setTitle("You have submitted Data")

                alertDialogBuilder.setCancelable(false)
                alertDialogBuilder.setPositiveButton("Ok") { _, _ ->
                    finish()

                }
                alertDialogBuilder.setNegativeButton("No"){_,_ ->
                    Toast.makeText(this, "No", Toast.LENGTH_SHORT).show()
                }
                alertDialogBuilder.setNeutralButton("Cancel"){_,_ ->
                    Toast.makeText(this, "Clicked Cancel", Toast.LENGTH_SHORT).show()
                }
                val alertDialogBox=alertDialogBuilder.create()
                alertDialogBox.show()

                val total=mrpProduct.text.toString().toDouble()*qtyProduct.text.toString().toDouble()
                totalValue.setText(total.toString())

            }






        }







        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    }
    private fun updateMFg(myCalendar: Calendar?) {

        val myFormat = "dd-MM-yyyy"
        val sdf= SimpleDateFormat(myFormat, Locale.UK)
       mfg.setText(sdf.format(myCalendar?.time))
    }

    private fun updateExp(myCalendar: Calendar?) {

        val myFormat = "dd-MM-yyyy"
        val sdf=SimpleDateFormat(myFormat, Locale.UK)

        expDate.setText(sdf.format(myCalendar?.time))


    }
}