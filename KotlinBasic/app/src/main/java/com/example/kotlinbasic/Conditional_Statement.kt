package com.example.kotlinbasic

class conditional_statement{
    companion object{
        @JvmStatic
        fun main(args : Array<String>){
            var num=11
            if(num>1){
                println("No is greater")
            }
            else{
                println("No is smaller")
            }

            var num1=10
            var msg=if( num1>10)"No is greater" else "No is smaller"

            println(msg)

            var num2=20
            when{
                num2>10->{
                    println("number is greater than 10")
                }
                num2<10->{
                    println("number is greater than 10")
                }
                num2==20->{
                    println("number is Equal to 20")
                }


            }
        }

    }
}