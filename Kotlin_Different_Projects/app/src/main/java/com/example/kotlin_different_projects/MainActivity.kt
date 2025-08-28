package com.example.kotlin_different_projects

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val sum=findViewById<Button>(R.id.sum_of_two_number)
        val calculator=findViewById<Button>(R.id.calculator)
        val calculator_method=findViewById<Button>(R.id.calculator_method)

        sum.setOnClickListener{

            val Intent=Intent(this, Prg1_Sum_Of_Two_Number ::class.java)
            startActivity(Intent)
        }

        calculator.setOnClickListener{

            val Intent=Intent(this, Prg2_Calculator ::class.java)
            startActivity(Intent)
        }

        calculator_method.setOnClickListener{

            val Intent=Intent(this, Prg3_Calculator_with_method ::class.java)
            startActivity(Intent)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}