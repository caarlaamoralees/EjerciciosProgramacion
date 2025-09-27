package com.example.myapplication

fun main(){
    println("Introduce un numero positivo, negativo o cero: ")
    var num = readLine()?.toInt() ?: 0 // se convierte a Int

    // verificar si el numero es par o impar
    if (num > 0){
        println("el numero es positivo")
    } else if (num == 0){
        println("el numero es 0")
    } else {
        println("el numero es negativo")
    }


}