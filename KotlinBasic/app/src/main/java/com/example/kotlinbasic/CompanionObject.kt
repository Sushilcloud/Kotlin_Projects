package com.example.kotlinbasic

fun main()
{
    val cc=CompanionClass()
    println("First no is"+cc.firstNo)
    println("Sum is"+cc.add(5,6))
    println("Second no is "+CompanionClass.secondNo)
    println("product"+CompanionClass.product(2,3))
}

class CompanionClass {

    var firstNo=10

    fun add(a: Int,b: Int) : Int
    {
        return a+b
    }

    // define statically under companion object
    companion object{
        var secondNo=20

        fun product(a:Int, b: Int) : Int{
            return a*b
        }
    }
}