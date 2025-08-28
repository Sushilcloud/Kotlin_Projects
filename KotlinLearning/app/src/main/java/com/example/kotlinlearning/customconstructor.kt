package com.example.kotlinlearning

// a class in kotlin can have at most one primary constructor , and one or more custom/secondary constructor
// the primary
fun main(){

    val kb=customconstructor(5,6,4,7)
    println("the integer is "+kb.someint)
    println("the sum of two numer is"+kb.add(4,5))

}


class customconstructor  {

    var someint=10

 constructor(a:Int,b:Int){
     val sum=a+b
     println("Sum of two$sum")

 }


    constructor(a:Int,b:Int,c:Int){

        val sum=a+b+c
        println("Sum of three"+sum)
    }

    constructor(a:Int,b:Int,c:Int,d:Int){

        val sum=a+b+c+d
        println("sum of four"+sum)
    }
    fun add(a: Int,b: Int) : Int{
        return a+b
    }

}