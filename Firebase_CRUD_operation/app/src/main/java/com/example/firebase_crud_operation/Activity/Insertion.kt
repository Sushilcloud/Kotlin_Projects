package com.example.firebase_crud_operation.Activity

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.firebase_crud_operation.models.EmployeeModel
import com.example.firebase_crud_operation.R
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class Insertion : AppCompatActivity() {


    private lateinit var etEmpname: EditText

    private lateinit var etEmpAge: EditText
    private lateinit var etEmpSalary: EditText
    private lateinit var btSaveData: Button

    private lateinit var dbref : DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_insertion)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etEmpname=findViewById(R.id.etEmpname)
        etEmpAge=findViewById(R.id.etEmpAge)
        etEmpSalary=findViewById(R.id.etEmpSalary)
        btSaveData=findViewById(R.id.btSaveData)

        dbref= FirebaseDatabase.getInstance().getReference("Employees")

        btSaveData.setOnClickListener{

            savEmployeedata()
        }




    }

    private fun savEmployeedata() {

        // getting value

        val empname=etEmpname.text.toString()
        val empage=etEmpAge.text.toString()
        val empsalary=etEmpSalary.text.toString()

        if(empname.isEmpty()){
            etEmpname.error="Please enter name"
        }

        if(empage.isEmpty()){
            etEmpAge.error="Please enter name"
        }

        if(empsalary.isEmpty()){
            etEmpSalary.error="Please enter name"
        }

        val empId=dbref.push().key!!

        val employeeModel= EmployeeModel(empId,empname,empage,empsalary)
        dbref.child(empId).setValue(employeeModel)
            .addOnCompleteListener{
            Toast.makeText(this,"Data insertion succussfully",Toast.LENGTH_SHORT).show()
            }.addOnFailureListener{
                Toast.makeText(this,"Error",Toast.LENGTH_SHORT).show()
            }

    }


}