package com.example.myapplication

fun main() {

    println("Introduce un numero del 1 al 10: ")
    val num = readLine()?.toInt() ?:0// si es null vale 0 y convierte a Int

    for (i in 0..10 ) {
        val oper = num * i
        println("$num * $i = $oper")
    }

}