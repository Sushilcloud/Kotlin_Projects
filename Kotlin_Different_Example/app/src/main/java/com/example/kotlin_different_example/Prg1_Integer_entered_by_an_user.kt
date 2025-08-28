package com.example.kotlin_different_example

import java.util.Scanner

fun main(arg:Array<String>){
    // create a reader instance which takes input from standard input-keyboard

    val reader=Scanner(System.`in`)
    print("Enter a Number")

    //nextInt() read the next integer from the keyboard
    var interger:Int=reader.nextInt()

    //println() print the following line to the output screen1
    println("You Enterred $interger")
}