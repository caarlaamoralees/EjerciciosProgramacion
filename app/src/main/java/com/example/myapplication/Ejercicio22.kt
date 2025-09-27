package com.example.myapplication

import kotlin.system.exitProcess

private var num = arrayListOf(1, 2, 3, 4)

fun main() {
    println("Introduce un numero: ")
    val searchNum = readln().toInt()
    // se recorre la lista buscando coincidencia
    for (num in num) {
        if (searchNum == num) {
            println("el numero $searchNum se ha encontrado en la lista")
            exitProcess(0) // se termina el programa si se encuentra
        }
    }

    println("el numero no se encontro en la lista")
}