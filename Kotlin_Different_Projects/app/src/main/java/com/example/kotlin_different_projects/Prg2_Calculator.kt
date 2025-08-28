package com.example.kotlin_different_projects

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Prg2_Calculator : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_prg2_calculator)

        var num1=findViewById<EditText>(R.id.num1)
        var num2=findViewById<EditText>(R.id.num2)
        val add=findViewById<Button>(R.id.add)
        val sub=findViewById<Button>(R.id.subtract)
        val multipl=findViewById<Button>(R.id.multiply)
        val div=findViewById<Button>(R.id.division)

        add.setOnClickListener {

            val n1=num1.text.toString().toIntOrNull()
            val n2=num2.text.toString().toIntOrNull()

            if(n1!=null && n2!=null)
            {
                val sum=n1+n2
                Toast.makeText(this,"Sum of two number is  $sum", Toast.LENGTH_SHORT).show()
            }
        }

        sub.setOnClickListener {

            val n1=num1.text.toString().toIntOrNull()
            val n2=num2.text.toString().toIntOrNull()

            if(n1!=null && n2!=null)
            {
                val sum=n1-n2
                Toast.makeText(this,"Sum of two number is  $sum", Toast.LENGTH_SHORT).show()
            }
        }
        multipl.setOnClickListener {

            val n1=num1.text.toString().toIntOrNull()
            val n2=num2.text.toString().toIntOrNull()

            if(n1!=null && n2!=null)
            {
                val sum=n1*n2
                Toast.makeText(this,"Sum of two number is  $sum", Toast.LENGTH_SHORT).show()
            }
        }
        div.setOnClickListener {

            val n1=num1.text.toString().toIntOrNull()
            val n2=num2.text.toString().toIntOrNull()

            if(n1!=null && n2!=null)
            {
                val sum=n1/n2
                Toast.makeText(this,"Sum of two number is  $sum", Toast.LENGTH_SHORT).show()
            }
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


}