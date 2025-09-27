package com.example.myapplication

private val num1 = arrayListOf(1, 3, 5, 7)
private val num2 = arrayListOf(2, 4, 6, 8)
private var num3 = ArrayList<Int>()

fun main() {
    var counter = 0

    // se van tomando elementos de num1 y num2 de forma alternada
    while (counter < 4) {
        num3.add(num1[counter])
        num3.add(num2[counter])
        counter++
    }

    println(num3) // resultado [1, 2, 3, 4, 5, 6, 7, 8]
}