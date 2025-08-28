package com.example.firebase_crud_operation.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.firebase_crud_operation.R
import com.example.firebase_crud_operation.models.EmployeeModel

class EmpAdapter (private val emplist:ArrayList<EmployeeModel>) :
    RecyclerView.Adapter<EmpAdapter.ViewHolder>(){


        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val itemview=LayoutInflater.from(parent.context).inflate(R.layout.emp_list_item,parent,false)
            return ViewHolder(itemview)

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val currentEmp =emplist[position]
        holder.tvEmpname.text=currentEmp.empName
    }



    override fun getItemCount(): Int {
        return emplist.size
    }

    class ViewHolder( itemView: View): RecyclerView.ViewHolder(itemView){

    val  tvEmpname : TextView=itemView.findViewById(R.id.tvEmpname)
    }
}