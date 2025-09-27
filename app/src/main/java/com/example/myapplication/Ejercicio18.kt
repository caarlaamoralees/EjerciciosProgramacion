package com.example.myapplication

// calcular el maximo comun divisor
fun mcd(a: Int, b: Int): Int {
    return if (b == 0) a else mcd(b, a % b)
}

// calcular el minimo comun multiplo
fun mcm(a: Int, b: Int): Int {
    return (a * b) / mcd(a, b)
}

// numeros de prueba
fun main() {
    println(mcm(6, 8))   // 24
    println(mcm(21, 6))  // 42
    println(mcm(9, 28))  // 252
}