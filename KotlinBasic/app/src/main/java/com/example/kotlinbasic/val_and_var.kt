package com.example.kotlinbasic

class val_and_var{
    companion object{
        @JvmStatic
        fun main(args :Array<String>){
            var a  = 11

            // var can be override
            var b="Hello"
            b="world"
            // error showing because val cant be override
            var c="Hi"
            c="man"

        }
    }
}