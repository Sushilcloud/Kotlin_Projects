package com.example.datepickerdialog_with_fragment

import android.app.DatePickerDialog
import android.app.Dialog
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.DatePicker
import androidx.fragment.app.DialogFragment
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.fragment.app.setFragmentResult

class DatePickerFragment: DialogFragment(), DatePickerDialog.OnDateSetListener {

    private val calendar=Calendar.getInstance()

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val year=calendar.get(Calendar.YEAR)
        val month=calendar.get(Calendar.MONTH)
        val day=calendar.get(Calendar.DAY_OF_MONTH)
        return DatePickerDialog(requireActivity(),this,year,month,day)
    }
    override fun onDateSet(view: DatePicker?, year: Int, month: Int, dayofMonth: Int) {
        calendar.set(Calendar.YEAR,year)
        calendar.set(Calendar.MONTH,month)
        calendar.set(Calendar.DAY_OF_MONTH,dayofMonth)

        val selectedDate=SimpleDateFormat("dd-MM-yyyy", Locale.ENGLISH).format(calendar.time)
        val selectedDateBundle=Bundle()
        selectedDateBundle.putString("SELECTED_DATE",selectedDate)
        setFragmentResult("REQUEST_KEY",selectedDateBundle)

    }
}