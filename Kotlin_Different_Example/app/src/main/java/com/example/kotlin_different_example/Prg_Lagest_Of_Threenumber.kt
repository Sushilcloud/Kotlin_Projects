package com.example.kotlin_different_example

import java.util.Scanner

fun main(){


    println("Enter First number")
    val Num1=Scanner(System.`in`)
    val firstNum= Num1.nextInt()

    println("Enter Second number")
    val Num2=Scanner(System.`in`)
    val secondNum= Num2.nextInt()

    println("Enter Third number")
    val Num3=Scanner(System.`in`)
    val thirdNum= Num3.nextInt()

    if(firstNum>=secondNum && firstNum >=thirdNum)
        println("Largest number is $firstNum")
    else if(secondNum >=firstNum && secondNum >=thirdNum)
        println("Largetst nUmber is $secondNum")
    else
        print("Larget number is $thirdNum")


}