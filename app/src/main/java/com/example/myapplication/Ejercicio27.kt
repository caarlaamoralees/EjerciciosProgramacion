package com.example.myapplication

fun sumarMatrices(matrixA: Array<IntArray>, matrixB: Array<IntArray>): Array<IntArray> {
    val n = matrixA.size
    val m = matrixA[0].size
    val resultado = Array(n) { IntArray(m) }

    // se suman los elementos de la misma posicion en cada matriz
    for (i in 0 until n) {
        for (j in 0 until m) {
            resultado[i][j] = matrixA[i][j] + matrixB[i][j]
        }
    }
    return resultado
}

fun main() {
    val a = arrayOf(intArrayOf(2, 3), intArrayOf(4, 5))
    val b = arrayOf(intArrayOf(1, 4), intArrayOf(8, 2))
    val suma = sumarMatrices(a, b)

    for (fila in suma) {
        println(fila.joinToString(" "))
    }
}