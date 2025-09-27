package com.example.myapplication

fun encontrarMayor(matriz: Array<IntArray>): Int {
    var mayor = matriz[0][0]
    // se recorre cada fila y cada elemento buscando el mayor
    for (fila in matriz) {
        for (elemento in fila) {
            if (elemento > mayor) {
                mayor = elemento
            }
        }
    }
    return mayor
}

fun main() {
    val matriz = arrayOf(
        intArrayOf(2, 8, 5),
        intArrayOf(6, 3, 9),
        intArrayOf(1, 7, 4)
    )
    val mayorElemento = encontrarMayor(matriz)
    println(mayorElemento) // imprime 9
}