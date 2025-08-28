package com.example.daburssmapplication

import android.Manifest
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.location.LocationManager
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import java.util.Locale

class RetailerMasterCreateF : AppCompatActivity() {

    lateinit var stockiestName: EditText
    lateinit var townName: EditText
    lateinit var ssmName: EditText
    lateinit var ssmBeatName: EditText
    lateinit var retailerName: EditText
    lateinit var retailerPersonName: EditText
    lateinit var retailerContactNo: EditText
    lateinit var retailerAddress: EditText
    lateinit var retailerMonthlyBusiness: EditText


    lateinit var btnSubmit: Button

    lateinit var currentAddressBtn: Button


    lateinit var fusedLocationProviderClient: FusedLocationProviderClient

   // lateinit var currentLocationTxt: TextView
    lateinit var currentLatitude:TextView
    lateinit var currentAddressTxtF:TextView
    lateinit var currentLongitude:TextView
    var PERMISSION_ID=5

    lateinit var currentLocationBtn: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_retailer_master_create_f)

        stockiestName = findViewById(R.id.editStockiestName)
        townName = findViewById(R.id.editTownName)
        ssmName = findViewById(R.id.editSsmName)
        ssmBeatName = findViewById(R.id.editSsmBeatName)

        retailerName = findViewById(R.id.editRetailerName)
        retailerPersonName = findViewById(R.id.editRetailerPersonName)
        retailerContactNo = findViewById(R.id.editRetailerContactNo)
        retailerAddress = findViewById(R.id.editRetailerAddress)
        retailerMonthlyBusiness = findViewById(R.id.editRetailerMonthlyBusiness)


        btnSubmit = findViewById(R.id.btnSubmitRecord)


        currentLocationBtn = findViewById(R.id.currentLocationBtn)
        currentAddressTxtF = findViewById(R.id.CurrentAddresstxtF)

        currentLatitude = findViewById(R.id.txtcurrentLatitude)
        currentLongitude = findViewById(R.id.txtcurrentLongitude)

        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this)





        currentLocationBtn.setOnClickListener {
            getLastLocation()

        }


        btnSubmit.setOnClickListener {
            if (stockiestName.text.toString().isEmpty()
                or townName.text.toString().isEmpty()
                or ssmName.text.toString().isEmpty()
                or ssmBeatName.text.toString().isEmpty()
                or retailerName.text.toString().isEmpty()
                or retailerPersonName.text.toString().isEmpty()
                or retailerContactNo.text.toString().isEmpty()
                or retailerAddress.text.toString().isEmpty()
                or retailerMonthlyBusiness.text.toString().isEmpty()

            ) {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()
            } else {
                val url =
                    "https://script.google.com/macros/s/AKfycbyww8B1grBXt4lP_W0LPmrTWNdva39o43uGTkaQ01CUn9Pc_rEYZOgPcbRKAtz6-rtG/exec"
                val stringRequest =
                    object : StringRequest(
                        Request.Method.POST, url, Response.Listener {
                        Toast.makeText(
                            this@RetailerMasterCreateF,
                            it.toString(),
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                        Response.ErrorListener {
                            Toast.makeText(
                                this@RetailerMasterCreateF,
                                it.toString(),
                                Toast.LENGTH_SHORT
                            ).show()
                        }) {
                        override fun getParams(): MutableMap<String, String> {
                            val params = HashMap<String, String>()
                            params["stockiestName"] = stockiestName.text.toString()
                            params["townName"] = townName.text.toString()
                            params["ssmName"] = ssmName.text.toString()
                            params["ssmBeatName"] = ssmBeatName.text.toString()
                            params["retailerName"] = retailerName.text.toString()
                            params["retailerPersonName"] = retailerPersonName.text.toString()
                            params["retailerContactNo"] = retailerContactNo.text.toString()
                            params["retailerAddress"] = retailerAddress.text.toString()
                            params["retailerMonthlyBusiness"] =retailerMonthlyBusiness.text.toString()
                            params["latitude"] = currentLatitude.text.toString()
                            params["longitude"] = currentLongitude.text.toString()
                            params["address"] = currentAddressTxtF.text.toString()
                            return params

                        }

                    }
                val requestQueue = Volley.newRequestQueue(this)
                requestQueue.add(stringRequest)

                val alertDialogBuilder= AlertDialog.Builder(this@RetailerMasterCreateF)
                alertDialogBuilder.setTitle("You have submitted Data")
                alertDialogBuilder.setCancelable(false)
                alertDialogBuilder.setPositiveButton("Ok"){_,_ ->
                    finish()
                }

                alertDialogBuilder.setNeutralButton("Cancel"){_,_ ->
                    Toast.makeText(this, "Clicked Cancel", Toast.LENGTH_SHORT).show()
                }
                val alertDialogBox=alertDialogBuilder.create()
                alertDialogBox.show()
            }
            }







        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun getLastLocation() {
        // first we will check if the permission is granted

        if(CheckPermission()){
            // if the permission is granted we will check if the location service is enabled

            if(isLocationEnabled()){
                //now lets get the location
                if (ActivityCompat.checkSelfPermission(
                        this,
                        Manifest.permission.ACCESS_FINE_LOCATION
                    ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                        this,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    ) != PackageManager.PERMISSION_GRANTED
                ) {
                    // TODO: Consider calling
                    //    ActivityCompat#requestPermissions
                    // here to request the missing permissions, and then overriding
                    //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                    //                                          int[] grantResults)
                    // to handle the case where the user grants the permission. See the documentation
                    // for ActivityCompat#requestPermissions for more details.
                    return
                }
                fusedLocationProviderClient.lastLocation.addOnCompleteListener { task ->
                    val location: Location? = task.result
                    if (location == null) {



                        // Handle the case where location is null, maybe request a new location update
                    } else {
                       // currentLocationTxt.text = "Your current coordinates are:\n" +location.latitude+"," +location.longitude
                        currentLatitude.text=""+location.latitude
                         currentLongitude.text=""+location.longitude

                        val address=getCompleteAddressString(location.latitude,location.longitude)
                        currentAddressTxtF.text=address

                    }
                }
            } else
                Toast.makeText(this, "Please turn on location", Toast.LENGTH_SHORT).show()

        }
        else{
            requestPermission()
        }
    }
    // first we need to create function that will check the uses permission
    private fun CheckPermission(): Boolean {
        if (ActivityCompat.checkSelfPermission(
                this,
                android.Manifest.permission.ACCESS_FINE_LOCATION
            ) ==
            PackageManager.PERMISSION_GRANTED ||
            ActivityCompat.checkSelfPermission(
                this,
                android.Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {

            return true
        }
        return false

    }

    // now we need to create a funtion that will allow us to get user permission
    private fun requestPermission()
    {
        ActivityCompat.requestPermissions(this,
            arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION,android.Manifest.permission.ACCESS_COARSE_LOCATION),PERMISSION_ID)

    }


    // We need a function that check if the location service of the device is enabled
    private fun isLocationEnabled():Boolean
    {
        var locationManager : LocationManager =getSystemService(LOCATION_SERVICE) as LocationManager
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) || locationManager.isProviderEnabled(
            LocationManager.NETWORK_PROVIDER)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        if(requestCode==PERMISSION_ID)
            if(grantResults.isNotEmpty() && grantResults[0]== PackageManager.PERMISSION_GRANTED){
                Log.d("Debug:","You have the Permission")
            }

        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
    }



/*    private val locationCallback=object: LocationCallback(){
        override fun onLocationResult(p0: LocationResult) {
            var lastLocation: Location? =p0.lastLocation

         //   currentLocationTxt.text="Your current coordinates are: Lat:lastLocation.latitude; Long:lastLocation.longitude"

        }
    }
*/
private fun getCompleteAddressString(latitude: Double, longitude:Double): String {
        var strAdd = ""
        val geocoder = Geocoder(this, Locale.getDefault())
        try {
            val addresses = geocoder.getFromLocation(latitude, longitude,1)
            if (addresses != null) {
                val returnedAddress = addresses[0]
                val strReturnedAddress = StringBuilder("")

                for (i in 0..returnedAddress.maxAddressLineIndex) {
                    strReturnedAddress.append(returnedAddress.getAddressLine(i)).append("\n")
                }
                strAdd = strReturnedAddress.toString()
                Log.w("My Current loction address", strReturnedAddress.toString())
            } else {
                Log.w("My Current loction address", "No Address returned!")
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Log.w("My Current loction address", "Canont get Address!")
        }
        return strAdd
    }


}