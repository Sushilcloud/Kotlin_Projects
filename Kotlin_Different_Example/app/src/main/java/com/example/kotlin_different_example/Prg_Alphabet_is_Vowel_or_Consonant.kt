package com.example.kotlin_different_example

import java.util.Scanner

fun main(){

  //  println("Enter alphabet")
   // val alphabet=Scanner(System.`in`)
    //val alpha=alphabet.nextInt()

    val alpha='b'
    val vowelconsonant = if(alpha=='a' || alpha=='e'|| alpha=='i'|| alpha=='o'|| alpha=='u') "vowels"
    else "consonenet"
    println("$vowelconsonant")

}