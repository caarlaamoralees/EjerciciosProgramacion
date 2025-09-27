package com.example.myapplication

fun main() {
    // bucle en rango de 1 a 100
    for (i in 0..100) {
        // si el resto es diferente de 0 imprime los impares
        if (i % 2 != 0) {
            println(i)
        }
    }
}