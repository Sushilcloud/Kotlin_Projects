package com.example.kotlinbasic

fun main(){

    val classb=ClassB()
    println("Name is"+classb.name)
    println("add is"+classb.add(2,3))
}
//parent class
open class  ClassA{
    open var name="sushil"

    open fun add(a: Int,b: Int) :Int{
    return a+b
    }
}

class ClassB : ClassA(){
    override var name: String="Harry"
    override fun add(a: Int, b: Int): Int {
        val sum=super.add(a, b)
        val sqr=sum*sum
        return sqr
    }


}


// run time polymorphism ( multiple form of single )
// method override
