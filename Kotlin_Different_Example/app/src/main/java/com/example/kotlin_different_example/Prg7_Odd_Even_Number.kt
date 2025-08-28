package com.example.kotlin_different_example

import java.util.Scanner

fun main(){

    val reader=Scanner(System.`in`)
    print("Enter a number")
    val num=reader.nextInt()

    if(num%2==0){
        println("Number is even")
    }else
        println("Number is odd")
}