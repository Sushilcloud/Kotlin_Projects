package com.example.firebase_crud_operation.Activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.firebase_crud_operation.R

class MainActivity : AppCompatActivity() {

    private lateinit var btnInsertData:Button
    private lateinit var btnFetchData:Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnInsertData=findViewById(R.id.btnInsert)
        btnFetchData=findViewById(R.id.btnFetch)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }

        btnInsertData.setOnClickListener {
            val Intent=Intent(this, Insertion::class.java)
            startActivity(Intent)
        }

        btnFetchData.setOnClickListener {

            val Intent=Intent(this, FetchingData::class.java)
            startActivity(Intent)

        }

    }
}