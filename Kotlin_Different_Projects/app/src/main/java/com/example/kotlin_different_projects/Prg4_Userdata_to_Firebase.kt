package com.example.kotlin_different_projects

import android.os.Bundle
import android.service.autofill.UserData
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.DatabaseReference


class Prg4_Userdata_to_Firebase : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_prg4_userdata_to_firebase)


        // Initialize Firebase
        val firebasedatabase=FirebaseDatabase.getInstance()



       val  database = firebasedatabase.reference.child("OutletData")

        val outletname=findViewById<EditText>(R.id.outlet_name)
        val outletaddress=findViewById<EditText>(R.id.outlet_address)
        val outletphone=findViewById<EditText>(R.id.outlet_phone)

        val submit=findViewById<Button>(R.id.submit)

        submit.setOnClickListener{

            val name=outletname.text.toString()
            val address=outletaddress.text.toString()
            val phone=outletphone.text.toString().toIntOrNull() ?:0

            sendtoFirebase(name,address,phone)

        }



        }
    }

    private fun sendtoFirebase(name:String,address:String,phone:Int){
        val data=OutletData(name,address,phone)
        val userDataRefernce=data.push()
        userDataReference.setvalue(userdata)
    }
}
        data class UserData(val name:String, val address:String, val phone:Int)