package com.example.myapplication

fun contarVocales(texto: String): Int {
    // se crea una variable con todas las vocales
    val vocales = "aeiouáéíóúAEIOUÁÉÍÓÚ"
    var contador = 0

    for (c in texto) {
        if (c in vocales) {
            contador++
        }
    }

    return contador
}

fun main() {
    val frase = "Esto es una prueba para contar vocales"
    println("El numero de vocales en la frase es: ${contarVocales(frase)}")
}