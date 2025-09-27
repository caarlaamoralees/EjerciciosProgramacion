package com.example.myapplication

fun factorial(n: Int): Int {
    //calcula el factorial de un numero
    return if (n <= 1) {
        1
    } else {
        n * factorial(n - 1)
    }
}

fun main() {
    val numero = 5 // numero de ejemplo para probar que funcione
    println("El factorial de $numero es: ${factorial(numero)}")
}