package com.example.daburssmapplication

import android.Manifest
import android.content.pm.PackageManager
import android.location.Address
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

class RetailerMaster_Create : AppCompatActivity() {

    lateinit var stockiestName: EditText
    lateinit var townName: EditText
    lateinit var ssmName: EditText
    lateinit var ssmBeatName:EditText
    lateinit var retailerName: EditText
    lateinit var retailerPersonName: EditText
    lateinit var retailerContactNo: EditText
    lateinit var retailerAddress: EditText
    lateinit var retailerMonthlyBusiness: EditText

    lateinit var currentAddressTxt: TextView
    lateinit var btnSubmit: Button

    lateinit var currentAddressBtn: Button


    lateinit var fusedLocationProviderClient: FusedLocationProviderClient
    lateinit var locationRequest: LocationRequest
    lateinit var currentLocationTxt: TextView
    var PERMISSION_ID=5
    lateinit var currentLocationBtn: Button




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_retailer_master_create)

        stockiestName = findViewById(R.id.editStockiestName)
        townName = findViewById(R.id.editTownName)
        ssmName = findViewById(R.id.editSsmName)
        ssmBeatName = findViewById(R.id.editSsmBeatName)

        retailerName = findViewById(R.id.editRetailerName)
        retailerPersonName = findViewById(R.id.editRetailerPersonName)
        retailerContactNo = findViewById(R.id.editRetailerContactNo)
        retailerAddress = findViewById(R.id.editRetailerAddress)
        retailerMonthlyBusiness = findViewById(R.id.editRetailerMonthlyBusiness)

        currentAddressTxt = findViewById(R.id.CurrentAddresstxt)
        btnSubmit = findViewById(R.id.btnSubmitRecord)
        currentAddressBtn = findViewById(R.id.currentAddressBtn)

        currentLocationTxt = findViewById(R.id.currentLocationtxt)
        currentLocationBtn = findViewById(R.id.currentLocationBtn)

        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this)

        currentLocationBtn.setOnClickListener {
            getLastLocation()
        }
        currentAddressBtn.setOnClickListener {
            getLastAddress()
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
                or currentAddressTxt.text.toString().isEmpty()
                or currentLocationTxt.text.toString().isEmpty()
            ) {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()
            } else {
                val url =
                    "https://script.google.com/macros/s/AKfycbx3fCpfCaMX6UQ3SZz2J7GjRYltKYCMTIWyLbZyebCMtMY9ewbfAQNiuzYwGYrwTyrc/exec"
                val stringRequest =
                    object : StringRequest(Request.Method.POST, url, Response.Listener {
                        Toast.makeText(
                            this@RetailerMaster_Create,
                            it.toString(),
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                        Response.ErrorListener {
                            Toast.makeText(
                                this@RetailerMaster_Create,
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
                            params["retailerMonthlyBusiness"] =
                                retailerMonthlyBusiness.text.toString()
                            params["currentAddress"] = currentAddressTxt.text.toString()
                            params["currentLocation"] = currentLocationTxt.text.toString()
                            return params

                        }

                    }
                val requestQueue = Volley.newRequestQueue(this)
                requestQueue.add(stringRequest)
            }

            val alertDialogBuilder= AlertDialog.Builder(this@RetailerMaster_Create)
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
                        currentLocationTxt.text = "Your current coordinates are:\n" +location.latitude+"," +location.longitude

                    }
                }
            } else
                Toast.makeText(this, "Please turn on location", Toast.LENGTH_SHORT).show()

        }
        else{
            RequestPermission()
        }
    }

    private fun getLastAddress() {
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
                        currentAddressTxt.text =
                            "Current Address is\n"+getSubArea(location.latitude,location.longitude)+
                                ","+getCityName(location.latitude,location.longitude)+
                                    ","+adminArea(location.latitude,location.longitude)+
                                   ","+getPostalCode(location.latitude,location.longitude)+
                                    ","+getCountryName(location.latitude,location.longitude)



                    }
                }
            } else
                Toast.makeText(this, "Please turn on location", Toast.LENGTH_SHORT).show()

        }
        else{
            RequestPermission()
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
    private fun RequestPermission()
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



    private val locationCallback=object: LocationCallback(){
        override fun onLocationResult(p0: LocationResult) {
            var lastLocation: Location? =p0.lastLocation

            currentLocationTxt.text="Your current coordinates are: Lat:lastLocation.latitude; Long:lastLocation.longitude"

        }
    }


    private fun getCityName(lat:Double,long:Double): String{

        var cityName=""
        val geoCoder= Geocoder(this, Locale.getDefault())
        val address : MutableList<Address>? =geoCoder.getFromLocation(lat,long,1)
        if (address != null) {
            cityName=address.get(0).locality
        }
        return cityName
    }

    private fun getCountryName(lat:Double,long:Double): String{
        var CountryName=""
        val geoCoder= Geocoder(this, Locale.getDefault())
        var address: MutableList<Address>? =geoCoder.getFromLocation(lat,long,1)
        if (address != null) {
            CountryName=address.get(0).countryName
        }
        return CountryName

    }
    private fun getPostalCode(lat: Double, long: Double):String{

        var stateName=""
        var geoCoder = Geocoder(this, Locale.getDefault())
        var address=geoCoder.getFromLocation(lat,long,1)
        if (address != null) {
            stateName=address.get(0).postalCode
        }
        return stateName

    }

    private fun getSubArea(lat: Double, long: Double):String{

        var stateName=""
        var geoCoder = Geocoder(this, Locale.getDefault())
        var address=geoCoder.getFromLocation(lat,long,1)
        if (address != null) {
            stateName=address.get(0).subLocality
        }
        return stateName

    }

    private fun adminArea(lat: Double, long: Double):String {

        var stateName = ""
        var geoCoder = Geocoder(this, Locale.getDefault())
        var address = geoCoder.getFromLocation(lat, long, 1)
        if (address != null) {
            stateName = address.get(0).adminArea
        }
        return stateName

    }


        }
