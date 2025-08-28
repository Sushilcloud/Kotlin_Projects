package com.example.kotlinbasic

class triple_pair{
    companion object{
        @JvmStatic
        fun main(args: Array<String>){
            println("Hellow World")

            val(a,b)=Pair("A",1)
            println("$a,$b")

            val name=Pair("Raman",true)
            println("${name.first},${name.second}")

            println("Triple Example")
            val(x,y,z)=Triple("Hello","world",1)

            println("$x,$y,$z")

            val sushil=Triple("uttrakhand","Dehradun",248001)
            println(sushil.first)
            println(sushil.second)
            println(sushil.third)

        }
    }
}