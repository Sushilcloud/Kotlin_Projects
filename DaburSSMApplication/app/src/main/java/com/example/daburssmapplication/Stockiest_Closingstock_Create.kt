package com.example.daburssmapplication

import android.os.Bundle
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

class Stockiest_Closingstock_Create : AppCompatActivity() {

    lateinit var stockiestName: EditText
    lateinit var townName: EditText
    lateinit var activityName: EditText
    lateinit var orangeLtrCases: EditText
    lateinit var mangoLtrCases: EditText
    lateinit var mixLtrCases: EditText
    lateinit var pinappleLtrCases: EditText
    lateinit var guavaLtrCases: EditText
    lateinit var litchiLtrCases: EditText
    lateinit var appleLtrCases: EditText
    lateinit var pomeLtrCases:EditText
    lateinit var grapeLtrCases: EditText
    lateinit var cranberryLtrCases: EditText
    lateinit var mosambiLtrCases: EditText
    lateinit var orange180mlCases: EditText
    lateinit var mango180mlCases: EditText
    lateinit var mix180mlCases: EditText
    lateinit var pinapple180mlCases: EditText
    lateinit var guava180mlCases: EditText
    lateinit var litchi180mlCases: EditText
    lateinit var apple180mlCases: EditText
    lateinit var pome180mlCases:EditText
    lateinit var grape180mlCases: EditText
    lateinit var cranberry180mlCases: EditText
    lateinit var mosambi180mlCases: EditText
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
    lateinit var aloePetLtr:EditText
    lateinit var milkshake: EditText
    lateinit var ggrs5: EditText
    lateinit var gingergarlic100gm: EditText
    lateinit var gingergarlic200gm: EditText
    lateinit var tomotopuree: EditText
    lateinit var lemoneez: EditText
    lateinit var coconutmilk: EditText
    lateinit var imli: EditText
    lateinit var chutney: EditText
    lateinit var hajmolajeera: EditText
    lateinit var fizz:EditText
    lateinit var cowGhee: EditText
    lateinit var totalamount: TextView
    lateinit var totalrealltr:TextView
    lateinit var totalreal180ml:TextView
    lateinit var totalrestofbrand:TextView
    lateinit var btnSavetoDrive: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_stockiest_closingstock_create)

        stockiestName = findViewById(R.id.editStockiestName)
        townName = findViewById(R.id.editTownName)
        activityName = findViewById(R.id.editActivityName)
        orangeLtrCases = findViewById(R.id.editOrangeLtrCases)
        mangoLtrCases = findViewById(R.id.editMangoLtrCases)
        mixLtrCases = findViewById(R.id.editMixLtrCases)
        pinappleLtrCases = findViewById(R.id.editPinappleLtrCases)
        guavaLtrCases = findViewById(R.id.editGuavaLtrCases)
        litchiLtrCases = findViewById(R.id.editLitchiLtrCases)
        appleLtrCases = findViewById(R.id.editAppleLtrCases)
        pomeLtrCases = findViewById(R.id.editPomeLtrCases)
        grapeLtrCases = findViewById(R.id.editGrapeLtrCases)
        cranberryLtrCases = findViewById(R.id.editCranberryLtrCases)
        mosambiLtrCases = findViewById(R.id.editMosambiLtrCases)
        orange180mlCases = findViewById(R.id.editOrange180mlCases)
        mango180mlCases = findViewById(R.id.editMango180mlCases)
        mix180mlCases = findViewById(R.id.editMix180mlCases)
        pinapple180mlCases = findViewById(R.id.editPinapple180mlCases)
        guava180mlCases = findViewById(R.id.editGuava180mlCases)
        litchi180mlCases = findViewById(R.id.editLitchi180mlCases)
        apple180mlCases = findViewById(R.id.editApple180mlCases)
        pome180mlCases = findViewById(R.id.editPome180mlCases)
        grape180mlCases = findViewById(R.id.editGrape180mlCases)
        cranberry180mlCases = findViewById(R.id.editCranberry180mlCases)
        mosambi180mlCases = findViewById(R.id.editMosambi180mlCases)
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
        aloePetLtr = findViewById(R.id.aloePetLtr)
        milkshake = findViewById(R.id.milkshake)
        ggrs5 = findViewById(R.id.ggrs5)
        gingergarlic100gm = findViewById(R.id.gingergarlic100gm)
        gingergarlic200gm = findViewById(R.id.gingergarlic200gm)
        tomotopuree = findViewById(R.id.tomotopuree)
        lemoneez = findViewById(R.id.lemoneez)
        coconutmilk = findViewById(R.id.coconutmilk)
        imli = findViewById(R.id.imliSauce)
        chutney = findViewById(R.id.chutney)
        hajmolajeera = findViewById(R.id.hajmolajeera)
        fizz = findViewById(R.id.fizz)

        cowGhee = findViewById(R.id.cowGhee)
        totalamount = findViewById(R.id.totalsaleamount)
        totalrealltr = findViewById(R.id.totalltrvalue)
        totalreal180ml = findViewById(R.id.totalreal180ml)
        totalrestofbrand = findViewById(R.id.totalrestofbrand)
        btnSavetoDrive = findViewById(R.id.btnSavetoDrive)


        val orangeLtrCases_v = 100
        val mangoLtrCases_v = 100
        val mixLtrCases_v = 100
        val pinappleLtrCases_v = 100
        val guavaLtrCases_v = 100
        val litchiLtrCases_v = 100
        val appleLtrCases_v = 100
        val pomeLtrCases_v = 100
        val grapeLtrCases_v = 100
        val cranberryLtrCases_v = 100
        val mosambiLtrCases_v = 100
        val orange180mlCases_v = 13.33
        val mango180mlCases_v = 13.33
        val mix180mlCases_v = 13.33
        val pinapple180mlCases_v = 13.33
        val guava180mlCases_v = 13.33
        val litchi180mlCases_v = 13.33
        val apple180mlCases_v = 13.33
        val pome180mlCases_v = 13.33
        val grape180mlCases_v = 13.33
        val cranberry180mlCases_v = 13.33
        val mosambi180mlCases_v = 13.33
        val activeLtr_v = 101.50
        val coconutwaterPet_v = 36
        val coconutwaterTetra_v = 26
        val real125ml_v = 7.64
        val koolerz250mlPet_v = 15.72
        val koolerz600mlPet_v = 26.91
        val koolerz1200mlPet_v = 52.5
        val koolerz2LtrPet_v = 75.6
        val koolerz150mlPet_v = 7.24
        val realPet200ml_v = 13
        val realPet500ml_v = 25.5
        var aloePetLtr_v=93.50
        val milkshake_v = 22
        val ggrs5_v = 2.7
        val gingergarlic100gm_v = 16.96
        val gingergarlic200gm_v = 29
        val tomotopuree_v=20
        val lemoneez_v=64
        val coconutmilk_v=65
        val imliSauce_v=16.66
        val chutney_v=55
        val hajmolazeera_v=7.6
        val fizz_v=7.50
        val cowGhee_v = 600
        btnSavetoDrive.setOnClickListener {
            if (stockiestName.text.toString().isEmpty()
                or townName.text.toString().isEmpty()
                or activityName.text.toString().isEmpty()
                or orangeLtrCases.text.toString().isEmpty()
                or mangoLtrCases.text.toString().isEmpty()
                or mixLtrCases.text.toString().isEmpty()
                or pinappleLtrCases.text.toString().isEmpty()
                or guavaLtrCases.text.toString().isEmpty()
                or litchiLtrCases.text.toString().isEmpty()
                or appleLtrCases.text.toString().isEmpty()
                or pomeLtrCases.text.toString().isEmpty()
                or grapeLtrCases.text.toString().isEmpty()
                or cranberryLtrCases.text.toString().isEmpty()
                or mosambiLtrCases.text.toString().isEmpty()
                or orange180mlCases.text.toString().isEmpty()
                or mango180mlCases.text.toString().isEmpty()
                or mix180mlCases.text.toString().isEmpty()
                or pinapple180mlCases.text.toString().isEmpty()
                or guava180mlCases.text.toString().isEmpty()
                or litchi180mlCases.text.toString().isEmpty()
                or apple180mlCases.text.toString().isEmpty()
                or pome180mlCases.text.toString().isEmpty()
                or grape180mlCases.text.toString().isEmpty()
                or cranberry180mlCases.text.toString().isEmpty()
                or mosambi180mlCases.text.toString().isEmpty()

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
                or aloePetLtr.text.toString().isEmpty()
                or milkshake.text.toString().isEmpty()
                or ggrs5.text.toString().isEmpty()
                or gingergarlic100gm.text.toString().isEmpty()
                or gingergarlic200gm.text.toString().isEmpty()
                or tomotopuree.text.toString().isEmpty()
                or lemoneez.text.toString().isEmpty()
                or coconutmilk.text.toString().isEmpty()
                or imli.text.toString().isEmpty()
                or chutney.text.toString().isEmpty()
                or hajmolajeera.text.toString().isEmpty()
                or fizz.text.toString().isEmpty()
                or cowGhee.text.toString().isEmpty()
            ) {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()
            } else {
                val url =
                    "https://script.google.com/macros/s/AKfycbzVaHblkRM9w0uLy5_dhxPnFirfG3ls2XzFJs2uIqbSge3-27r2l3NaXB8UUWhKFKJ-WA/exec"
                val stringRequest =
                    object : StringRequest(Request.Method.POST, url, Response.Listener {
                        Toast.makeText(
                            this@Stockiest_Closingstock_Create,
                            it.toString(),
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                        Response.ErrorListener {
                            Toast.makeText(
                                this@Stockiest_Closingstock_Create,
                                it.toString(),
                                Toast.LENGTH_SHORT
                            ).show()
                        }) {

                        override fun getParams(): MutableMap<String, String> {
                            val params = HashMap<String, String>()
                            params["stockiestName"] = stockiestName.text.toString()
                            params["townName"] = townName.text.toString()
                            params["activityName"] = activityName.text.toString()
                            params["orangeLtrCases"] = orangeLtrCases.text.toString()
                            params["mangoLtrCases"] = mangoLtrCases.text.toString()
                            params["mixLtrCases"] = mixLtrCases.text.toString()
                            params["pinappleLtrCases"] = pinappleLtrCases.text.toString()
                            params["guavaLtrCases"] = guavaLtrCases.text.toString()
                            params["litchiLtrCases"] = litchiLtrCases.text.toString()
                            params["appleLtrCases"] = appleLtrCases.text.toString()
                            params["pomeLtrCases"] = pomeLtrCases.text.toString()
                            params["grapeLtrCases"] = grapeLtrCases.text.toString()
                            params["cranberryLtrCases"] = cranberryLtrCases.text.toString()
                            params["mosambiLtrCases"] = mosambiLtrCases.text.toString()
                            params["orange180mlCases"] = orange180mlCases.text.toString()
                            params["mango180mlCases"] = mango180mlCases.text.toString()
                            params["mix180mlCases"] = mix180mlCases.text.toString()
                            params["pinapple180mlCases"] = pinapple180mlCases.text.toString()
                            params["guava180mlCases"] = guava180mlCases.text.toString()
                            params["litchi180mlCases"] = litchi180mlCases.text.toString()
                            params["apple180mlCases"] = apple180mlCases.text.toString()
                            params["pome180mlCases"] = pome180mlCases.text.toString()
                            params["grape180mlCases"] = grape180mlCases.text.toString()
                            params["cranberry180mlCases"] = cranberry180mlCases.text.toString()
                            params["mosambi180mlCases"] = mosambi180mlCases.text.toString()
                            params["activeLtr"] = activeLtr.text.toString()
                            params["coconutwaterPet"] = coconutwaterPet.text.toString()
                            params["coconutwaterTetra"] = coconutwaterTetra.text.toString()
                            params["real125ml"] = real125ml.text.toString()
                            params["koolerz250mlPet"] = koolerz250mlPet.text.toString()
                            params["koolerz600mlPet"] = koolerz600mlPet.text.toString()
                            params["koolerz1200mlPet"] = koolerz1200mlPet.text.toString()
                            params["koolerz2LtrPet"] = koolerz2LtrPet.text.toString()
                            params["koolerz150mlPet"] = koolerz150mlPet.text.toString()
                            params["realPet200ml"] = realPet200ml.text.toString()
                            params["realPet500ml"] = realPet500ml.text.toString()
                            params["aloePetLtr"] = aloePetLtr.text.toString()
                            params["milkshake"] = milkshake.text.toString()
                            params["ggrs5"] = ggrs5.text.toString()
                            params["gingergarlic100gm"] = gingergarlic100gm.text.toString()
                            params["gingergarlic200gm"] = gingergarlic200gm.text.toString()
                            params["tomotopuree"] = tomotopuree.text.toString()
                            params["lemoneez"] = lemoneez.text.toString()
                            params["coconutmilk"] = coconutmilk.text.toString()
                            params["imli"] = imli.text.toString()
                            params["chutney"] = chutney.text.toString()
                            params["hajmolajeera"] = hajmolajeera.text.toString()
                            params["fizz"] = fizz.text.toString()
                            params["cowGhee"] = cowGhee.text.toString()
                            // add this for total amount
                            // change to google scipt file only for total amount
                            params["totalamount"]=totalamount.text.toString()
                            params["totalrealltr"]=totalrealltr.text.toString()
                            params["totalreal180ml"]=totalreal180ml.text.toString()
                            params["totalrestofbrand"]=totalrestofbrand.text.toString()


                            return params
                        }
                    }
                val requestQueue = Volley.newRequestQueue(this)
                requestQueue.add(stringRequest)

                val alertDialogBuilder= AlertDialog.Builder(this@Stockiest_Closingstock_Create)
                alertDialogBuilder.setTitle("You have submitted Data")
                alertDialogBuilder.setCancelable(false)
                alertDialogBuilder.setPositiveButton("Ok"){_,_ ->
                    finish()
                }
                alertDialogBuilder.setNegativeButton("No"){_,_ ->
                    Toast.makeText(this, "No", Toast.LENGTH_SHORT).show()
                }
                alertDialogBuilder.setNeutralButton("Cancel"){_,_ ->
                    Toast.makeText(this, "Clicked Cancel", Toast.LENGTH_SHORT).show()
                }
                val alertDialogBox=alertDialogBuilder.create()
                alertDialogBox.show()


              val  total=orangeLtrCases.text.toString().toInt()*orangeLtrCases_v+
                        mangoLtrCases.text.toString().toInt()*mangoLtrCases_v+
                        mixLtrCases.text.toString().toInt()*mixLtrCases_v+
                        pinappleLtrCases.text.toString().toInt()*pinappleLtrCases_v+
                        guavaLtrCases.text.toString().toInt()*guavaLtrCases_v+
                        litchiLtrCases.text.toString().toInt()*litchiLtrCases_v+
                        appleLtrCases.text.toString().toInt()*appleLtrCases_v+
                        pomeLtrCases.text.toString().toInt()*pomeLtrCases_v+
                        grapeLtrCases.text.toString().toInt()*grapeLtrCases_v+
                        cranberryLtrCases.text.toString().toInt()*cranberryLtrCases_v+
                        mosambiLtrCases.text.toString().toInt()*mosambiLtrCases_v+
                        orange180mlCases.text.toString().toInt()*orange180mlCases_v+
                        mango180mlCases.text.toString().toInt()*mango180mlCases_v+
                        mix180mlCases.text.toString().toInt()*mix180mlCases_v+
                        pinapple180mlCases.text.toString().toInt()*pinapple180mlCases_v+
                        guava180mlCases.text.toString().toInt()*guava180mlCases_v+
                        litchi180mlCases.text.toString().toInt()*litchi180mlCases_v+
                        apple180mlCases.text.toString().toInt()*apple180mlCases_v+
                        pome180mlCases.text.toString().toInt()*pome180mlCases_v+
                        grape180mlCases.text.toString().toInt()*grape180mlCases_v+
                        cranberry180mlCases.text.toString().toInt()*cranberry180mlCases_v+
                        mosambi180mlCases.text.toString().toInt()*mosambi180mlCases_v+
                        activeLtr .text.toString().toInt()*activeLtr_v+
                         coconutwaterPet .text.toString().toInt()*coconutwaterPet_v+
                coconutwaterTetra .text.toString().toInt()*coconutwaterTetra_v+
                real125ml .text.toString().toInt()*real125ml_v+
                koolerz250mlPet .text.toString().toInt()*koolerz250mlPet_v+
                koolerz600mlPet .text.toString().toInt()*koolerz600mlPet_v+
                koolerz1200mlPet .text.toString().toInt()*koolerz1200mlPet_v+
                koolerz2LtrPet .text.toString().toInt()*koolerz2LtrPet_v+
                koolerz150mlPet .text.toString().toInt()*koolerz150mlPet_v+
                realPet200ml .text.toString().toInt()*realPet200ml_v+
                realPet500ml .text.toString().toInt()*realPet500ml_v+
                      aloePetLtr.text.toString().toInt()*aloePetLtr_v+
                milkshake .text.toString().toInt()*milkshake_v+
                ggrs5 .text.toString().toInt()*ggrs5_v+
                gingergarlic100gm .text.toString().toInt()*gingergarlic100gm_v+
                gingergarlic200gm .text.toString().toInt()*gingergarlic200gm_v+
                      tomotopuree.text.toString().toInt()*tomotopuree_v+
                      coconutmilk .text.toString().toInt()*coconutmilk_v+
                      imli .text.toString().toInt()*imliSauce_v+
                      chutney .text.toString().toInt()*chutney_v+
                      hajmolajeera.text.toString().toInt()*hajmolazeera_v+
                      fizz .text.toString().toInt()*fizz_v+

                cowGhee .text.toString().toInt()*cowGhee_v

                totalamount.setText(total.toString())

                val  totalltr=orangeLtrCases.text.toString().toInt()*orangeLtrCases_v+
                        mangoLtrCases.text.toString().toInt()*mangoLtrCases_v+
                        mixLtrCases.text.toString().toInt()*mixLtrCases_v+
                        pinappleLtrCases.text.toString().toInt()*pinappleLtrCases_v+
                        guavaLtrCases.text.toString().toInt()*guavaLtrCases_v+
                        litchiLtrCases.text.toString().toInt()*litchiLtrCases_v+
                        appleLtrCases.text.toString().toInt()*appleLtrCases_v+
                        pomeLtrCases.text.toString().toInt()*pomeLtrCases_v+
                        grapeLtrCases.text.toString().toInt()*grapeLtrCases_v+
                        cranberryLtrCases.text.toString().toInt()*cranberryLtrCases_v+
                        mosambiLtrCases.text.toString().toInt()*mosambiLtrCases_v

                totalrealltr.setText(totalltr.toString())


               val total180ml= orange180mlCases.text.toString().toInt()*orange180mlCases_v+
                        mango180mlCases.text.toString().toInt()*mango180mlCases_v+
                        mix180mlCases.text.toString().toInt()*mix180mlCases_v+
                        pinapple180mlCases.text.toString().toInt()*pinapple180mlCases_v+
                        guava180mlCases.text.toString().toInt()*guava180mlCases_v+
                        litchi180mlCases.text.toString().toInt()*litchi180mlCases_v+
                        apple180mlCases.text.toString().toInt()*apple180mlCases_v+
                       pome180mlCases.text.toString().toInt()*pome180mlCases_v+
                        grape180mlCases.text.toString().toInt()*grape180mlCases_v+
                        cranberry180mlCases.text.toString().toInt()*cranberry180mlCases_v+
                        mosambi180mlCases.text.toString().toInt()*mosambi180mlCases_v

                totalreal180ml.setText(total180ml.toString())


                val totalrob=activeLtr .text.toString().toInt()*activeLtr_v+
                        coconutwaterPet .text.toString().toInt()*coconutwaterPet_v+
                        coconutwaterTetra .text.toString().toInt()*coconutwaterTetra_v+
                        real125ml .text.toString().toInt()*real125ml_v+
                        koolerz250mlPet .text.toString().toInt()*koolerz250mlPet_v+
                        koolerz600mlPet .text.toString().toInt()*koolerz600mlPet_v+
                        koolerz1200mlPet .text.toString().toInt()*koolerz1200mlPet_v+
                        koolerz2LtrPet .text.toString().toInt()*koolerz2LtrPet_v+
                        koolerz150mlPet .text.toString().toInt()*koolerz150mlPet_v+
                        realPet200ml .text.toString().toInt()*realPet200ml_v+
                        realPet500ml .text.toString().toInt()*realPet500ml_v+
                        aloePetLtr.text.toString().toInt()*aloePetLtr_v+
                        milkshake .text.toString().toInt()*milkshake_v+
                        ggrs5 .text.toString().toInt()*ggrs5_v+
                        gingergarlic100gm .text.toString().toInt()*gingergarlic100gm_v+
                        gingergarlic200gm .text.toString().toInt()*gingergarlic200gm_v+
                        tomotopuree.text.toString().toInt()*tomotopuree_v+
                        lemoneez .text.toString().toInt()*lemoneez_v+
                        coconutmilk .text.toString().toInt()*coconutmilk_v+
                        imli .text.toString().toInt()*imliSauce_v+
                        chutney .text.toString().toInt()*chutney_v+
                        hajmolajeera.text.toString().toInt()*hajmolazeera_v+
                        fizz .text.toString().toInt()*fizz_v+
                        cowGhee .text.toString().toInt()*cowGhee_v

                totalrestofbrand.setText(totalrob.toString())



            }


        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main))
        { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }
}
