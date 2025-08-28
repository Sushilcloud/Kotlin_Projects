package com.example.expandable_recyclerview

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView

    private lateinit var searchview: SearchView
    private  var mList= ArrayList<LanguageData>()
    private lateinit var adapter: LanguageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        recyclerView = findViewById(R.id.recyclerView)
        searchview= findViewById(R.id.searchViewMain)


        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager= LinearLayoutManager(this)

        addDatatoList()

        adapter= LanguageAdapter(mList)
        recyclerView.adapter=adapter


        searchview.setOnQueryTextListener(object : SearchView.OnQueryTextListener{
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterList(newText)
                return true
            }

        })


    }

    private fun filterList(query:String?) {
        if (query != null) {
            val filteredList = ArrayList<LanguageData>()
            for (i in mList) {
                if (i.title.lowercase().contains(query)) {
                    filteredList.add(i)
                }
            }
            if (filteredList.isEmpty()) {
                Toast.makeText(this, "No Data Found", Toast.LENGTH_SHORT).show()
            } else {
                adapter.setFilteredList(filteredList)
            }
        }
    }
    private fun addDatatoList(){

        mList.add(LanguageData("Java",R.drawable.realltr))
        mList.add(LanguageData("C",R.drawable.realltr))
        mList.add(LanguageData("C++",R.drawable.realltr))
        mList.add(LanguageData("Python",R.drawable.realltr))
        mList.add(LanguageData("Kotlin",R.drawable.realltr))
        mList.add(LanguageData("Java",R.drawable.realltr))
        mList.add(LanguageData("C",R.drawable.realltr))
        mList.add(LanguageData("C++",R.drawable.realltr))
        mList.add(LanguageData("Python",R.drawable.realltr))
        mList.add(LanguageData("Kotlin",R.drawable.realltr))
        mList.add(LanguageData("Java",R.drawable.realltr))
        mList.add(LanguageData("C",R.drawable.realltr))
        mList.add(LanguageData("C++",R.drawable.realltr))
        mList.add(LanguageData("Python",R.drawable.realltr))

    }
}