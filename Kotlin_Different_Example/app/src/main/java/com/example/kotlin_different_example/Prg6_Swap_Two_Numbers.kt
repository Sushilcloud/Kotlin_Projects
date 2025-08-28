package com.example.kotlin_different_example

fun main(){
    var first=10
    var second=20

    println("Before Swap")
    println("First number $first")
    println("second number $second")

    // value of first number assign in temp

    val temp=first
    first=second

    second=temp

    // after swaping

    println("Agter swaping of number")
    println("First number $first")
    println("second number $second")


}