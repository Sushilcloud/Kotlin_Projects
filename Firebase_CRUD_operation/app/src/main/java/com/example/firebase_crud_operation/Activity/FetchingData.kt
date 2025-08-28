package com.example.firebase_crud_operation.Activity

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.firebase_crud_operation.R
import com.example.firebase_crud_operation.adapters.EmpAdapter
import com.example.firebase_crud_operation.models.EmployeeModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.core.view.View

class FetchingData : AppCompatActivity() {

    private lateinit var empRecyclerView:RecyclerView
    private lateinit var tvLoadingdata:TextView
    private lateinit var emplist:ArrayList<EmployeeModel>
    private lateinit var dbref:DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_fetching_data)




        empRecyclerView=findViewById(R.id.rvEmp)

        empRecyclerView.layoutManager=LinearLayoutManager(this)
        empRecyclerView.setHasFixedSize(true)
        tvLoadingdata=findViewById(R.id.tvLoadingdata)

        emplist= arrayListOf<EmployeeModel>()

        getEmployeeDate()


    }

    private fun getEmployeeDate(){

        empRecyclerView.visibility = android.view.View.GONE
       tvLoadingdata.visibility=android.view.View.VISIBLE

        dbref=FirebaseDatabase.getInstance().getReference("Employees")
        dbref.addValueEventListener(object :ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                emplist.clear()
                if (snapshot.exists()) {
                    for (empSnap in snapshot.children){
                    val empdate = empSnap.getValue(EmployeeModel::class.java)
                    emplist.add(empdate!!)
                    }

                    val mAdapter=EmpAdapter(emplist)
                    empRecyclerView.adapter=mAdapter
                    empRecyclerView.visibility=android.view.View.VISIBLE
                  tvLoadingdata.visibility=android.view.View.GONE

            }
        }
            override fun onCancelled(error: DatabaseError) {

            }

        })


    }
}