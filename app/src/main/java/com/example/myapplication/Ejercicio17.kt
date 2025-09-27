package com.example.myapplication

fun esPalindromo(texto: String): Boolean {
    /* normalizar quitar espacios y pasar todo a minusculas */
    val limpio = texto.replace(" ", "").lowercase()

    // comparar con la cadena invertida
    return limpio == limpio.reversed()
}

fun main() {
    println(esPalindromo("anita lava la tina")) // true
    println(esPalindromo("sapo")) // false
    println(esPalindromo("hola")) // false
}