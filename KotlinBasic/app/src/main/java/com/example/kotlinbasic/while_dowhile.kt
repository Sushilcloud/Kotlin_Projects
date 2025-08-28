package com.example.kotlinbasic

class while_dowhile{
    companion object{
        @JvmStatic
        fun main(args :Array<String>){
            println("While Loop")
            var num=10
            while(num<20){
                println("Number is $num")
                num++
            }

            println("Do while loop")
            var num1=10
            do{
                println("Num is $num1")

            }while (num1>10)
        }
    }
}