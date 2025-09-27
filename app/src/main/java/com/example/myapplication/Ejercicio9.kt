package com.example.myapplication

fun main(){
    println("Introduce un año :")
    var bisiesto = readLine()?.toInt() ?: 0 // se convierte a Int

    // calcular si un año es bisiesto
    if ((bisiesto % 4 == 0) && (bisiesto % 100 != 0) || (bisiesto % 400 == 0)){
        println("el año $bisiesto es bisiesto")
    } else {
        println("el año $bisiesto no es bisiesto")
    }
}