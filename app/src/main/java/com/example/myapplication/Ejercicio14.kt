package com.example.myapplication

fun maximo(a: Int, b: Int, c: Int): Int {

    // calcular cual es el numero mayor
    return if (a > b && a > c) {
        a
    } else if (b > a && b > c) {
        b
    } else {
        c
    }
}

fun main() {
    //ejemplo con numeros
    val resultado = maximo(5, 8, 3)
    println("El maximo es: $resultado")
}