package com.example.kotlinbasic


fun main(){

val audi=Audi()
    audi.interior(1234)


}


open class Car{
    // Basic Attribute define here of car
fun pressBrakes(): String{
    println("Car has been stopped")
        return  "Break Pressed"
}
    fun pressAcceln(speed :Int): String{
        println("Car Acclerated "+speed+"Km/hr speed")
return "Car Accelerated"

    }

    fun ChangeGear(geerno: Int) : String
    {
        println("Geer shifted to"+geerno)
        return "gear shifted"
    }

}

class Audi : Car(){
 var chassisNo=1000

    // all these function we havre created in car class and we r using this funtion by super key word
    init {
        println("Audi Created")

        println("Step 2"+super.ChangeGear(1))
        println("Step 3"+super.pressAcceln(3))
        println("Step 2"+super.ChangeGear(2))
        println("Step 1"+super.pressBrakes())


    }

    fun interior(chassisNo: Int){

        //

    println("chassis no s,"+this.chassisNo)

    }


}