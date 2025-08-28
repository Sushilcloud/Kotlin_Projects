package com.example.kotlinlearning

fun main(){

    val kb=KotlinBasics()
    // KotlinBasics is a constructor
    println("The integer is "+KotlinBasics().someInt)
    println("Sum is"+kb.add(2,3))

}

class KotlinBasics {
    var someInt=10

    fun add(a: Int,b:Int) : Int{
        return a+b
    }
}