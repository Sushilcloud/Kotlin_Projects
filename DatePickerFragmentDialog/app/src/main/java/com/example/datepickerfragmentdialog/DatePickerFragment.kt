package com.example.datepickerfragmentdialog

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import java.util.Calendar

class DatePickerFragment: Fragment() {

    private lateinit var editTextDate: EditText
    private lateinit var buttonOpenDatePicker: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_date_picker, container, false)

        editTextDate = view.findViewById(R.id.editTextDate)
        buttonOpenDatePicker = view.findViewById(R.id.buttonOpenDatePicker)

        buttonOpenDatePicker.setOnClickListener {
            openDatePicker()
        }

        return view
    }

    private fun openDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            requireContext(),
            { _, selectedYear, selectedMonth, selectedDayOfMonth ->
                val date = "$selectedDayOfMonth/${selectedMonth + 1}/$selectedYear"
                editTextDate.setText(date)
            },
            year,
            month,
            day
        )

        datePickerDialog.show()
    }
}