package com.example.myapplication
import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)

    print("ingresa el numero de filas: ")
    val filas = scanner.nextInt()

    print("ingresa el numero de columnas: ")
    val columnas = scanner.nextInt()

    val matriz = Array(filas) { IntArray(columnas) }
    println("ingrese los elementos de la matriz (${filas}x${columnas}):")
    for (i in 0 until filas) {
        for (j in 0 until columnas) {
            print("elemento [$i][$j]: ")
            matriz[i][j] = scanner.nextInt()
        }
    }

    // se construye la transpuesta con map
    val transpuesta = (0 until columnas).map { j ->
        (0 until filas).map { i -> matriz[i][j] }.toIntArray()
    }.toTypedArray()

    // se imprime la transpuesta
    transpuesta.forEach { fila ->
        println(fila.joinToString(" "))
    }
}