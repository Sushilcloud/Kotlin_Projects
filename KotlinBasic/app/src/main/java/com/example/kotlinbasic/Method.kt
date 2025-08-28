package com.example.kotlinbasic

class methods {
    companion object {
        @JvmStatic

        fun main(args: Array<String>) {

            println("Sum of tow number ${add(2,3,4)}")
        }

        private fun add(a:Int ,b:Int): Any {

            return a+b

                   }

        //method overloading
        private fun add(a:Int ,b:Int,c:Int): Int {

            return a+b+c

        }
    }
}


