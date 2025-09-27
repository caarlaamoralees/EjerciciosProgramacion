package com.example.myapplication

import kotlin.math.pow

fun area(r: Double): Double {
    return 3.14 * r.pow(2)
}

fun main() {
    println("Introduce un numero: ")
    val num = readLine()?.toDoubleOrNull() ?: 0.0  // si no es valido utilizara por defecto el 0.0

    val areaCirculo = area(num)

    println("El area del circulo es: $areaCirculo")
}