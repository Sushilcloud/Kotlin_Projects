package com.example.sharedpreferances

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var btnSave: Button
    lateinit var btnLoad: Button
    lateinit var name: EditText
    lateinit var age: EditText
    lateinit var adult: CheckBox


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnSave = findViewById(R.id.save)
        btnLoad = findViewById(R.id.load)
        name = findViewById(R.id.name)
        age = findViewById(R.id.age)
        adult = findViewById(R.id.adult)

        val sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE)
        val editor = sharedPreferences.edit()

        btnSave.setOnClickListener {

            val name=name.text.toString()
            val age=age.text.toString().toInt()
            val isAdult=adult.isChecked

            editor.putString("name",name)
            editor.putInt("age",age)
            editor.putBoolean("isAdult",isAdult)
            editor.apply()

        }









        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnLoad.setOnClickListener {
            val name=sharedPreferences.getString("name","")
            val age=sharedPreferences.getInt("age",0)
            val isAdult=sharedPreferences.getBoolean("isAdult",false)

            this.name.setText(name)
            this.age.setText(age.toString())
            this.adult.isChecked=isAdult
        }
    }
}