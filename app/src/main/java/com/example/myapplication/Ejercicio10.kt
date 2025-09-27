package com.example.myapplication

fun fibonacci(n: Int): Int {
    return if (n <= 1) {
        n
    } else {
        fibonacci(n - 1) + fibonacci(n - 2)
    }
}

fun main() {
    println("Introduce cuantos numeros de fibonacci quieres ver:")
    val num = readLine()?.toIntOrNull() ?: 0  // si no es un numero valido se pone 0 por defecto  0

    println("Serie de Fibonacci con $num terminos:")
    // until no incluye el numero introducido
    for (i in 0 until num) {
        println(fibonacci(i))
    }
}