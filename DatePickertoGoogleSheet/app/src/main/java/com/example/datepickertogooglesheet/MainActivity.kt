package com.example.datepickertogooglesheet

import android.app.DatePickerDialog
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import java.text.SimpleDateFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var edittextMfg: EditText
    private lateinit var edittextExp: EditText

    private lateinit var buttonMfg: Button
    private lateinit var buttonExp: Button
    private lateinit var buttonSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        edittextMfg = findViewById(R.id.editMfg)
        edittextExp = findViewById(R.id.editExp)
        buttonMfg = findViewById(R.id.mfg)
        buttonExp = findViewById(R.id.exp)
        buttonSave = findViewById(R.id.save)

        val myCalendar = Calendar.getInstance()
        val datePicker=DatePickerDialog.OnDateSetListener { view, year, month, dayofmonth ->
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
            buttonMfg.setOnClickListener {
                DatePickerDialog(
                    this, datePicker, myCalendar.get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                    myCalendar.get(Calendar.DAY_OF_MONTH)
                ).show()
            }

        buttonExp.setOnClickListener {
            DatePickerDialog(
                this, datePickerexp, myCalendar.get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                myCalendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

            buttonSave.setOnClickListener {

                if (edittextMfg.text.toString().isEmpty() or
                    edittextExp.text.toString().isEmpty()
                ) {
                    Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()
                } else {
                    val url =
                        "https://script.google.com/macros/s/AKfycbxGGAnRXuOFBJRHz4j29i0f3prYU2Mc7E5BHwV2gYdBmAMmOmTCBRA3S9j4fXqmTRg/exec"
                    val stringRequest = object : StringRequest(
                        Request.Method.POST, url, Response.Listener {
                            Toast.makeText(
                                this@MainActivity,
                                it.toString(),
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        Response.ErrorListener {
                            Toast.makeText(
                                this@MainActivity,
                                it.toString(),
                                Toast.LENGTH_SHORT
                            ).show()
                        }) {
                        override fun getParams(): MutableMap<String, String> {
                            val params = HashMap<String, String>()
                            params["edittextMfg"] = edittextMfg.text.toString()
                            params["edittextExp"] = edittextExp.text.toString()
                            return params
                        }

                    }
                    val requestQueue = Volley.newRequestQueue(this)
                    requestQueue.add(stringRequest)
                }
            }

        }

    private fun updateMFg(myCalendar: Calendar?) {

        val myFormat = "dd-MM-yyyy"
        val sdf=SimpleDateFormat(myFormat, Locale.UK)
        edittextMfg.setText(sdf.format(myCalendar?.time))



    }

    private fun updateExp(myCalendar: Calendar?) {

        val myFormat = "dd-MM-yyyy"
        val sdf=SimpleDateFormat(myFormat, Locale.UK)

        edittextExp.setText(sdf.format(myCalendar?.time))


    }

    }





