package com.example.kotlin_different_projects

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Prg1_Sum_Of_Two_Number : AppCompatActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_prg1_sum_of_two_number)

        var n1 = findViewById<EditText>(R.id.num1);
        var n2=findViewById<EditText>(R.id.num2);
        val btn=findViewById<Button>(R.id.add);

        btn.setOnClickListener {
            val n1=n1.text.toString().toIntOrNull()
            val n2=n2.text.toString().toIntOrNull()

            if(n1!=null && n2!=null)
            {
                val sum=n1+n2
                Toast.makeText(this,"Sum of two number is  $sum",Toast.LENGTH_SHORT).show()
            }
        }


    }
}