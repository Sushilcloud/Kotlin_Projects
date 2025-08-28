package com.example.kotlinbasic

class forandforeach{
    companion object{
        @JvmStatic
        fun main(args : Array<String>){
            println("hello World")
            var num=0
            var num1=0
            var num2=0
            var num3=0
            println("Normal Loop")
            for (i in 0..10)
                println("Number is ${num++}")

            println("Loop with until")
            for (i in 0 until 10)
                println("Until is ${num1++}")

            println("Loop with Down")
            for(i in 10 downTo 0) {
                println("Down to ${num2++}")
            }
            for (i in 10 downTo 0 step 2){
                println("Step to ${num3++}")
            }

            println("Array working")
            val arrno=ArrayList<Int>()
            arrno.add(1)
            arrno.add(2)
            arrno.add(3)
            arrno.add(4)
            arrno.add(5)
            arrno.add(6)
            arrno.add(7)
            arrno.add(8)
            for(i in arrno){
                println("Number is $i")
            }

        }
    }
}