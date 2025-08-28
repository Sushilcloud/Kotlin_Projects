package com.example.daburssmapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var btnSsmDailyReport: Button
    lateinit var btnStockiestClosingStock: Button
    lateinit var btnExpiry: Button

    lateinit var btnRetailerMaser1:Button
    lateinit var btnMarketExpiry:Button
    lateinit var ssmAttendance: Button
    lateinit var btnRate:Button
    lateinit var btnEmpLogin:Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnSsmDailyReport=findViewById(R.id.btnSsmDailyReport)
        btnStockiestClosingStock=findViewById(R.id.btnClosingStockReport)

        btnRetailerMaser1=findViewById(R.id.btnRetailerMasterReport1)
        btnMarketExpiry=findViewById(R.id.btnMarketExpiry)
        btnRate=findViewById(R.id.btnRateCalculation)
        ssmAttendance=findViewById(R.id.btnSSmAttendance)
        btnEmpLogin=findViewById(R.id.btnEmpLogin)

        btnSsmDailyReport.setOnClickListener {
            val intent= Intent(this,SSM_Daily_Sales_Report_Create::class.java)
            startActivity(intent)
        }

        btnStockiestClosingStock.setOnClickListener{
            val intent= Intent(this,Stockiest_Closingstock_Create::class.java)
            startActivity(intent)
        }



        btnRetailerMaser1.setOnClickListener {
            val intent= Intent(this,RetailerMasterCreateF::class.java)
            startActivity(intent)
        }


        btnMarketExpiry.setOnClickListener {
            val intent= Intent(this,MarketExpiry_Create::class.java)
            startActivity(intent)
        }

        btnRate.setOnClickListener {
            val intent= Intent(this,RateCalculation::class.java)
            startActivity(intent)
        }

        ssmAttendance.setOnClickListener {
            val intent= Intent(this,SSM_Attendance::class.java)
            startActivity(intent)
        }
        btnEmpLogin.setOnClickListener {
            val intent= Intent(this,Emp_Login::class.java)
            startActivity(intent)
        }

    }
}