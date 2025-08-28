package com.example.kotlinlearning

import java.lang.reflect.Constructor

fun main(){
println("The Integer is"+ Constructor(2).someInt)
    println("Sum of two number is"+ Constructor(3).add(2,3))
}

class Constructor constructor(val a:Int) {

    // a constructor is a special member function that is invoked when an object of the class is created primarily to
    // initilize variable or properties

    // a class need to have constructor and if we do not declare a constructor then the compiler genertes a default constructor

    // kotlin has two type of constructor
    // Primary constructor
    // Secondary and Custom Constructor

    // Primary Constructor

var someInt=10

    init{
        println("We are getting "+a)
    }
    fun add(a:Int,b:Int): Int{
        return a+b
    }



}