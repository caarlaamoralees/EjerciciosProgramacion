package com.example.myapplication

import java.util.Scanner

fun main() {
    val notas = ArrayList<Int>()
    val sc = Scanner(System.`in`)

    // pedir 5 notas al usuario y añadirlas a nota
    for (i in 0 until 5) {
        println("Introduce las notas obtenidas: ")
        val nota = sc.nextInt()
        notas.add(nota)
    }

    var prom = 0
    for (nota in notas) {
        prom += nota
    }

    prom /= notas.size

    // calcular si el promedio es mayor o igual a 6
    if (prom >= 6) {
        println("El promedio es aprobatorio")
    } else {
        println("El promedio es suspenso")
    }
}