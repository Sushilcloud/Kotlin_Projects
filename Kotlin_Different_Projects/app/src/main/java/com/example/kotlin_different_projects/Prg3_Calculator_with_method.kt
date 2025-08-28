package com.example.kotlin_different_projects

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Prg3_Calculator_with_method : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_prg3_calculator_with_method)


        var num1 = findViewById<EditText>(R.id.num1)
        var num2 = findViewById<EditText>(R.id.num2)
        val add = findViewById<Button>(R.id.add)
        val sub = findViewById<Button>(R.id.subtract)
        val multipl = findViewById<Button>(R.id.multiply)
        val div = findViewById<Button>(R.id.division)

        add.setOnClickListener {

            val n1 = num1.text.toString().toIntOrNull() ?: 0
            val n2 = num2.text.toString().toIntOrNull() ?: 0

            val sum = add(n1, n2)
            Toast.makeText(this, "Sum of two number is  $sum", Toast.LENGTH_SHORT).show()


            val subtrack = sub(n1, n2)
            Toast.makeText(this, "Sum of two number is  $subtrack", Toast.LENGTH_SHORT).show()

            val multi = multiply(n1, n2)
            Toast.makeText(this, "Sum of two number is  $multi", Toast.LENGTH_SHORT).show()

            val div = divide(n1, n2)
            Toast.makeText(this, "Sum of two number is  $multi", Toast.LENGTH_SHORT).show()
        }

    }






    fun add(n1: Int,n2: Int) : Int{

        return  n1+n2
    }
    fun sub(n1: Int,n2: Int) : Int{

    return  n1-n2
    }
    fun multiply(n1: Int,n2: Int) : Int{

        return  n1*n2
    }
    fun divide(n1: Int,n2: Int) : Int{

        return  n1/n2
    }



}