package com.example.datepickerfragmentexpirymfg

import android.app.DatePickerDialog
import android.icu.util.Calendar
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class Mfg_Exp_DatePickerFragment:Fragment()  {

    private lateinit var edittextMfg: EditText
    private lateinit var edittextExp: EditText

    private lateinit var buttonMfg: Button
    private lateinit var buttonExp: Button
    private lateinit var buttonSave: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.mfg_exp_fragment_datepicker, container, false)
        edittextMfg = view.findViewById(R.id.editMfg)
        edittextExp = view.findViewById(R.id.editExp)
        buttonMfg = view.findViewById(R.id.mfg)
        buttonExp = view.findViewById(R.id.exp)
        buttonSave = view.findViewById(R.id.save)

        buttonSave.setOnClickListener {

            if (edittextMfg.text.toString().isEmpty() or
                edittextExp.text.toString().isEmpty()
            ) {
                Toast.makeText(requireActivity(), "Please fill all the fields", Toast.LENGTH_SHORT).show()
            } else {
                val url =
                    "https://script.google.com/macros/s/AKfycbytgoQ880V06DCOicTmrA16N8c6CbPFZGGaVEzSNT07NFsN326kaEIMH-lND5xFR3E/exec"
                val stringRequest = object : StringRequest(
                    Request.Method.POST, url, Response.Listener {
                        Toast.makeText(
                            activity,
                            it.toString(),
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    Response.ErrorListener {
                        Toast.makeText(
                            activity,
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
                val requestQueue = Volley.newRequestQueue(activity)
                requestQueue.add(stringRequest)
            }
        }



        buttonMfg.setOnClickListener {
            openDateMFGPicker()
        }

        buttonExp.setOnClickListener {
            openDateExpPicker()
        }
    return view
    }

    private fun openDateMFGPicker() {
    val calendar=Calendar.getInstance()
        val year=calendar.get(Calendar.YEAR)
        val month=calendar.get(Calendar.MONTH)
        val day=calendar.get(Calendar.DAY_OF_MONTH)
        val datePickerDialog = DatePickerDialog(
            requireContext(),
            { _, selectedYear, selectedMonth, selectedDayOfMonth ->
                val date = "$selectedDayOfMonth/${selectedMonth + 1}/$selectedYear"
                edittextMfg.setText(date)


            },
            year,
            month,
            day
        )

        datePickerDialog.show()
    }
    private fun openDateExpPicker() {
        val calendar=Calendar.getInstance()
        val year=calendar.get(Calendar.YEAR)
        val month=calendar.get(Calendar.MONTH)
        val day=calendar.get(Calendar.DAY_OF_MONTH)
        val datePickerDialog = DatePickerDialog(
            requireContext(),
            { _, selectedYear, selectedMonth, selectedDayOfMonth ->
                val date = "$selectedDayOfMonth/${selectedMonth + 1}/$selectedYear"
                edittextExp.setText(date)

            },
            year,
            month,
            day
        )

        datePickerDialog.show()
    }



}