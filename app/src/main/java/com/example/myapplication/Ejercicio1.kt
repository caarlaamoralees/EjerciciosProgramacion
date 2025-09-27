package com.example.myapplication

fun main() {
    // bucle en rango de 1 a 100
    for (i in 1..100) {
        // si el resto es 0 imprime los pares
        if (i % 2 == 0) {
            println(i)
        }
    }
}