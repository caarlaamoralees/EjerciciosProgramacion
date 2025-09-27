package com.example.myapplication

fun main() {
    println("Introduce un numero :")
    // entrada por teclado
    var num = readLine()?.toInt() ?: 0 // se convierte a Int

    //variable del factorial
    var factorial = 1


    while (num > 0) {
        factorial *= num
        num--

    }
    println("el factorial es $factorial")

}