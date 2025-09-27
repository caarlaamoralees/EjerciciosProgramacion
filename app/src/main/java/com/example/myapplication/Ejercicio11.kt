package com.example.myapplication

fun par(num: Int): Boolean {
    return num % 2 == 0
}

fun main() {
    println("Introduce un número:")
    val num = readLine()?.toIntOrNull() ?: 0  // si no es numero utiliza por defecto el 0

    val calculo = par(num)

    println(calculo)
}