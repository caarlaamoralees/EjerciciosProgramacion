package com.example.myapplication

fun convertirCelsiusAFahrenheit(celsius: Double): Double {
    return (celsius * 9 / 5) + 32 //formula de conversion
}

fun main() {
    val temperatura = 36.0
    println("El cambio de temperatura es a: ${convertirCelsiusAFahrenheit(temperatura)} grados fahrenheit")
}