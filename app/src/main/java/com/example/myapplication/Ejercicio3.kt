package com.example.myapplication

fun main() {
    // crear la variable suma
    var suma = 0
    // bucle con rango de 0 a 50 saltando de uno en uno
    for (i in 0..50 step 1){
        suma+=i
    }
    println(suma)
}