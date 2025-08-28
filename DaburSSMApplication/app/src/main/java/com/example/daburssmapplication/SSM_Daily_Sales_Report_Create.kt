package com.example.daburssmapplication

import android.os.Bundle
import android.service.autofill.Validators.or
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.w3c.dom.Text
import java.io.StringReader

class SSM_Daily_Sales_Report_Create : AppCompatActivity() {

    lateinit var ssmName: EditText
    lateinit var townName: EditText
    lateinit var beatName: EditText
    lateinit var totalOrder: EditText
    lateinit var totalLines: EditText
    lateinit var realLtr: EditText
    lateinit var real180ml: EditText
    lateinit var activeLtr: EditText
    lateinit var coconutwaterPet: EditText
    lateinit var coconutwaterTetra: EditText
    lateinit var real125ml: EditText
    lateinit var koolerz250mlPet: EditText
    lateinit var koolerz600mlPet: EditText
    lateinit var koolerz1200mlPet: EditText
    lateinit var koolerz2LtrPet: EditText
    lateinit var koolerz150mlPet: EditText
    lateinit var realPet200ml: EditText
    lateinit var realPet500ml: EditText
    lateinit var milkshake: EditText
    lateinit var ggrs5: EditText
    lateinit var gingergarlic100gm: EditText
    lateinit var gingergarlic200gm: EditText
    lateinit var tomotopuree: EditText
    lateinit var coconutmilk: EditText
    lateinit var chutney: EditText
    lateinit var hajmolajeera: EditText
    lateinit var fizz:EditText
    lateinit var cowGhee: EditText
    lateinit var remark:EditText
    lateinit var totalamount:TextView
    lateinit var btnSavetoDrive: Button
    lateinit var btnTodayValue:Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ssm_daily_sales_report_create)

        ssmName = findViewById(R.id.editSsmName)
        townName = findViewById(R.id.editTownName)
        beatName = findViewById(R.id.editBeatName)
        totalOrder = findViewById(R.id.editTotalOrder)
        totalLines = findViewById(R.id.editTotalLines)
        realLtr = findViewById(R.id.editRealLtrCases)
        real180ml = findViewById(R.id.editReal180mlCases)
        activeLtr = findViewById(R.id.activeLtrCases)
        coconutwaterPet = findViewById(R.id.coconutwaterPet)
        coconutwaterTetra = findViewById(R.id.coconutwaterTetra)
        real125ml = findViewById(R.id.real125ml)
        koolerz250mlPet = findViewById(R.id.koolerz250mlPet)
        koolerz600mlPet = findViewById(R.id.koolerz600mlPet)
        koolerz1200mlPet = findViewById(R.id.koolerz1200mlPet)
        koolerz2LtrPet = findViewById(R.id.koolerz2LtrPet)
        koolerz150mlPet = findViewById(R.id.koolerz150mlPet)
        realPet200ml = findViewById(R.id.realPet200ml)
        realPet500ml = findViewById(R.id.realPet500ml)
        milkshake = findViewById(R.id.milkshake)
        ggrs5 = findViewById(R.id.ggrs5)
        gingergarlic100gm = findViewById(R.id.gingergarlic100gm)
        gingergarlic200gm = findViewById(R.id.gingergarlic200gm)
        tomotopuree = findViewById(R.id.tomotopuree)
        coconutmilk = findViewById(R.id.coconutmilk)
        chutney = findViewById(R.id.chutney)
        hajmolajeera = findViewById(R.id.hajmolajeera)
        fizz = findViewById(R.id.fizz)
        cowGhee = findViewById(R.id.cowGhee)
        remark = findViewById(R.id.remarkssm)
        btnTodayValue=findViewById(R.id.btngetValue)
        btnSavetoDrive = findViewById(R.id.btnSavetoDrive)
        totalamount=findViewById(R.id.totalsaleamount)


     // assign value in variable
        val  realLtrv =100
        val  real180mlv=13.3333333333333
        val  activeLtrv=102.5
        val  coconutwaterPetv=36
        val  coconutwaterTetrav=26
        val  real125mlv=7.64
        val  koolerz250mlPetv=15.72
        val  koolerz600mlPetv=26.91
        val  koolerz1200mlPetv=52.5
        val  koolerz2LtrPetv=75.6
        val  koolerz150mlPetv=7.24
        val  realPet200mlv=13
        val  realPet500mlv=25.5
        val  milkshakev=22
        val  ggrs5v=2.7
        val  gingergarlic100gmv=16.96
        val  gingergarlic200gmv=29
        val tomotopureev=20
        val coconutmilkv=65
        val chutneyv=50
        val hajmolazeerav=7.6
        val fizzv=7.50
        val  cowGheev=600



        btnTodayValue.setOnClickListener {
            val total =
                realLtr.text.toString().toInt() * realLtrv +
                        real180ml.text.toString().toInt() * real180mlv +
                        activeLtr.text.toString().toInt() * activeLtrv +
                        coconutwaterPet.text.toString().toInt() * coconutwaterPetv +
                        coconutwaterTetra.text.toString().toInt() * coconutwaterTetrav +
                        real125ml.text.toString().toInt() * real125mlv +
                        koolerz250mlPet.text.toString().toInt() * koolerz250mlPetv +
                        koolerz600mlPet.text.toString().toInt() * koolerz600mlPetv +
                        koolerz1200mlPet.text.toString().toInt() * koolerz1200mlPetv +
                        koolerz2LtrPet.text.toString().toInt() * koolerz2LtrPetv +
                        koolerz150mlPet.text.toString().toInt() * koolerz150mlPetv +
                        realPet200ml.text.toString().toInt() * realPet200mlv +
                        realPet500ml.text.toString().toInt() * realPet500mlv +
                        milkshake.text.toString().toInt() * milkshakev +
                        ggrs5.text.toString().toInt() * ggrs5v +
                        gingergarlic100gm.text.toString().toInt() * gingergarlic100gmv +
                        gingergarlic200gm.text.toString().toInt() * gingergarlic200gmv +
                        tomotopuree.text.toString().toInt() * tomotopureev +
                        coconutmilk.text.toString().toInt() * coconutmilkv +
                        chutney.text.toString().toInt() * chutneyv +
                        hajmolajeera.text.toString().toInt() * hajmolazeerav +
                        fizz.text.toString().toInt() * fizzv +


                        cowGhee.text.toString().toInt() * cowGheev


            totalamount.setText(total.toString())
        }

        btnSavetoDrive.isEnabled=true
        btnSavetoDrive.setOnClickListener {
            btnSavetoDrive.isEnabled=false
            if (ssmName.text.toString().isEmpty()
            or townName.text.toString().isEmpty()
            or beatName.text.toString().isEmpty()
            or totalOrder.text.toString().isEmpty()
            or totalLines.text.toString().isEmpty()
            or realLtr.text.toString().isEmpty()
            or real180ml.text.toString().isEmpty()
            or activeLtr.text.toString().isEmpty()
            or coconutwaterPet.text.toString().isEmpty()
            or coconutwaterTetra.text.toString().isEmpty()
            or real125ml.text.toString().isEmpty()
            or koolerz250mlPet.text.toString().isEmpty()
            or koolerz600mlPet.text.toString().isEmpty()
            or koolerz1200mlPet.text.toString().isEmpty()
            or koolerz2LtrPet.text.toString().isEmpty()
            or koolerz150mlPet.text.toString().isEmpty()
            or realPet200ml.text.toString().isEmpty()
            or realPet500ml.text.toString().isEmpty()
            or milkshake.text.toString().isEmpty()
            or ggrs5.text.toString().isEmpty()
            or gingergarlic100gm.text.toString().isEmpty()
            or gingergarlic200gm.text.toString().isEmpty()
                or tomotopuree.text.toString().isEmpty()
                or coconutmilk.text.toString().isEmpty()
                or chutney.text.toString().isEmpty()
                or hajmolajeera.text.toString().isEmpty()
                or fizz.text.toString().isEmpty()

            or cowGhee.text.toString().isEmpty()
            or remark.text.toString().isEmpty())
            {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()}
            else{
                val url="https://script.google.com/macros/s/AKfycbzdBc45_y1wBkDitu6Es9rOqwKl5Y_9EiBROGoy0IGURB7rtx0cLq3UPmhMwu7Rjc4W/exec"
                val stringRequest=object : StringRequest(Request.Method.POST,url
                    ,Response.Listener {
                        Toast.makeText(this@SSM_Daily_Sales_Report_Create,it.toString(),Toast.LENGTH_SHORT).show()
                    },
                    Response.ErrorListener {
                        Toast.makeText(this@SSM_Daily_Sales_Report_Create,it.toString(),Toast.LENGTH_SHORT).show()
                    }){

                    override fun getParams(): MutableMap<String, String> {
                        val params=HashMap<String,String>()
                        params["ssmName"]=ssmName.text.toString()
                        params["townName"]=townName.text.toString()
                        params["beatName"]=beatName.text.toString()
                        params["totalOrder"]=totalOrder.text.toString()
                        params["totalLines"]=totalLines.text.toString()
                        params["realLtr"]=realLtr.text.toString()
                        params["real180ml"]=real180ml.text.toString()
                        params["activeLtr"]=activeLtr.text.toString()
                        params["coconutwaterPet"]=coconutwaterPet.text.toString()
                        params["coconutwaterTetra"]=coconutwaterTetra.text.toString()
                        params["real125ml"]=real125ml.text.toString()
                        params["koolerz250mlPet"]=koolerz250mlPet.text.toString()
                        params["koolerz600mlPet"]=koolerz600mlPet.text.toString()
                        params["koolerz1200mlPet"]=koolerz1200mlPet.text.toString()
                        params["koolerz2LtrPet"]=koolerz2LtrPet.text.toString()
                        params["koolerz150mlPet"]=koolerz150mlPet.text.toString()
                        params["realPet200ml"]=realPet200ml.text.toString()
                        params["realPet500ml"]=realPet500ml.text.toString()
                        params["milkshake"]=milkshake.text.toString()
                        params["ggrs5"]=ggrs5.text.toString()
                        params["gingergarlic100gm"]=gingergarlic100gm.text.toString()
                        params["gingergarlic200gm"]=gingergarlic200gm.text.toString()
                        params["tomotopuree"]=tomotopuree.text.toString()
                        params["coconutmilk"]=coconutmilk.text.toString()
                        params["chutney"]=chutney.text.toString()
                        params["hajmolajeera"]=hajmolajeera.text.toString()
                        params["fizz"]=fizz.text.toString()
                        params["cowGhee"]=cowGhee.text.toString()
                        params["remark"]=remark.text.toString()

                        // add this for total amount
                        // change to google scipt file only for total amount
                        params["totalamount"]=totalamount.text.toString()


                        return params



                    }
                }

                val requestQueue= Volley.newRequestQueue(this)
                requestQueue.add(stringRequest)


              //





                val alertDialogBuilder=AlertDialog.Builder(this@SSM_Daily_Sales_Report_Create)
                alertDialogBuilder.setTitle("You have submitted Data")

                alertDialogBuilder.setCancelable(false)
                alertDialogBuilder.setPositiveButton("Ok") { _, _ ->
                    finish()

                }
                            alertDialogBuilder.setNeutralButton("Cancel"){_,_ ->
                    Toast.makeText(this, "Clicked Cancel", Toast.LENGTH_SHORT).show()
                }
                val alertDialogBox=alertDialogBuilder.create()
                alertDialogBox.show()


            }





        }


    }

}